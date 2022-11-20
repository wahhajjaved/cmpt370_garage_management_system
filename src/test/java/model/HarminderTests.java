
package model;

import dataStructures.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

public class HarminderTests {

    Tool t = new Tool();

    Model m = new Model();
    EmployeeData mngr = new EmployeeData("9876543","tom","", "jerry","123456789",
            "tom.jerry@aol.com","1995/03/12","123456789","manager");

    EmployeeData mngr2 = new EmployeeData("9876543","tom","", "jerry","123456789",
            "tom.jerry@aol.com","1995/03/12","123456789","manager");

    void inventoryFeatureTestsandUser() {


        if (t.getToolId() != null) {
            System.out.println("Expected null return for getToolId when not set");
        }

        if (t.getToolName() != null) {
            System.out.println("Expected null return for getToolName when not set");
        }

        if (t.getToolStatus() != null) {
            System.out.println("Expected null return for getToolStatus when not set");
        }

        if (t.getInvoiceHistoryInstance("") != null) {
            System.out.println("Expected null return for invoice history when no instances set");
        }



        t.setToolName("Lift");
        t.setToolStatus("Needs repair");
        t.setToolId("1123451");
        t.setRepairDescription("Needs bolts replaced");

        t.setInvoiceHistoryInstance("123", t.toString());





        if (t.getToolId() != null) {
            System.out.println("Expected null return for getSchedule empty arguments");
        }

        Tool a = new Tool();
        Tool b = new Tool();
        Tool c = new Tool();


        a.setToolId("123");
        b.setToolId("1234");
        c.setToolId("12345");

        m.addRepair(t, "123");
        m.addRepair(b, "1234");
        m.addRepair(c, "12345");

        if (!m.repairQueue.containsKey("123")) {
            System.out.println("Error: added key to repair key but could not find item");
        }

        if (!m.repairQueue.containsKey("1234")) {
            System.out.println("Error: added key to repair key but could not find item");
        }

        if (!m.repairQueue.containsKey("12345")) {
            System.out.println("Error: added key to repair key but could not find item");
        }

        if (t.getInvoiceHistoryInstance("123") !=  " Invoice ID: 1123451\n" +
                " ToolId/MachineId: 1123451\n" +
                " ToolName/MachineName: Lift\n" +
                " ToolStatus/MachineStatus: Needs repair\n" +
                " Repair Description: Needs bolts replaced\n") {
            System.out.println("Error: Did not retrieve the correct invoice history receipt");
        }

        if (m.getRepair("123") != t) {
            System.out.println("Error: Did not retrieve the correct repair from repair queue");
        }

        if (m.removeRepair("123", null) != 1) {
            System.out.println("Error: Did not correctly remove repair from queue");
        }

        if (m.removeRepair("1234", null) != 1) {
            System.out.println("Error: Did not correctly remove repair from queue");
        }

        if (m.removeRepair("12345", "Fully repaired") != 1) {
            System.out.println("Error: Did not correctly remove repair from queue nor update status");
        }

        m.addRepair(t, "123");
        m.removeRepair("123", "Fully repaired");
        if ( m.repairQueue.containsKey("123")) {
            System.out.println("Error: Did not correctly remove repair from queue nor update status");
        }

        m.updateRepairStatus("1123451", "Repairs almost complete", "101");

        if (!m.repairQueue.containsKey("1123451")) {
            System.out.println("Error: Did not correctly create new invoice after updating repair status");
        }

        if (m.getPreviousRepairInvoice("1123451", "101") == null) {
            System.out.println("Error: Did not correctly return new invoice after updated repair status");
        }

        m.updateRepairDescription("1123451", "The tool will require a new part order", "1001");

        if (m.getPreviousRepairInvoice("1123451", "1001") == null) {
            System.out.println("Error: Did not correctly return new invoice after updated repair repair description");
        }

        if (m.repairQueue.containsKey(1123451)) {
            System.out.println("Error: Did not correctly return new invoice after updated repair repair description");
        }

        if (m.getRepair("1123451").getInvoiceHistoryInstance("1001") != " Invoice ID: 1001\n" +
                " ToolId/MachineId: 1123451\n" +
                " ToolName/MachineName: Lift\n" +
                " ToolStatus/MachineStatus: Repairs almost complete\n" +
                " Repair Description: The tool will require a new part order\n") {
            System.out.println("Error: Did not correctly return new invoice after updated repair repair description and status");
        }

        m.addUser(mngr, "man1", "123");

        m.addUser(mngr2, "man2", "123");

        if (m.getUser(mngr) == null) {
            System.out.println("Did not retrieve a user");
        }

        if (m.getUser(mngr2) == null) {
            System.out.println("Did not retrieve a user");
        }

        if (m.getUser(mngr) == null) {
            System.out.println("Did not retrieve a user");
        }

        User u1 = m.getUser(mngr);
        User u2 = m.getUser(mngr);

        if (m.getUser(mngr) == u1) {
            System.out.println("Did not retrieve the correct user");
        }

        if (m.getUser(mngr2) == u2) {
            System.out.println("Did not retrieve the correct user");
        }

        if (m.getUser(mngr).getUsername() != "man1") {
            System.out.println("Username was not set correctly");
        }

        if (m.getUser(mngr2).getUsername() != "man2") {
            System.out.println("Username was not set correctly");
        }

        if (m.getUser(mngr2).getPassword() != "123") {
            System.out.println("Password was not set correctly");
        }

        if (m.getUser(mngr).getPassword() != "123") {
            System.out.println("Password was not set correctly");
        }

        if (m.getUser(mngr).getAssociatedEmployee() != mngr) {
            System.out.println("Employee was not correctly associated to user account");
        }

        if (m.getUser(mngr2).getAssociatedEmployee() != mngr2) {
            System.out.println("Employee was not correctly associated to user account");
        }




    }

/**
 **OLD SERIALIZED DATABASE TESTS COMMENTED OUT**
*/
    //data and input
/*
    static EmployeeData e1 = new EmployeeData("e1", "Employee", "", "One",
            "111-111-1111", "e1@gms.com",
            new Date(2000, 1, 1), "123", "Mechanic");

    static EmployeeData e2 = new EmployeeData("e2", "Employee", "", "Two",
            "222-222-2222", "e2@gms.com",
            new Date(2000, 2, 2), "456", "Cashier");

    static EmployeeData e3 = new EmployeeData("e3", "Employee", "", "Three",
            "333-333-3333", "e3@gms.com",
            new Date(2000, 3, 3), "789", "Manager");

    static Shift s1 = new Shift(new Date(2022, 1, 1), new Date(2022, 1, 1, 8, 0),
            new Date(2022, 1, 15, 16, 30));
    static Shift s2 = new Shift(new Date(2022, 1, 2), new Date(2022, 1, 2, 8, 0),
            new Date(2022, 1, 12, 16, 30));

    static Shift s3 = new Shift(new Date(2022, 1, 2), new Date(2022, 1, 2, 10, 0),
            new Date(2022, 1, 14, 16, 0));
    static Shift s4 = new Shift(new Date(2022, 1, 5), new Date(2022, 1, 5, 2, 0),
            new Date(2022, 1, 1, 20, 30));

    static Shift s5 = new Shift(new Date(2022, 1, 3), new Date(2022, 1, 3, 7, 0),
            new Date(2022, 1, 3, 15, 30));
    static Shift s6 = new Shift(new Date(2022, 1, 10), new Date(2022, 1, 10, 11, 0),
            new Date(2022, 1, 18, 16, 0));

    static String userID = "jimmy";

    static EmployeeData e = new EmployeeData(userID, "Employee", "", "Three",
            "333-333-3333", "e3@gms.com",
            new Date(2000, 3, 3), "789", "Manager");

    static Sale sale1 = new Sale();
    static Sale sale2 = new Sale();
    static Sale sale3 = new Sale();
    static LocalDateTime date1 = new Date(1);

    static LocalDateTime date2 = new Date(2);
    Model m = new Model();

    //test cases

    //parameter testing for erroneous inputs
    void testCases() {
        if (m.getSchedule(null, null, null) != null) {
            System.out.println("Expected null return for getSchedule empty arguments");
        }

        if (m.addShifts(null, null) != false) {
            System.out.println("Expected false return for addShifts empty arguments");
        }

        if (m.removeShift(null, null) != false) {
            System.out.println("Expected false return for removeShift empty arguments");
        }

        if (m.modifyShift(null, null, null) != false) {
            System.out.println("Expected false return for modifyShift empty arguments");
        }


        //tests continue with blackbox inputs

        ArrayList<Shift> shifts = new ArrayList<>();
        shifts.add(s1);
        shifts.add(s2);
        shifts.add(s3);
        shifts.add(s6);
        ArrayList<Shift> filtered = new ArrayList<>();
        filtered = m.getSchedule(userID, date1, date2);
        for (Shift s: shifts) {
            for (Shift x: filtered) {
                if (x != s) {
                    System.out.println("getSchedule has incorrect out of filtered dates");
                }
            }
        }

        date1.setTime(3);
        date2.setTime(5);
        filtered = m.getSchedule(userID, date1, date2);

        ArrayList<Shift> shifts2 = new ArrayList<>();
        shifts2.add(s5);

        for (Shift s: shifts2) {
            for (Shift x: filtered) {
                if (x != s) {
                    System.out.println("getSchedule has incorrect out of filtered dates");
                }
            }
        }

        date1.setTime(1);
        date2.setTime(10);
        filtered = m.getSchedule(userID, date1, date2);

        ArrayList<Shift> shifts3 = new ArrayList<>();
        shifts3.add(s4);
        shifts3.add(s5);

        for (Shift s: shifts2) {
            for (Shift x: filtered) {
                if (x != s) {
                    System.out.println("getSchedule has incorrect out of filtered dates");
                }
            }
        }

        //sequential testing for addShift and removeShift



        if (m.addShifts(userID, s2) == false) {
            System.out.println("addShift did not correctly add a shift");
        }

        if (m.addShifts(userID, s3) == false) {
            System.out.println("addShift did not correctly add a shift");
        }

        if (m.addShifts(userID, s3) == false) {
            System.out.println("addShift did not correctly add a shift");
        }

        if (m.addShifts(userID, s5) == false) {
            System.out.println("addShift did not correctly add a shift");
        }

        if (m.removeShift(userID, s5) == false) {
            System.out.println("removeShift did not correctly add a shift");
        }


        if (m.removeShift(userID, s4) == false) {
            System.out.println("removeShift did not correctly add a shift");
        }

        if (m.removeShift(userID, s3) == false) {
            System.out.println("removeShift did not correctly add a shift");
        }

        if (m.removeShift(userID, s2) == false) {
            System.out.println("removeShift did not correctly add a shift");
        }


        m.addShifts(userID, s1);
        m.addShifts(userID, s2);
        m.addShifts(userID, s3);

        if(m.modifyShift(userID, date1, s1) == false) {
            System.out.println("modifyShift did not correctly modify the existing shift");
        }

        if(m.modifyShift(userID, date2, s2) == false) {
            System.out.println("modifyShift did not correctly modify the existing shift");
        }

        if(m.modifyShift(userID, date1, s3) == false) {
            System.out.println("modifyShift did not correctly modify the existing shift");
        }

        m.removeShift(userID,s3);
        m.removeShift(userID, s2);
        m.removeShift(userID, s1);
        date1.setTime(1);
        date2.setTime(30);

        if (m.getSchedule(userID, date1, date2) != null) {
            System.out.println("getSchedule did not correctly return null on empty schedule");
        }

        //sales tests with sales objects from default constructor

        if (m.addSales(sale1) == false) {
            System.out.println("addSale did not correctly add sale to sales container");
        }

        if (m.addSales(sale2) == false) {
            System.out.println("addSale did not correctly add sale to sales container");
        }

        if (m.addSales(sale3) == false) {
            System.out.println("addSale did not correctly add sale to sales container");
        }

        if (m.allSales.get(0) != sale1) {
            System.out.println("addSale container was not correctly updated after sale addition");
        }

        if (m.allSales.get(1) != sale2) {
            System.out.println("addSale container was not correctly updated after sale addition");
        }

        if (m.allSales.get(2) != sale3) {
            System.out.println("addSale container was not correctly updated after sale addition");
        }

        sale1.setInvoiceNumber("12345");
        sale2.setInvoiceNumber("789");
        sale3.setInvoiceNumber("613412");

        m.addSales(sale1);
        m.addSales(sale2);
        m.addSales(sale3);

        if (m.getSale("12345").getInvoiceNumber().compareTo("12345") != 1) {
            System.out.println("getSale did nto return correct invoice number");
        }

        if (m.getSale("789").getInvoiceNumber().compareTo("789") != 1) {
            System.out.println("getSale did nto return correct invoice number");
        }

        if (m.getSale("613412").getInvoiceNumber().compareTo("613412") != 1) {
            System.out.println("getSale did nto return correct invoice number");
        }

    }
    */

}



