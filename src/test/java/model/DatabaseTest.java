package model;

import dataStructures.EmployeeData;
import org.junit.jupiter.api.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import java.io.*;
import java.util.concurrent.TimeUnit;

import org.w3c.dom.*;
import javax.xml.parsers.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DatabaseTest {
	static String employeeTestData = "src/test/resources/Employees.xml";
	static List<EmployeeData> employees = new ArrayList<>();
	static String testDBPath = "src/test/resources/database";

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
				employees.add(employeeData);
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
		assertTrue(Database.init(1));
	}

	@Test
	void getEmployees() {
	}

	@Test
	void getAllEmployees() {
	}

	@Test
	void updateEmployee() {
	}

	@Test
	void readEmployee() {
	}

	@Test
	void deleteID() {
	}
}
