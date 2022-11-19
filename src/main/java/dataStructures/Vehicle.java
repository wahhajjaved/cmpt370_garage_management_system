package dataStructures;

public class Vehicle {
	String plateNumber;

	String vehicleStatus;

	String stallNumber; //0 if vehicle not in any of the stalls

	public String getPlateNumber() {
		return plateNumber;
	}

	public void setPlateNumber(String plateNumber) {
		this.plateNumber = plateNumber;
	}

	public String getVehicleStatus() {
		return vehicleStatus;
	}

	public void setVehicleStatus(String vehicleStatus) {
		this.vehicleStatus = vehicleStatus;
	}

	public String getStallNumber() {return stallNumber;}

	public void setStallNumber(String stallNumber) {this.stallNumber = stallNumber;}

	public java.lang.String toString() {
		return "VEHICLE:\n" +
				" Plate Number: " + this.plateNumber + "\n" +
				" vehicleStatus: " + this.vehicleStatus + "\n" +
				" stallNUmber(value of -1 = not in any stalls): " + this.stallNumber + "\n";
	}


}
