package dataStructures;

public class Vehicle {
	String plateNumber;

	String vehicleStatus;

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

	public java.lang.String toString() {
		return "VEHICLE:\n" +
				" Plate Number: " + this.plateNumber + "\n" +
				" vehicleStatus: " + this.vehicleStatus + "\n";
	}


}
