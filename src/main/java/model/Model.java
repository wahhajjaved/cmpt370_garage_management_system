package model;

import dataStructures.EmployeeData;
import dataStructures.Sale;
import dataStructures.Shift;
import interfaces.Database;
import interfaces.ModelInterface;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class Model implements ModelInterface {
	ArrayList<Sale> allSales;
	Map<String,EmployeeData> allEmployeeData;
	Database dataBase;
	@Override
	public Boolean verifyLogin(String userName, String password) {
		if (userName == null || password == null) {
			return null;
		}

		return null;
	}

	@Override
	public ArrayList<Shift> getSchedule(String userID, Date startDate, Date endDate) {
		if (userID == null || startDate == null || endDate == null) {
			return null;
		}

		ArrayList<Shift> modifiedschd = new ArrayList<>(); // filtered dates
		ArrayList<Shift> shifts = SerializedDatabase.getInstance().getShifts().get(userID); // retrieve employees schedule
		/*for (Shift s : shifts) {
			//if (s.getDate().after(startDate) && s.getDate().before(endDate)) { // check condition
				modifiedschd.add(s);
			}
		}*/
		return modifiedschd;
	}

	@Override
	public boolean addShifts(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		} else {
			SerializedDatabase.getInstance().getShifts().get(userID).add(shift);
			return true;
		}
	}

	@Override
	public boolean removeShift(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		} else {
			SerializedDatabase.getInstance().getShifts().get(userID).remove(shift);
			return true;
		}
	}

	@Override
	public boolean modifyShift(String userID, Date date, Shift shift) {
		if (userID == null || date == null || shift == null) {
			return false;
		} else {
			ArrayList<Shift> shifts = SerializedDatabase.getInstance().getShifts().get(userID);

			for (Shift s: shifts) {
				if (s == shift) {
					//s.setDate(date);
				}
			}
			return true;
		}
	}

	@Override
	public Map<LocalDate, ArrayList<Shift>> getSchedules(LocalDate startDate, LocalDate endDate) {
		return null;
	}

	@Override
	public Map<LocalDate, ArrayList<Shift>> getSchedule(String id, LocalDate startDate, LocalDate endDate) {
		return null;
	}

	@Override
	public boolean addShifts(List<Shift> shifts) {
		return false;
	}

	@Override
	public boolean addShift(List<Shift> shift) {
		return false;
	}

	@Override
	public boolean deleteShifts(LocalDate start, LocalDate end) {
		return false;
	}

	@Override
	public boolean deleteShifts(String id, LocalDate start, LocalDate end) {
		return false;
	}

	@Override
	public ArrayList<EmployeeData> getAllEmployees() {
		ArrayList<EmployeeData> dataList = new ArrayList<>();
		for (EmployeeData employee : allEmployeeData.values()) {
			dataList.add(employee);
		}
		return dataList;
	}

	@Override
	public EmployeeData getEmployee(String employeeID) {
		if (employeeID == null) {
			return null;
		}
		return allEmployeeData.get(employeeID);
	}

	@Override
	public void addEmployee(EmployeeData employee) {
		if (employee == null) {
			return;
		}
		allEmployeeData.put(employee.getId(), employee);

	}

	@Override
	public void removeEmployee(String removeID) {
		if (removeID == null) {
			return;
		}
		allEmployeeData.remove(removeID);

	}

	@Override
	public boolean addSales(Sale sale) {
		if (sale == null) {
			return false;
		}
		allSales.add(sale);
		return true;
	}

	@Override
	public ArrayList<Sale> getSalesHistory(Date startDate, Date endDate) {
		if (startDate == null || endDate == null) {
			return null;
		}
		ArrayList<Sale> history = new ArrayList<>();
		for (Sale s : this.allSales) {
			/*if (s.getDate().after(startDate) && s.getDate().before(endDate)) {
				history.add(s);
			}*/
		}
		return history;
	}

	@Override
	public Sale getSale(String invoice) {
		if (invoice == null) {
			return null;
		}
		for (Sale s : this.allSales) {
			if (s.getInvoiceNumber().compareTo(invoice) == 1) { // find invoice
				return s;
			}
		}
		return null;
	}
}
