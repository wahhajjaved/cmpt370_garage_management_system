package model;

import dataStructures.EmployeeData;
import dataStructures.Shiftv2;
import org.junit.jupiter.api.*;


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.lang.IllegalStateException;

import java.io.*;
import java.util.stream.Stream;

import org.w3c.dom.*;

import javax.xml.parsers.*;

import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DatabaseTest {
	static String employeeTestData = "src/test/resources/Employees.xml";
	static String shiftTestData = "src/test/resources/Shifts.xml";
	static LocalDate shiftTestDataStartDate = LocalDate.parse("2022-10-04");
	static LocalDate shiftTestDataEndDate = LocalDate.parse("2022-10-20");
	static Map<String, EmployeeData> employees= new HashMap<>();
	static Map<LocalDate, List<Shiftv2>> shifts = new TreeMap<>();

	//test servers
	static String readEmployeecfg = "src/test/resources/readEmployeeServer.cfg";
	static String updateEmployeecfg = "src/test/resources/updateEmployeeServer.cfg";
	static String deleteEmployeecfg = "src/test/resources/deleteEmployeeServer.cfg";

	//dbpath found in the respective config files
	static String readEmployeeDBPath = "src/test/resources/readEmployeeServer";
	static String updateEmployeeDBPath = "src/test/resources/updateEmployeeServer";
	static String deleteEmployeeDBPath = "src/test/resources/deleteEmployeeServer";

	//dbpath of backups.
	static String readEmployeeDBPathBackup = "src/test/resources/readEmployeeServerBackup";
	static String updateEmployeeDBPathBackup = "src/test/resources/updateEmployeeServerBackup";
	static String deleteEmployeeDBPathBackup = "src/test/resources/deleteEmployeeServerBackup";

	@BeforeAll
	static void setUp() {
		try {
			//set up the parser for the test data
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = dbf.newDocumentBuilder();
			Document doc = builder.parse(new File(employeeTestData));
			doc.getDocumentElement().normalize();

			//create employee objects
			NodeList nodeList = doc.getElementsByTagName("record");
			for(int i = 0; i < nodeList.getLength(); i++ ){
				Element element = (Element) nodeList.item(i);
				EmployeeData employeeData = new EmployeeData(
						element.getElementsByTagName("id").item(0).getTextContent(),
						element.getElementsByTagName("firstName").item(0).getTextContent(),
						element.getElementsByTagName("middleName").item(0).getTextContent(),
						element.getElementsByTagName("lastName").item(0).getTextContent(),
						element.getElementsByTagName("phone").item(0).getTextContent(),
						element.getElementsByTagName("email").item(0).getTextContent(),
						element.getElementsByTagName("dob").item(0).getTextContent(),
						element.getElementsByTagName("sin").item(0).getTextContent(),
						element.getElementsByTagName("type").item(0).getTextContent());
				employees.put(employeeData.getId(), employeeData);
			}

			//create shifts
			//create arraylist for the map for the date range in the test data
			LocalDate date = shiftTestDataStartDate;
			while(!date.isAfter(shiftTestDataEndDate)){
				shifts.put(date, new ArrayList<>());
				date = date.plusDays(1);
			}
			DocumentBuilderFactory dbf2 = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder2 = dbf2.newDocumentBuilder();
			Document doc2 = builder2.parse(new File(shiftTestData));
			NodeList nodeList2 = doc2.getElementsByTagName("record");

			//parse the document
			for(int i = 0; i < nodeList2.getLength(); i++ ) {
				Element element = (Element) nodeList2.item(i);
				Shiftv2 shiftv2 = new Shiftv2(
					element.getElementsByTagName("id").item(0).getTextContent(),
					LocalDateTime.parse(element.getElementsByTagName("startTime").item(0).getTextContent()),
					LocalDateTime.parse(element.getElementsByTagName("endTime").item(0).getTextContent())
				);
				List<LocalDateTime> punches = new ArrayList<>();
				NodeList ps = element.getElementsByTagName("punches");
				for (int j = 0; j < ps.getLength(); j++) {
					if(!ps.item(j).getTextContent().isEmpty())
						punches.add(LocalDateTime.parse(ps.item(j).getTextContent()));
				}
				shiftv2.setPunches(punches);

				//add this shift to the map
				shifts.get(shiftv2.getStartTime().toLocalDate()).add(shiftv2);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@AfterEach
	void tearDown(){
		Database.exit();
	}

	static void deleteDB(String db){
		Path path = Path.of(db);
		Path gitignore = Path.of(db, ".gitignore");
		try {
			Files.walk(path).sorted(Comparator.reverseOrder())
					.filter(p -> !(p.equals(path) || p.equals(gitignore)))
					.map(Path::toFile)
					.forEach(File::delete);
		} catch (IOException e) {
			e.printStackTrace();
		}
		//assertFalse(Files.exists(path));
	}

	/**
	 * copies files from src to dst
	 * @param src path of the source folder
	 * @param dst path of the destination folder
	 */
	private void restoreBackup(String src, String dst) {
		try( Stream<Path> pathStream = Files.walk(Paths.get(src))) {
			pathStream.forEach(source -> {
				Path destination = Paths.get(dst, source.toString().substring(src.length()));
				try {
					if(!(source.equals(Paths.get(src)) && destination.equals(Paths.get(dst)))
					|| source.getFileName().equals(".gitignore"))
						Files.copy(source, destination);
				} catch (IOException e) {
					e.printStackTrace();
				}
			});
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Test
	@Order(1)
	void init(){
		//test initialization of getEmployees server
		assertTrue(Database.init(readEmployeecfg));
		Database.exit();

		//test initialization of updateEmployees server
		assertTrue(Database.init(updateEmployeecfg));
		Database.exit();

		//test initialization of deleteEmployees server
		//assertTrue(Database.init(deleteEmployeecfg));
		//Database.exit();

		//test initialization of non-existent server
		assertFalse(Database.init("wrong path"));
		Database.exit();

	}

	@Test
	void updateEmployee() {
		//setup the test database
		deleteDB(updateEmployeeDBPath);

		//restore from backup copy
		//restoreBackup(updateEmployeeDBPathBackup, updateEmployeeDBPath);

		//employee to add and employee to update
		Random gen = new Random();
		Object[] emps = employees.values().toArray();
		EmployeeData addEmployee = (EmployeeData) emps[gen.nextInt(emps.length)];

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.updateEmployee(addEmployee));

		//start the database
		assertTrue(Database.init(updateEmployeecfg));

		//2. null parameter
		assertThrows(IllegalArgumentException.class, () -> Database.updateEmployee(null));

		//3. add an employee to the database
		assertTrue(Database.updateEmployee(addEmployee));
		EmployeeData readValue = Database.readEmployee(addEmployee.getId());
		assertEquals(0, addEmployee.compareTo(readValue));

		//4. update an existing employee
		addEmployee.setEmployeeType("Updated type");
		addEmployee.setPhone("000-000-0000");
		assertTrue(Database.updateEmployee(addEmployee));
		readValue = Database.readEmployee(addEmployee.getId());
		assertEquals(0, addEmployee.compareTo(readValue));

		//teardown
		Database.exit();
	}

	@Test
	void readEmployee() {

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		assertTrue(Database.init(readEmployeecfg));

		//2. null parameter
		assertThrows(IllegalArgumentException.class, () -> Database.readEmployee(null));

		//3. empty string parameter
		assertThrows(IllegalArgumentException.class, () -> Database.readEmployee(""));
		assertThrows(IllegalArgumentException.class, () -> Database.readEmployee("  "));

		//3. id not in database
		assertNull(Database.readEmployee("anshfb"));

		//4. id in database
		Random gen = new Random();
		Object[] emps = employees.values().toArray();
		EmployeeData expectedEmployee = (EmployeeData) emps[gen.nextInt(emps.length)];

		EmployeeData e = Database.readEmployee(expectedEmployee.getId());
		assertEquals(0, e.compareTo(expectedEmployee));
	}

	private Map<LocalDate, List<Shiftv2>> shiftListToMap(LocalDate start, LocalDate end, List<Shiftv2> result){
		Map<LocalDate, List<Shiftv2>> resultMap = new TreeMap<>();

		//create an empty map between the given dates
		LocalDate date = start;
		while(!date.isAfter(end)){
			resultMap.put(date, new ArrayList<>());
			date = date.plusDays(1);
		}

		//put the shift in the corresponding spot in the map
		for(Shiftv2 s : result){
			resultMap.get( s.getStartTime().toLocalDate() ).add(s);
		}

		return resultMap;
	}

	private Map<LocalDate, List<Shiftv2>> expectedResultMap(LocalDate start, LocalDate end){
		Map<LocalDate, List<Shiftv2>> expectedResult = new TreeMap<>();
		//make expected result from test data in shifts
		LocalDate date = start;
		while(!date.isAfter(end)){
			expectedResult.put(date, new ArrayList<>());
			date = date.plusDays(1);
		}

		for(LocalDate day : expectedResult.keySet()){
			if(shifts.get(day) != null)
				Collections.copy(shifts.get(day), expectedResult.get(day));
		}
		return expectedResult;

	}

	private Map<LocalDate, List<Shiftv2>> expectedResultMapFiltered(List<String> ids, Map<LocalDate, List<Shiftv2>> expectedResultMap ){

		for(LocalDate day : expectedResultMap.keySet()){

		}
		return null;

	}

	private List<Shiftv2> convertShiftToExpectedResultList(List<String> ids, LocalDate start, LocalDate end){
		//first get all elements inside Map:shifts between the start and end dates
		//and put them in a list
		List<Shiftv2> ret = new ArrayList<>();
		while(!start.isAfter(end)){
			List<Shiftv2> currentDaysShifts = shifts.get(start);
			if(currentDaysShifts != null)
				ret.addAll(currentDaysShifts);
			start = start.plusDays(1);
		}
		if(ids == null || ids.isEmpty()) return ret;
		//filter the list and remove any shifts that don't match an id in ids
		Iterator<Shiftv2> iter = ret.iterator();
		while(iter.hasNext()){
			Shiftv2 s = iter.next();
			if(!ids.contains(s.getId()))
				iter.remove();
		}
		return ret;
	}

	@Test
	void readShifts() {
		//test parameters
		LocalDate start = shiftTestDataStartDate.minusDays(3);
		LocalDate end = shiftTestDataEndDate.plusDays(3);
		List<String> ids;

		//result variables
		List<Shiftv2> result;
		List<Shiftv2> expectedResult;
		Map<LocalDate, List<Shiftv2>> resultMap;
		Map<LocalDate, List<Shiftv2>> expectedResultMap;

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () ->
				Database.readShifts(null, LocalDate.now(), LocalDate.now()));

		//set up the test
		assertTrue(Database.init(readEmployeecfg));

		//check for null parameters
		assertThrows(IllegalArgumentException.class, () ->
				Database.readShifts(null, LocalDate.now(), LocalDate.now()));
		assertThrows(IllegalArgumentException.class, () ->
				Database.readShifts(new ArrayList<>(), null, LocalDate.now()));
		assertThrows(IllegalArgumentException.class, () ->
				Database.readShifts(new ArrayList<>(), LocalDate.now(), null));

		//query shifts with id not in database
		ids = new ArrayList<>();
		ids.add("This id not in database");
		result = Database.readShifts(ids, start, end);
		assertEquals(0, result.size());

		//query shifts of one employee for one day
		ids.clear();
		Random gen = new Random();
		Object[] days = shifts.keySet().toArray();
		do{
			expectedResult = shifts.get( (LocalDate) days[gen.nextInt(days.length)] );
		}while (expectedResult.size() == 0);
		Shiftv2 randomShift = expectedResult.get(gen.nextInt(expectedResult.size()));

		ids.add(randomShift.getId());
		result = Database.readShifts(ids, randomShift.getStartTime().toLocalDate(),
				randomShift.getStartTime().toLocalDate());

		assert result != null;
		assertTrue(result.contains(randomShift));

		//query shifts of some employees within a date range
		ids.clear();
		ids.add("grouchy0");
		ids.add("agudgion1");
		ids.add("rotimony2");

		expectedResult = convertShiftToExpectedResultList(ids, start, start.plusDays(7));
		result = Database.readShifts(ids, start, start.plusDays(7));
		expectedResult.sort(Comparator.comparing(Shiftv2::getId));
		assert result != null;
		result.sort(Comparator.comparing(Shiftv2::getId));

		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);

		//query all shifts
		ids.clear();

		expectedResult = convertShiftToExpectedResultList(ids, start, end);
		result = Database.readShifts(ids, start, end);

		expectedResult.sort(Comparator.comparing(Shiftv2::getId));
		assert result != null;
		result.sort(Comparator.comparing(Shiftv2::getId));
		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);
	}

	@Test
	void updateShifts() {
		//test parameters
		LocalDate start = shiftTestDataStartDate.minusDays(3);
		LocalDate end = shiftTestDataEndDate.plusDays(3);
		List<Shiftv2> shiftv2List = new ArrayList<>();

		//result variables
		List<Shiftv2> result = new ArrayList<>();
		List<Shiftv2> expectedResult = new ArrayList<>();

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		deleteDB(updateEmployeeDBPath);
		assertTrue(Database.init(updateEmployeecfg));

		//IllegalArgumentException if shifts is null or empty
		assertThrows(IllegalArgumentException.class, () -> Database.updateShifts(null));
		assertThrows(IllegalArgumentException.class, () -> Database.updateShifts(new ArrayList<>()));

		//insert one shift to list
		Random gen = new Random();
		Object[] days = shifts.keySet().toArray();
		List<Shiftv2> randomShifts;
		do{
			randomShifts = shifts.get( (LocalDate) days[gen.nextInt(days.length)] );
		} while(randomShifts.isEmpty());

		Shiftv2 randomShift = randomShifts.get(gen.nextInt(randomShifts.size()));

		shiftv2List.add(randomShift);
		expectedResult.add(randomShift); //used at the end to check the final state of the database
		assertTrue(Database.updateShifts(shiftv2List));

		//insert multiple shifts
		while(shiftv2List.size() < 3){
			shiftv2List.addAll(shifts.get( (LocalDate) days[gen.nextInt(days.length)] ));
		}
		expectedResult.addAll(shiftv2List);

		assertTrue(Database.updateShifts(shiftv2List));

		//get current state of database and match it to expected
		Set<Shiftv2> set = new HashSet<>(expectedResult); //remove any duplicates
		expectedResult.clear();
		expectedResult.addAll(set);
		expectedResult.sort(Comparator.comparing(Shiftv2::getId));

		result = Database.readShifts(new ArrayList<String>(), start, end);
		assert result != null;
		result.sort(Comparator.comparing(Shiftv2::getId));
		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);

		//update existing shifts
		//expectedResult.get(0).setStartTime(LocalDateTime.now());
		expectedResult.get(0).setEndTime(LocalDateTime.now());
		//expectedResult.get(1).setStartTime(LocalDateTime.now());
		expectedResult.get(1).setEndTime(LocalDateTime.now());

		shiftv2List.clear();
		shiftv2List.add( new Shiftv2(	expectedResult.get(0).getId(),
										expectedResult.get(0).getStartTime(),
										expectedResult.get(0).getEndTime(),
										expectedResult.get(0).getPunches()
		));
		shiftv2List.add( new Shiftv2(	expectedResult.get(1).getId(),
										expectedResult.get(1).getStartTime(),
										expectedResult.get(1).getEndTime(),
										expectedResult.get(1).getPunches())
						);

		assertTrue(Database.updateShifts(shiftv2List));
		result = Database.readShifts(new ArrayList<String>(), start, end);

		expectedResult.sort(Comparator.comparing(Shiftv2::getId));
		result.sort(Comparator.comparing(Shiftv2::getId));
		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);

		//TODO update punches test

	}

	@Test
	void deleteShifts(){
		//test parameters
		LocalDate start = shiftTestDataStartDate.plusDays(7);
		LocalDate end = shiftTestDataEndDate.plusDays(3);
		List<Shiftv2> shiftv2List = new ArrayList<>();

		//result variables
		List<Shiftv2> result = new ArrayList<>();
		List<Shiftv2> expectedResult = convertShiftToExpectedResultList(null, start, start.plusDays(7));

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		deleteDB(deleteEmployeeDBPath);
		restoreBackup(deleteEmployeeDBPathBackup, deleteEmployeeDBPath);
		assertTrue(Database.init(deleteEmployeecfg));

		//check for null parameters
		assertThrows(IllegalArgumentException.class, () ->
				Database.deleteShifts(null, LocalDate.now(), LocalDate.now()));
		assertThrows(IllegalArgumentException.class, () ->
				Database.deleteShifts(new ArrayList<>(), null, LocalDate.now()));
		assertThrows(IllegalArgumentException.class, () ->
				Database.deleteShifts(new ArrayList<>(), LocalDate.now(), null));

		//delete a particular shift from the list
		Random gen = new Random();
		Object[] days = shifts.keySet().toArray();
		List<Shiftv2> randomShifts;
		do{
			randomShifts = shifts.get( (LocalDate) days[gen.nextInt(days.length)] );
		}while(randomShifts.isEmpty());
		Shiftv2 randomShift = randomShifts.get(gen.nextInt(randomShifts.size()));

		List<String> ids = new ArrayList<>();
		ids.add(randomShift.getId());
		expectedResult.remove(randomShift); //used at the end to check the final state of the database

		assertTrue(Database.deleteShifts(ids, randomShift.getStartTime().toLocalDate(),
				randomShift.getStartTime().toLocalDate()));

		result = Database.readShifts(new ArrayList<String>(), start, start.plusDays(7));
		expectedResult.sort(Comparator.comparing(Shiftv2::getId));
		assert result != null;
		result.sort(Comparator.comparing(Shiftv2::getId));
		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);

		//delete multiple shifts
		ids.clear();
		Iterator<Shiftv2> iter = expectedResult.iterator();
		while(iter.hasNext()){
			Shiftv2 s = iter.next();
			if(! (s.getStartTime().toLocalDate().isBefore(start) ||
					s.getStartTime().toLocalDate().isAfter(end)))
				iter.remove();
		}

		assertTrue(Database.deleteShifts(ids, start, end));

		result = Database.readShifts(new ArrayList<String>(), start, end);
		expectedResult.sort(Comparator.comparing(Shiftv2::getId));
		assert result != null;
		result.sort(Comparator.comparing(Shiftv2::getId));
		assertEquals(result.size(), expectedResult.size());
		assertEquals(result, expectedResult);
	}


}
