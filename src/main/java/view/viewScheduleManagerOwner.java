package view;

import dataStructures.Shift;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import model.shiftView;

public class viewScheduleManagerOwner {
    public Group viewSchedule;
    public Button goBack;
    public Button quit;
    public ListView<shiftView> employeeSchedule;

    public void view(){

        viewSchedule = new Group();
        goBack = new Button(" Go Back");
        quit = new Button();
        employeeSchedule = new ListView<>();
        employeeSchedule.setPrefSize(600,400);
        goBack.setLayoutX(500);
        goBack.setLayoutY(500);
        viewSchedule.getChildren().addAll(goBack, quit, employeeSchedule);
    }
}
