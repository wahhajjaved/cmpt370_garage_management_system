package view;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;

public class viewSchedule {
    public Group viewSchedule;
    public Button goBack;
    public Button quit;
    public ComboBox<String> employeeName;
    public ListView<String> employeeSchedule;

    public void view(){

        viewSchedule = new Group();
        goBack = new Button(" Go Back");
        quit = new Button();
        employeeName = new ComboBox<>();
        employeeSchedule = new ListView<>();
        employeeName.setLayoutX(400);
        employeeName.setLayoutY(400);
        employeeName.getItems().addAll("Employee 1", "Employee 2", "Employee 3");
        goBack.setLayoutX(500);
        goBack.setLayoutY(500);
        viewSchedule.getChildren().addAll(employeeName,goBack, quit, employeeSchedule);
    }
}
