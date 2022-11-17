/**
 * The backend for the garage management system
 */
package interfaces;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;
import dataStructures.Shiftv2;


public interface ModelInterface {

    /**
     * Verifies the login information of the user
     *
     * @param userName username of the person logging in
     * @param password the hash of the password
     * @return true if login accepted, flase if not
     */
    Boolean verifyLogin(String userName, String password);




    /**************************************************************************
     *                  Deprecated METHODS
     *************************************************************************/
                        /**
                         * Gets the schedule for all employees between the specified dates.
                         *
                         * @param startDate start of the requested range, inclusive
                         * @param EndDate   end of the requested range, inclusive
                         * @return A schedule object for each day requested
                         */
                        @Deprecated
                        ArrayList<Shift> getSchedule(String userID, LocalDateTime startDate, LocalDateTime EndDate);

                        /**
                         * Gets the schedule for all employees between the specified dates.
                         *
                         * @param startDate start of the requested range, inclusive
                         * @param EndDate   end of the requested range, inclusive
                         * @return A schedule object for each day requested
                         */
                        @Deprecated
                        ArrayList<Shift> getSchedule(String userID, Date startDate, Date EndDate);

                        /**
                         * Schedules an employee for a specific shift
                         *
                         * @param userID the id of the employee to schedule
                         * @param shift  details of the shift to add
                         * @return true if the shift was scheduled, false if adding shift failed
                         */
                        @Deprecated
                        boolean addShifts(String userID, Shift shift);

                        /**
                         * Removes a scheduled shift
                         *
                         * @param userID employee whose shift has to be removed
                         * @param shift  the shift to remove
                         * @return true if the shift was successfully, false if there was an error
                         */
                        @Deprecated
                        boolean removeShift(String userID, Shift shift);

                        /**
                         * Modifies an employee's scheduled shift
                         *
                         * @param userID employee whose shift has to be removed
                         * @param shift  the shift to remove
                         * @param date   the date of the shift to modify
                         * @return true if the shift was successfully, false if there was an error
                         */
                        @Deprecated
                        boolean modifyShift(String userID, LocalDateTime date, Shift shift);

                        /**
                         * Modifies an employee's scheduled shift
                         *
                         * @param userID employee whose shift has to be removed
                         * @param shift  the shift to remove
                         * @param date   the date of the shift to modify
                         * @return true if the shift was successfully, false if there was an error
                         */
                        @Deprecated
                        boolean modifyShift(String userID, Date date, Shift shift);

    /**
     * Gets the schedule for all employees between the specified dates.
     * null startDate and startDate values get the schedule for the current week
     * valid start and null end get shifts between start and start + 1 week inclusive
     * null start and valid end gets all shifts between today and end inclusive
     * @param startDate start of the requested range, inclusive
     * @param endDate   end of the requested range, inclusive
     * @return A schedule object for each day requested
     */
    Map<LocalDate, ArrayList<Shiftv2>> getSchedules(LocalDate startDate, LocalDate endDate);

    /**
     * Gets the schedule for a particular employees between the specified dates.
     * null startDate and startDate values get the schedule for the current week
     * valid start and null end get shifts between start and start + 1 week inclusive
     * null start and valid end gets all shifts between today and end inclusive
     * @param id id of the employee
     * @param startDate start of the requested range, inclusive
     * @param endDate   end of the requested range, inclusive
     * @return A schedule object for each day requested
     */
    Map<LocalDate, ArrayList<Shiftv2>> getSchedule(String id, LocalDate startDate, LocalDate endDate);


    /**
     * Adds multiple shifts to the database
     * @param shifts shifts to add
     * @precon shift is not null
     * @postcon shifts have been added to the database, overwriting previous shifts
     *  if user id and date match
     * @return true if shift was added, false if an error was encountered
     */
    boolean addShifts(List<Shiftv2> shifts);


    /**
     * Adds a shift to the database
     * @param shift shift to add
     * @precon shift is not null
     * @postcon shift has been added to the database, overwriting any previous shift
     *  if user id and date match
     * @return true if shift was added, false if an error was encountered
     */
    boolean addShift(Shiftv2 shift);


    /**
     * deletes all shifts between the specified dates inclusively
     * @param start start date of the query
     * @param end end date of the query
     * @postcon shifts for all employees between the start and end dates, inclusive,
     * 		have been deleted
     * 		valid start and null end will delete shifts only on the start date
     * 	    equal start and end will do the same
     * 		null start and null end deletes all shifts for the current week
     * 		null start and valid end deletes all shifts from the current date upto end
     * @return false if an error was encountered. True otherwise
     */
    public boolean deleteShifts(LocalDate start, LocalDate end);


    /**
     * deletes all shifts for a particular employee between the specified dates
     * @param id the id of the employee
     * @param start start date of the query
     * @param end end date of the query
     * @precon id is not null,
     * @postcon shifts for the employee between the start and end dates, inclusive, have deleted
     * 		valid start and null end will delete shift only on the start date
     * 		null start and null end deletes all shifts for the current week
     * 		null start and valid end deletes all shifts from the current date upto end
     * @return false if there was an error
     */
    public boolean deleteShifts(String id, LocalDate start, LocalDate end);


    /**************************************************************************
                          EMPLOYEE DATA METHODS
     *************************************************************************/

    /**
     * Gets the employee personal information for all employees in the database
     * @return employee personal information for all employees
     */
    ArrayList<EmployeeData> getAllEmployees();

    /**
     * Gets the employee information for a specific employee
     * @param employeeID the id of the employee
     * @precon employeeID is not null
     * @throws IllegalArgumentException if employeeID is null
     * @return the data of an employee, null if employee was not found
     */
    EmployeeData getEmployee(String employeeID);

    /**
     * Add a new employee to the database
     * @param employee the employee to add
     * @precon employee is not null
     * @throws IllegalArgumentException if employee is null
     */
    void addEmployee(EmployeeData employee);

    /**
     * Remove an employee from the database
     * @param removeID the id of the employee to remove
     * @throws IllegalArgumentException if employee is null
     */
    void removeEmployee(String removeID);


    /**************************************************************************
                       SALES METHODS
     *************************************************************************/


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
    ArrayList<Sale> getSalesHistory(LocalDateTime startDate, LocalDateTime endDate);

    /**
     * returns a specific sale
     *
     * @param invoice the invoice number for sale
     * @return the sale associated with the invoice argument
     */
    Sale getSale(String invoice);

}





