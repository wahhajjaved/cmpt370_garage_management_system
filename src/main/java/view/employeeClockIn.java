package view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class employeeClockIn {
    public Button clockInButton;
    public VBox employeeClockInView(){
        VBox clockInBox = new VBox();
        clockInBox.setAlignment(Pos.CENTER);
        clockInButton = new Button("Clock In");
        clockInBox.getChildren().add(clockInButton);
        return clockInBox;
    }
}
