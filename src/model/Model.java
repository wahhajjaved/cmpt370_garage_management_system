package model;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;
import interfaces.ModelInterface;

import java.util.ArrayList;
import java.util.Date;

public class Model implements ModelInterface {
	@Override
	public Boolean verifyLogin(String userName, String password) {
		return null;
	}

	@Override
	public ArrayList<Shift> getSchedule(String userID, Date startDate, Date EndDate) {
		return null;
	}

	@Override
	protected Shift createShift(Data date, Data startTime, Data endTime) {
		return new Shift(date, startTime, endTime);
	}
	@Override
	public boolean addShifts(String userID, Shift shift) {


	}

	@Override
	public boolean removeShift(String userID, Shift shift) {
		return false;
	}

	@Override
	public boolean modifyShift(String userID, Date date, Shift shift) {
		return false;
	}

	@Override
	public ArrayList<EmployeeData> getAllEmployees() {
		return null;
	}

	@Override
	public EmployeeData getEmployee(String employeeID) {
		return null;
	}

	@Override
	public void addEmployee(EmployeeData employee) {

	}

	@Override
	public void removeEmployee(String removeID) {

	}

	@Override
	public void addSales(Sale sale) {

	}

	@Override
	public ArrayList<Sale> getSalesHistory(Date startDate, Date endDate) {
		return null;
	}

	@Override
	public Sale getSale(String invoice) {
		return null;
	}
}
