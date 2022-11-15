package model;

import dataStructures.EmployeeData;
import org.junit.jupiter.api.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.lang.IllegalStateException;

import java.io.*;
import java.util.concurrent.TimeUnit;

import org.w3c.dom.*;
import javax.xml.parsers.*;

import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DatabaseTest {
	static String employeeTestData = "src/test/resources/Employees.xml";
	static Map<String, EmployeeData> employees= new HashMap<>();

	//test servers
	static String readEmployeecfg = "src/test/resources/readEmployeeServer.cfg";
	static String updateEmployeecfg = "src/test/resources/updateEmployeeServer.cfg";
	static String deleteEmployeecfg = "src/test/resources/deleteEmployeeServer.cfg";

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
				LocalDateTime date = LocalDateTime.parse(element.getElementsByTagName("dob").item(0).getTextContent());
				Date d = Date.from(date.atZone(ZoneId.systemDefault()).toInstant());
				EmployeeData employeeData = new EmployeeData(
						element.getElementsByTagName("id").item(0).getTextContent(),
						element.getElementsByTagName("firstName").item(0).getTextContent(),
						element.getElementsByTagName("middleName").item(0).getTextContent(),
						element.getElementsByTagName("lastName").item(0).getTextContent(),
						element.getElementsByTagName("phone").item(0).getTextContent(),
						element.getElementsByTagName("email").item(0).getTextContent(),
						d,
						element.getElementsByTagName("sin").item(0).getTextContent(),
						element.getElementsByTagName("type").item(0).getTextContent());
				employees.put(employeeData.getId(), employeeData);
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

		//reset testing database
		try {
			TimeUnit.SECONDS.sleep(3);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		for(File f : new File(db).listFiles()){
			f.delete();
		}

		File f = new File(db + "/diagnostic.data");
		for(File i : f.listFiles()){
			i.delete();
		}
		f.delete();

		f = new File(db + "/journal");
		for(File i : f.listFiles()){
			i.delete();
		}
		f.delete();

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
		assertTrue(Database.init(deleteEmployeecfg));
		Database.exit();

		//test initialization of non-existent server
		assertFalse(Database.init("wrong path"));
		Database.exit();

	}


	//@Test
	void updateEmployee() {
		//employee to add and employee to update
		Random gen = new Random();
		Object[] emps = employees.values().toArray();
		EmployeeData addEmployee = (EmployeeData) emps[gen.nextInt(emps.length)];

		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.updateEmployee(addEmployee));

		//set up the database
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
		deleteDB(updateEmployeecfg);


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

	//@Test
	void deleteID() {
	}
}
