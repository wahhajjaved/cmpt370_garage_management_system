/*
package model;

import dataStructures.EmployeeData;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

public class ElginTest{
    public static void main(String[] args) {
        //This is a test of the methods Elgin implemented, which includes
        //getAllEmployees(),getEmployee(), addEmployee(), removeEmployee()
        //Test will be split into 3 chunks, 1st chunk = when model has no data stored in it, 2nd chunk = when model only has
        //one employee data stored in it. 3rd chunk = is whne there's 2 or more employee data stored in model

        //instatiating things required for testing
        //empty Model object
        Model modelTest = new Model();

        //Testing on empty Model
        //if there's an employee data in an empty EmployeeData Array list
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("getAllEmployees().isEmpty(): returned True on an empty EmployeeData arraylist when it's suppose to be False");
        }

        if (modelTest.getEmployee("rob432") != null) {
            System.out.println("getEmployee(): should have returned null on a empty employee data and with no key existing");
        }
        //Integration testing for addEmployee() and removeEmployee()
        modelTest.addEmployee(null);
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("addEmployee(null) Integration:getAllEmployees().isEmpty(): returned True on an empty EmployeeData arraylist when it's suppose to be False");
        }
        modelTest.removeEmployee(null);
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("removeEmployee(null) Integration:getAllEmployees().isEmpty(): returned True on an empty EmployeeData arraylist when it's suppose to be False");
        }

        //Testing on Model with 1 employee data
        Date employee1DOB = new Date(1904, Calendar.APRIL,22);
        //EmployeeData employee1 = new EmployeeData("rob432", "Robert","J.","Oppenheimer","306332150", "" +
              //  "RjHeimer@yahoo.com", employee1DOB, "123123123","Manager");
        //Integration testing for addEmployee() and removeEmployee()
        modelTest.addEmployee(null);
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("addEmployee(null) Integration:getAllEmployees().isEmpty(): returned True on an empty EmployeeData arraylist when it's suppose to be False");
        }

        if (modelTest.getAllEmployees().isEmpty()) {
            System.out.println("getAllEmployees().isEmpty(): returned True on an EmployeeData w/ 1 employee datat stored" +
                    "arraylist when it's suppose to be False");
        }
        //if (modelTest.getEmployee("rob432") != employee1) {
        //    System.out.println("getEmployee(): should have returned the only employee data in model");
       // }

        modelTest.removeEmployee("rob432");
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("removeEmployee(rob432) Integration:getAllEmployees().isEmpty(): returned True on an empty EmployeeData arraylist when it's suppose to be False");
        }

        //Testing on Model with 2 employee data
        //Integration testing for addEmployee() and removeEmployee()
        //reAdding 1st employee(Robert Opppenheimer) who was deleted from the method  above
        //modelTest.addEmployee(employee1);
        //Adding a new second employee(Stephen Curry)
        Date employee2DOB = new Date(1988, Calendar.MARCH, 14);
        //EmployeeData employee2 = new EmployeeData("wsc308", "Wardell","Stephen","Curry",
        //        "306378901","stephCurry@mgail.com",employee2DOB, "123456789", "Cashier" );
       // modelTest.addEmployee(employee2);

        ArrayList<EmployeeData> expectedList = new ArrayList<>();
        //expectedList.add(employee1); expectedList.add(employee2);

        if (!modelTest.getAllEmployees().equals(expectedList)) {
            System.out.println("EmployeeData contents isn't what's expected for EmployeeData ArrayList with 2 employeeData");
        }

        if (modelTest.getEmployee("rob432") != employee1) {
            System.out.println("getEmployee(): should have returned rob432 employee data in model w/ 2 employeedata");
        }

        if (modelTest.getEmployee("wsc308") != employee2) {
            System.out.println("getEmployee(): should have returned wsc308 employee data in model w/ 2 employeedata");
        }

        //remove rob oppenheimer data from expectedlist as well to compare
        expectedList.remove(employee1);
        modelTest.removeEmployee("rob432");
        if (!modelTest.getAllEmployees().equals(expectedList)) {
            System.out.println("removeEmployee(rob432) Integration:getAllEmployees().equals(expectedList):" +
                    " returned False after removing 1 employeedata, should have 1 more employeedata remaining");
        }
        //remove rob oppenheimer data from expectedlist as well to compare
        expectedList.remove(employee2);
        modelTest.removeEmployee("wsc308");
        if (!modelTest.getAllEmployees().isEmpty()) {
            System.out.println("removeEmployee(wssc308) Integration:getAllEmployees().isEmpty():" +
                    " returned False after removing 1 employeedata, should have 0 more employeedata remaining");
        }


    }
}
*/
