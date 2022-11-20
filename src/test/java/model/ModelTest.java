package model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * This class unit tests methods in model.Model which were written by Wahhaj
 */
public class ModelTest {


	@BeforeEach
	void setUp() {
	}

	@AfterEach
	void tearDown() {
	}

	@Test
	void getSchedules() {
		/*//null id gets shifts for all employees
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




		//null start and valid end gets all shifts between today and end inclusive*/
	}

	@Test
	void getSchedule() {
	}

	@Test
	void addShifts() {
	}

	@Test
	void addShift() {
	}

	@Test
	void getAllEmployees() {
	}

	@Test
	void getEmployee() {
	}

	@Test
	void addEmployee() {
	}

	@Test
	void removeEmployee() {
	}
}
