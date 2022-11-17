package model;

import com.sun.source.tree.AssertTree;
import dataStructures.EmployeeData;
import dataStructures.Shift;
import interfaces.Database;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class SerializedDatabaseTest {
    private static Map<String,EmployeeData> employeeData = new HashMap<>();
    private static Map<String, ArrayList<Shift>> shifts = new HashMap<>();
    private  static String employeeDataPath = "src/test/resources/employeeData.txt";
    private  static String shiftsPath = "src/test/resources/shifts.txt";

    static EmployeeData e1 = new EmployeeData("e1", "Employee", "N", "One",
            "111-111-1111", "e1@gms.com",
            LocalDate.of(2000, 1, 1), "123", "Mechanic");

    static EmployeeData e2 = new EmployeeData("e2", "Employee", "N", "Two",
            "222-222-2222", "e2@gms.com",
            LocalDate.of(2000, 2, 2), "456", "Cashier");

    static EmployeeData e3 = new EmployeeData("e3", "Employee", "N", "Three",
            "333-333-3333", "e3@gms.com",
            LocalDate.of(2000, 3, 3), "789", "Manager");

    static Shift s1 = new Shift(LocalDate.of(2022, 1, 1), LocalDateTime.of(2022, 1, 1, 8, 0),
            LocalDateTime.of(2022, 1, 1, 16, 30));
    static Shift s2 = new Shift(LocalDate.of(2022, 1, 2), LocalDateTime.of(2022, 1, 2, 8, 0),
            LocalDateTime.of(2022, 1, 1, 16, 30));

    static Shift s3 = new Shift(LocalDate.of(2022, 1, 2), LocalDateTime.of(2022, 1, 2, 10, 0),
            LocalDateTime.of(2022, 1, 1, 16, 0));
    static Shift s4 = new Shift(LocalDate.of(2022, 1, 5), LocalDateTime.of(2022, 1, 5, 2, 0),
            LocalDateTime.of(2022, 1, 1, 20, 30));

    static Shift s5 = new Shift(LocalDate.of(2022, 1, 3), LocalDateTime.of(2022, 1, 3, 7, 0),
            LocalDateTime.of(2022, 1, 3, 15, 30));
    static Shift s6 = new Shift(LocalDate.of(2022, 1, 10), LocalDateTime.of(2022, 1, 10, 11, 0),
            LocalDateTime.of(2022, 1, 1, 16, 0));

    @BeforeAll
    static void beforeAll() {
        File f = new File(employeeDataPath);
        f.delete();
        f = new File(shiftsPath);
        f.delete();

        employeeData.put("e1", e1);
        employeeData.put("e2", e2);
        employeeData.put("e3", e3);

        shifts.put("e1", new ArrayList<Shift>());
        shifts.put("e2", new ArrayList<Shift>());
        shifts.put("e3", new ArrayList<Shift>());

        shifts.get("e1").add(s1);
        shifts.get("e1").add(s2);
        shifts.get("e2").add(s3);
        shifts.get("e2").add(s4);
        shifts.get("e3").add(s5);
        shifts.get("e3").add(s6);

        SerializedDatabase db = SerializedDatabase.getInstance();

        db.getEmployeeData().put("e1", e1);
        db.getEmployeeData().put("e2", e2);
        db.getEmployeeData().put("e3", e3);

        db.getShifts().put("e1", new ArrayList<Shift>());
        db.getShifts().put("e2", new ArrayList<Shift>());
        db.getShifts().put("e3", new ArrayList<Shift>());

        db.getShifts().get("e1").add(s1);
        db.getShifts().get("e1").add(s2);
        db.getShifts().get("e2").add(s3);
        db.getShifts().get("e2").add(s4);
        db.getShifts().get("e3").add(s5);
        db.getShifts().get("e3").add(s6);

    }

    void testSave(){
        assertTrue(SerializedDatabase.getInstance().save());
    }
    @Test
    void testLoad() {
        testSave();
        SerializedDatabase.resetDB();
        SerializedDatabase db = SerializedDatabase.getInstance();
        assertEquals(3, db.getEmployeeData().size());
        assertEquals(3, db.getShifts().size());

        for(String k : db.getEmployeeData().keySet()){
            EmployeeData data = db.getEmployeeData().get(k);
            EmployeeData expected = employeeData.get(k);
            assertEquals(0, data.compareTo(expected));
        }

        for(String k : db.getShifts().keySet()){
            if(db.getShifts().get(k).size() != shifts.get(k).size()){
                System.out.println("ArrayLists size not equal for: " + k);
                continue;
            }
            for(int i = 0; i < db.getShifts().get(k).size(); i++ ){
                Shift cur = db.getShifts().get(k).get(i);
                Shift expected = shifts.get(k).get(i);
                assertEquals(0, cur.compareTo(expected));
            }
        }

    }
}