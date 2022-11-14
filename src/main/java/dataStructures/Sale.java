package dataStructures;

import java.time.LocalDateTime;

public class Sale {
	String firstName;
	String lastName;
	String invoiceNumber;
	String price;
	String plateNumber;
	String vehicleStatus;
	LocalDateTime date;

	public LocalDateTime getDate() {return date;}

	public void setDate(LocalDateTime date) {this.date = date;}
	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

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

	public String toString() {
		return "SALE:\n"
				+ " FirstName: " + this.firstName + "\n"
				+ " LastName: " + this.lastName + "\n"
				+ " InvoiceNumber: " + this.invoiceNumber + "\n"
				+ " Price: " + this.price + "\n"
				+ " PlateNumber: " + this.plateNumber+ "\n"
				+ " VehicleStatus: " + this.vehicleStatus+ "\n"
				+ " Date: " + this.date + "\n";
	}
}

