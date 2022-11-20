package dataStructures;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Tool {
	String toolName;
	String toolId;
	String toolStatus;

	String repairDescription;

	String currentInvoiceId;

	Map<String, String> invoiceHistory = new HashMap<>();

	public String getToolName() {
		return toolName;
	}

	public String getToolId() {
		return toolId;
	}

	public void setToolName(String toolName) {
		this.toolName = toolName;
	}

	public void setToolId(String toolId) {
		this.toolId = toolId;
		this.currentInvoiceId = toolId;
	}

	public String getToolStatus() {
		return toolStatus;
	}

	public void setToolStatus(String toolStatus) {
		this.toolStatus = toolStatus;
	}

	public void setRepairDescription(String repairdes) {
		this.repairDescription = repairdes;
	}

	public void setInvoiceHistoryInstance(String invoiceID, String record) {
		this.currentInvoiceId = invoiceID;
		this.invoiceHistory.put(invoiceID, record);
	}

	public String getInvoiceHistoryInstance(String invoiceId) {
		return this.invoiceHistory.get(invoiceId);
	}


	public java.lang.String toString() {
		return  " Invoice ID: " + this.currentInvoiceId + "\n" +
				" ToolId/MachineId: "  + this.toolId + "\n" +
				" ToolName/MachineName: " + this.toolName + "\n" +
				" ToolStatus/MachineStatus: " + this.toolStatus + "\n" +
				" Repair Description: " + this.repairDescription + "\n";
	}
}
