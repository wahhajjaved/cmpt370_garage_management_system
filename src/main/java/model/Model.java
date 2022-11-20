package model;

import dataStructures.*;
import interfaces.Database;
import interfaces.ModelInterface;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDate;
import java.time.temporal.TemporalAdjuster;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

public class Model implements ModelInterface {
	ArrayList<Sale> allSales;
	Map<String,EmployeeData> allEmployeeData;

	Map<String,Tool> repairQueue;
	Database dataBase;
	@Override
	public Boolean verifyLogin(String userName, String password) {
		if (userName == null || password == null) {
			return null;
		}

		return null;
	}

	@Deprecated
	@Override
	public ArrayList<Shift> getSchedule(String userID, LocalDateTime startDate, LocalDateTime endDate) {
		if (userID == null || startDate == null || endDate == null) {
			return null;
		}

		ArrayList<Shift> modifiedschd = new ArrayList<>(); // filtered dates
		ArrayList<Shift> shifts = SerializedDatabase.getInstance().getShifts().get(userID); // retrieve employees schedule
		for (Shift s : shifts) {
			if (s.getDate().isAfter(ChronoLocalDate.from(startDate)) && s.getDate().isBefore(ChronoLocalDate.from(endDate))) { // check condition
				modifiedschd.add(s);
			}
		}
		return modifiedschd;
	}

	@Deprecated
	@Override
	public ArrayList<Shift> getSchedule(String userID, Date startDate, Date EndDate) {
		return null;
	}

	@Deprecated
	@Override
	public boolean addShifts(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		} else {
			SerializedDatabase.getInstance().getShifts().get(userID).add(shift);
			return true;
		}
	}

	@Deprecated
	@Override
	public boolean removeShift(String userID, Shift shift) {
		if (userID == null || shift == null) {
			return false;
		} else {
			SerializedDatabase.getInstance().getShifts().get(userID).remove(shift);
			return true;
		}
	}

	@Deprecated
	@Override
	public boolean modifyShift(String userID, LocalDateTime date, Shift shift) {
		if (userID == null || date == null || shift == null) {
			return false;
		} else {
			ArrayList<Shift> shifts = SerializedDatabase.getInstance().getShifts().get(userID);

			for (Shift s: shifts) {
				if (s == shift) {
					s.setDate(LocalDate.from(date));
				}
			}
			return true;
		}
	}

	@Deprecated
	@Override
	public boolean modifyShift(String userID, Date date, Shift shift) {
		return false;
	}

	@Override
	public Map<LocalDate, List<Shiftv2>> getSchedules(LocalDate startDate, LocalDate endDate) {
		return  getSchedules(new ArrayList<>(), startDate, endDate);
	}

	@Override
	public Map<LocalDate, List<Shiftv2>> getSchedule(String id, LocalDate startDate, LocalDate endDate) {
		if(id == null)
			throw new IllegalArgumentException();

		List<String> ids = new ArrayList<>();
		ids.add(id);
		return  getSchedules(ids, startDate, endDate);
	}

	private Map<LocalDate, List<Shiftv2>> getSchedules(List<String> ids, LocalDate startDate, LocalDate endDate) {
		if(ids == null)
			throw new IllegalArgumentException();

		LocalDate start;
		LocalDate end;
		if(startDate == null && endDate == null){
			start = LocalDate.now().with(
					TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
			end = LocalDate.now().with(
					TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
		}
		else if(startDate != null && endDate == null){
			start = startDate;
			end = startDate.plusWeeks(1);
		}
		else if (startDate == null && endDate != null){
			start = LocalDate.now();
			end = endDate;
		}
		else{
			start = startDate;
			end = endDate;
		}

		Map<LocalDate, List<Shiftv2>> resultMap = new TreeMap<>();
		List<Shiftv2> shifts = model.Database.readShifts(ids, start, end);

		//convert list to map
		for(Shiftv2 shift : shifts){
			LocalDate key = shift.getStartTime().toLocalDate();
			if(!resultMap.containsKey(key)){
				resultMap.put(key, new ArrayList<>());
			}
			resultMap.get(key).add(shift);
		}
		return  resultMap;
	}

	@Override
	public boolean addShifts(List<Shiftv2> shifts) {
		if(shifts == null || shifts.isEmpty() )
			throw new IllegalArgumentException();
		return model.Database.updateShifts(shifts);
	}

	@Override
	public boolean addShift(Shiftv2 shift) {
		if(shift == null)
			throw new IllegalArgumentException();

		List<Shiftv2> shifts = new ArrayList<>();
		shifts.add(shift);
		return addShifts(shifts);
	}

	@Override
	public boolean deleteShifts(LocalDate start, LocalDate end) {
		if(start == null || end == null)
			throw new IllegalArgumentException();

		return deleteShifts(new ArrayList<>(), start, end);
	}

	@Override
	public boolean deleteShifts(String id, LocalDate start, LocalDate end) {
		if(id == null)
			throw new IllegalArgumentException();

		List<String> ids = new ArrayList<>();
		ids.add(id);
		return deleteShifts(ids, start, end );
	}
	private boolean deleteShifts(List<String> ids, LocalDate startDate, LocalDate endDate){
		if(ids == null)
			throw new IllegalArgumentException();

		LocalDate start;
		LocalDate end;
		if(startDate == null && endDate == null){
			start = LocalDate.now().with(
					TemporalAdjusters.previousOrSame(DayOfWeek.SUNDAY));
			end = LocalDate.now().with(
					TemporalAdjusters.nextOrSame(DayOfWeek.SATURDAY));
		}
		else if(startDate != null && endDate == null){
			start = startDate;
			end = startDate.plusWeeks(1);
		}
		else if (startDate == null && endDate != null){
			start = LocalDate.now();
			end = endDate;
		}
		else{
			start = startDate;
			end = endDate;
		}

		return model.Database.deleteShifts(ids, start, end);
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
		return model.Database.readEmployee(employeeID);
	}

	@Override
	public void addEmployee(EmployeeData employee) {
		if (employee == null) {
			return;
		}
		model.Database.updateEmployee(employee);

	}

	@Override
	public void removeEmployee(String removeID) {
		if (removeID == null) {
			return;
		}
		allEmployeeData.remove(removeID);

	}

	@Override
	public void addSales(Sale sale) {
		if (sale == null) {
			return;
		}
		allSales.add(sale);
	}

	@Override
	public ArrayList<Sale> getSalesHistory(LocalDateTime startDate, LocalDateTime endDate) {
		if (startDate == null || endDate == null) {
			return null;
		}
		ArrayList<Sale> history = new ArrayList<>();
		for (Sale s : this.allSales) {
			if (s.getDate().isAfter(startDate) && s.getDate().isBefore(endDate)) {
				history.add(s);
			}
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

	public void addRepair(Tool newRepair, String firstinvoiceId) {
		if (newRepair == null) {
			return;
		}
		newRepair.setInvoiceHistoryInstance(firstinvoiceId, newRepair.toString());
		repairQueue.put(newRepair.getToolId(), newRepair);

	}

	public Tool getRepair(String toolId) {
		if (toolId == null) {
			return null;
		}
		return repairQueue.get(toolId);

	}

	public int removeRepair(String toolId, String statusUpdate) {
		if (toolId == null) {
			return -1;
		}

		if (statusUpdate != null) { //if there is a status update added, this is not always required
			repairQueue.get(toolId).setToolStatus(statusUpdate);
		}

		repairQueue.remove(toolId);

		if (repairQueue.containsKey(toolId)) {
			return -1;
		}
		else {
			return 1;
		}
	}

	public void updateRepairStatus(String toolId, String status, String newInvoiceId) {
		if (toolId == null) {
			return;
		}
		if (status == null) {
			return;
		}

		repairQueue.get(toolId).setToolStatus(status);
		repairQueue.get(toolId).setInvoiceHistoryInstance(newInvoiceId, repairQueue.get(toolId).toString());
	}

	public void updateRepairDescription(String toolId, String description, String newInvoiceId) { //new invoice instance
		if (toolId == null) {
			return;
		}
		if (description == null) {
			return;
		}
		repairQueue.get(toolId).setRepairDescription(description);
		repairQueue.get(toolId).setInvoiceHistoryInstance(newInvoiceId, repairQueue.get(toolId).toString());
	}

	public String getPreviousRepairInvoice(String toolId, String invoiceId) { //new invoice instance
		if (invoiceId == null) {
			return null;
		}

		if (toolId == null) {
			return null;
		}

		return repairQueue.get(toolId).getInvoiceHistoryInstance(invoiceId);
	}
}
