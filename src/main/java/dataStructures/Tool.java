package dataStructures;

public class Tool {
	String toolName;
	String toolStatus;

	public String getToolName() {
		return toolName;
	}

	public void setToolName(String toolName) {
		this.toolName = toolName;
	}

	public String getToolStatus() {
		return toolStatus;
	}

	public void setToolStatus(String toolStatus) {
		this.toolStatus = toolStatus;
	}

	public java.lang.String toString() {
		return "TOOL:\n" +
				" ToolName: " + this.toolName + "\n" +
				" ToolStatus: " + this.toolStatus + "\n";
	}
}
