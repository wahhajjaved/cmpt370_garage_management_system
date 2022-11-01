/**
 * The backend for the garage management system
 */
package interfaces;


import java.util.ArrayList;
import java.util.Date;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;


public interface ModelInterface {

    /**
     * Verifies the login information of the user
     *
     * @param userName username of the person logging in
     * @param password the hash of the password
     * @return true if login accepted, flase if not
     */
    public Boolean verifyLogin(String userName, String password);

    /**
     * Gets the schedule for all employees between the specified dates.
     *
     * @param startDate start of the requested range, inclusive
     * @param EndDate   end of the requested range, inclusive
     * @return A schedule object for each day requested
     */
    ArrayList<Shift> getSchedule(String userID, Date startDate, Date EndDate);

    /**
     * This method creates a Shift object, You can remove it, but I don't know how else we're able to logically implement
     * the functions that need it (ie. addShift(), removeShift(), etcc)
     *
     * @param date The date of the shift
     * @param startTime The start time of the shift
     * @param endTime The end time of the shift
     * @return
     */
    protected Shift createShift(Data date, Data startTime, Data endTime)

    /**
     * Schedules an employee for a specific shift
     *
     * @param userID the id of the employee to schedule
     * @param shift  details of the shift to add
     * @return true if the shift was scheduled, false if adding shift failed
     */
    boolean addShifts(String userID, Shift shift);

    /**
     * Removes a scheduled shift
     *
     * @param userID employee whose shift has to be removed
     * @param shift  the shift to remove
     * @return true if the shift was successfully, false if there was an error
     */
    boolean removeShift(String userID, Shift shift);

    /**
     * Modifies an employee's scheduled shift
     *
     * @param userID employee whose shift has to be removed
     * @param shift  the shift to remove
     * @param date   the date of the shift to modify
     * @return true if the shift was successfully, false if there was an error
     */
    boolean modifyShift(String userID, Date date, Shift shift);

    /**
     * Gets the employee information for all employees in the database
     *
     * @return employee personal information for all employees
     */
    ArrayList<EmployeeData> getAllEmployees();

    /**
     * Gets the employee information for a specific employee
     *
     * @param employeeID the id of the employee
     * @return the data of an employee
     */
    EmployeeData getEmployee(String employeeID);

    /**
     * Add a new employee to the database
     *
     * @param employee the employee to add
     */
    void addEmployee(EmployeeData employee);

    /**
     * Remove an employee from the database
     *
     * @param removeID the id of the employee to remove
     */
    void removeEmployee(String removeID);

    /**
     * Adds the invoice to the database
     *
     * @param sale the invoice to be added
     */
    void addSales(Sale sale);

    /**
     * gets all sales between the specified start date and end date
     *
     * @param startDate the starting date of the range
     * @param endDate   the ending date of the range
     * @return All sales between thd specified dates
     */
    ArrayList<Sale> getSalesHistory(Date startDate, Date endDate);

    /**
     * returns a specific sale
     *
     * @param invoice the invoice number for sale
     * @return the sale associated with the invoice argument
     */
    Sale getSale(String invoice);

}





