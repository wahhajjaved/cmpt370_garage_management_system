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
	static String readEmployeeServer = "src/test/resources/readEmployeeServer";
	static String updateEmployeeServer = "src/test/resources/updateEmployeeServer";
	static String deleteEmployeeServer = "src/test/resources/deleteEmployeeServer";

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
						element.getElementsByTagName("first_name").item(0).getTextContent(),
						element.getElementsByTagName("middle_name").item(0).getTextContent(),
						element.getElementsByTagName("last_name").item(0).getTextContent(),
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

	@AfterAll
	static void tearDown(){
		Database.exit();
		//reset testing database
		try {
			TimeUnit.SECONDS.sleep(3);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		for(File f : new File(testDBPath).listFiles()){
			f.delete();
		}
		File f = new File(testDBPath + "/diagnostic.data");
		for(File i : f.listFiles()){
			i.delete();
		}
		f.delete();


		f = new File(testDBPath + "/journal");
		for(File i : f.listFiles()){
			i.delete();
		}
		f.delete();

	}
	@Test
	@Order(1)
	void init(){
		//test initialization of getEmployees server
		assertTrue(Database.init(readEmployeeServer));
		Database.exit();

		//test initialization of updateEmployees server
		assertTrue(Database.init(updateEmployeeServer));
		Database.exit();

		//test initialization of deleteEmployees server
		assertTrue(Database.init(deleteEmployeeServer));
		Database.exit();

		//test initialization of non-existent server
		assertFalse(Database.init("wrong path"));
		assertThrows(IllegalStateException.class, () -> Database.exit());

	}


	@Test
	void updateEmployee() {
	}

	@Test
	void readEmployee() {
		//1. called before server initialized
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("e1"));

		//set up the test
		assertTrue(Database.init(readEmployeeServer));

		//2. null parameter
		assertThrows(IllegalArgumentException.class, () -> Database.readEmployee(null));

		//3. empty string parameter
		assertThrows(IllegalStateException.class, () -> Database.readEmployee(""));
		assertThrows(IllegalStateException.class, () -> Database.readEmployee("  "));

		//3. id not in database
		assertNull(Database.readEmployee("anshfb"));

		//4. id in database
		String id = "jfalkingham3";
		EmployeeData e = Database.readEmployee(id);
		EmployeeData expected = employees.get(id);
		assertEquals(0, e.compareTo(expected));

		//teardown
		Database.exit();
	}

	@Test
	void deleteID() {
	}
}
