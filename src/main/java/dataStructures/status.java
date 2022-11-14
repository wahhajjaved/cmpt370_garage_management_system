package dataStructures;

public class status {
	Tool tools;
	Vehicle vehicle;

	public Tool getTools() {
		return tools;
	}

	public void setTools(Tool tools) {
		this.tools = tools;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle) {
		this.vehicle = vehicle;
	}

	public String toString() {
		return "STATUS:\n" +
				" Tools: " + this.tools.toString() + "\n" +
				" Vehicle: " + this.vehicle.toString() + "\n";
	}
}
