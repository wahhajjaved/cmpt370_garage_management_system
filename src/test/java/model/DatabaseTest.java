package model;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import dataStructures.Shiftv2;
import org.junit.jupiter.api.*;


import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import java.lang.IllegalStateException;

import java.io.*;
import java.util.stream.Stream;

import org.w3c.dom.*;
import org.xml.sax.SAXException;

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

	@Test
	void getShifts() {
		LocalDate start = shiftTestDataStartDate.minusDays(3);
		LocalDate end = shiftTestDataEndDate.plusDays(3);
		List<Shiftv2> result;
		Map<LocalDate, List<Shiftv2>> resultMap;
		Map<LocalDate, List<Shiftv2>> expectedResultMap;
		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		assertTrue(Database.init(readEmployeecfg));


		//null id gets shifts for all employees
		result = Database.getShifts(null, start, end);

		resultMap = shiftListToMap(start,end,result);
		expectedResultMap = expectedResultMap(start, end);
		assertTrue(resultMap.equals(expectedResultMap));


		//null for id gets shifts for all employees
	 	//null values for start and end will get shifts for the current week.
		start = start.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
		end = end.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));

		result = Database.getShifts(null, null, null);

		resultMap = shiftListToMap(start,end,result);
		expectedResultMap = expectedResultMap(start, end);
		assertTrue(resultMap.equals(expectedResultMap));

		//null values for start and end will get shifts for the current week
		//for a specific employee
		start = start.with(TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
		end = end.with(TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
		//get a random id
		List<String> employeeIDs = new ArrayList<>(employees.keySet());
		Random r = new Random();
		String employeeID1 = employees.get(employeeIDs.get(r.nextInt(employeeIDs.size()))).getId();
		String employeeID2 = employees.get(employeeIDs.get(r.nextInt(employeeIDs.size()))).getId();
		List<String> ids = new ArrayList<>();
		ids.add(employeeID1);
		ids.add(employeeID2);

		result = Database.getShifts(ids, null, null);

		resultMap = shiftListToMap(start,end,result);
		expectedResultMap = expectedResultMap(start, end);
		assertTrue(resultMap.equals(expectedResultMap));

		//valid start and null end get shifts between start and start + 1 week inclusive




		 //null start and valid end gets all shifts between today and end inclusive
	}

	@Test
	void updateShifts() {
		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		assertTrue(Database.init(updateEmployeecfg));

		//IllegalArgumentException if shifts is null or empty

		//test shift insert

		//test update

	}

	@Test
	void deleteShifts(){
		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		assertTrue(Database.init(updateEmployeecfg));

		//null id will delete all shifts between the date range
		//valid start and null end will delete shift only on the start date
		//null start and null end deletes all shifts for the current week
		//null start and valid end deletes all shifts from the current date upto end
	}


}
