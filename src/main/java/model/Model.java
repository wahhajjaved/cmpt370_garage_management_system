package model;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;
import interfaces.ModelInterface;

import java.util.ArrayList;
import java.util.Date;

//test commit
public class Model implements ModelInterface {

	//Database dataBase = new SerializedDatabase();
	@Override
	public Boolean verifyLogin(String userName, String password) {
		if (userName == null || password == null) {
			return null;
		}

		return null;
	}

	@Override
	public ArrayList<Shift> getSchedule(String userID, Date startDate, Date EndDate) {
		if (userID == null || startDate == null || EndDate == null) {
			return null;
		}
		return null;
	}

	@Override
	public boolean addShifts(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		}
		return false;

	}

	@Override
	public boolean removeShift(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		}
		return false;
	}

	@Override
	public boolean modifyShift(String userID, Date date, Shift shift) {
		if (userID == null || date == null || shift == null) {
			return false;
		}
		return false;
	}

	@Override
	public ArrayList<EmployeeData> getAllEmployees() {

		return null;
	}

	@Override
	public EmployeeData getEmployee(String employeeID) {
		if (employeeID == null) {
			return null;
		}
		return null;
	}

	@Override
	public void addEmployee(EmployeeData employee) {
		if (employee == null) {
			return;
		}

	}

	@Override
	public void removeEmployee(String removeID) {
		if (removeID == null) {
			return;
		}

	}

	@Override
	public void addSales(Sale sale) {
		if (sale == null) {
			return;
		}

	}

	@Override
	public ArrayList<Sale> getSalesHistory(Date startDate, Date endDate) {
		if (startDate == null || endDate == null) {
			return null;
		}
		return null;
	}

	@Override
	public Sale getSale(String invoice) {
		if (invoice == null) {
			return null;
		}
		return null;
	}
}
