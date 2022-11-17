/*
package model;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;

public class HarminderTests {

    //data and input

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
}
*/
