package view;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class employeeClockIn {
    public Button clockInButton;
    public VBox employeeClockInView(){
        /*
        LocalTime time = LocalTime.now();
        String s = String.valueOf(time);
        String ft = s.length() < 2 ? s : s.substring(0, 5);
        System.out.println(ft);
        */
        VBox clockInBox = new VBox();
        clockInBox.setAlignment(Pos.CENTER);
        clockInButton = new Button("Clock In");
        clockInBox.getChildren().add(clockInButton);
        return clockInBox;
    }
}
