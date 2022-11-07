package view;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class createSchedule {
    // Variables to store data.
    public String employeeName;
    public String monTiming;
    public String tueTiming;
    public String wedTiming;
    public String thurTiming;
    public String friTiming;
    public String satTiming;
    public String sunTiming;

    // Components used in the creation of view.
    public ComboBox<String> employeeCName;
    public ComboBox<String> mondayTimes;
    public ComboBox<String> tuesdayTimes;
    public ComboBox<String> wednesdayTimes;
    public ComboBox<String> thursdayTimes;
    public ComboBox<String> fridayTimes;
    public ComboBox<String> saturdayTimes;
    public ComboBox<String> sundayTimes;
    public Button createScheduleButton;
    public VBox cSchedule(){
        VBox createSchedule = new VBox();
        createSchedule.setSpacing(20);
        createSchedule.setAlignment(Pos.CENTER);

        Label selectEmployeeLabel = new Label("Select Employee");
        employeeCName = new ComboBox<>();
        employeeCName.getItems().addAll("Employee 1", "Employee 2", "Employee 3");

        HBox mondayBox = new HBox();
        mondayBox.setSpacing(15);
        mondayBox.setAlignment(Pos.CENTER);
        Label mondayLabel = new Label("Monday");
        mondayTimes = new ComboBox<>();
        mondayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        mondayBox.getChildren().addAll(mondayLabel, mondayTimes);

        HBox tuesdayBox = new HBox();
        tuesdayBox.setSpacing(15);
        tuesdayBox.setAlignment(Pos.CENTER);
        Label tuesdayLabel = new Label("Tuesday");
        tuesdayTimes = new ComboBox<>();
        tuesdayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        tuesdayBox.getChildren().addAll(tuesdayLabel, tuesdayTimes);

        HBox wednesdayBox = new HBox();
        wednesdayBox.setSpacing(15);
        wednesdayBox.setAlignment(Pos.CENTER);
        Label wednesdayLabel = new Label("Wednesday");
        wednesdayTimes = new ComboBox<>();
        wednesdayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        wednesdayBox.getChildren().addAll(wednesdayLabel, wednesdayTimes);

        HBox thursdayBox = new HBox();
        thursdayBox.setSpacing(15);
        thursdayBox.setAlignment(Pos.CENTER);
        Label thursdayLabel = new Label("Thursday");
        thursdayTimes = new ComboBox<>();
        thursdayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        thursdayBox.getChildren().addAll(thursdayLabel, thursdayTimes);

        HBox fridayBox = new HBox();
        fridayBox.setSpacing(15);
        fridayBox.setAlignment(Pos.CENTER);
        Label fridayLabel = new Label("Friday");
        fridayTimes = new ComboBox<>();
        fridayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        fridayBox.getChildren().addAll(fridayLabel, fridayTimes);

        HBox saturdayBox = new HBox();
        saturdayBox.setSpacing(15);
        saturdayBox.setAlignment(Pos.CENTER);
        Label saturdayLabel = new Label("Saturday");
        saturdayTimes = new ComboBox<>();
        saturdayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        saturdayBox.getChildren().addAll(saturdayLabel, saturdayTimes);

        HBox sundayBox = new HBox();
        sundayBox.setSpacing(15);
        sundayBox.setAlignment(Pos.CENTER);
        Label sundayLabel = new Label("Sunday");
        sundayTimes = new ComboBox<>();
        sundayTimes.getItems().addAll("6am-3pm", "3pm-12pm");
        sundayBox.getChildren().addAll(sundayLabel, sundayTimes);

        createScheduleButton = new Button("Create");


        createSchedule.getChildren().addAll(employeeCName, mondayBox, tuesdayBox, wednesdayBox,thursdayBox,fridayBox,
                saturdayBox, sundayBox, createScheduleButton);

        return createSchedule;
    }
}
