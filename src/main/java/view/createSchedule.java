package view;

import javafx.scene.Group;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class createSchedule {
    public void cSchedule(){
        Group createSchedule = new Group();

        Label selectEmployeeLabel = new Label("Select Employee");
        ComboBox<String> employeeName = new ComboBox<>();
        employeeName.getItems().addAll("Employee 1", "Employee 2", "Employee 3");

        HBox mondayBox = new HBox();
        Label mondayLabel = new Label("Monday");
        ComboBox<String> mondayTimes = new ComboBox<>();
        mondayBox.getChildren().addAll(mondayLabel, mondayTimes);

        Label tuesdayLabel = new Label("Tuesday");
        ComboBox<String> tuesdayTimes = new ComboBox<>();

        Label wednesdayLabel = new Label("Wednesday");
        ComboBox<String> wednesdayTimes = new ComboBox<>();

        Label thursdayLabel = new Label("Thursday");
        ComboBox<String> thursdayTimes = new ComboBox<>();

        Label fridayLabel = new Label("Friday");
        ComboBox<String> fridayTimes = new ComboBox<>();

        Label saturdayLabel = new Label("Saturday");
        ComboBox<String> saturdayTimes = new ComboBox<>();

        Label sundayLabel = new Label("Sunday");
        ComboBox<String> sundayTimes = new ComboBox<>();


    }
}
