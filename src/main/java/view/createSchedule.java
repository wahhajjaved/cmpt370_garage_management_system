package view;

import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.time.LocalDateTime;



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

    public DatePicker selectDate;

    public ComboBox<String> startTime;

    public ComboBox<String> endTime;


    public Button createScheduleButton;
    public VBox cSchedule(){
        selectDate = new DatePicker();
        startTime = new ComboBox<>();
        timeClass temp = new timeClass();
        endTime = new ComboBox<>();
        int x = 0;
        while (x < 11){
            startTime.getItems().add(temp.toString());
            temp.hour++;
            x++;
        }

        timeClass temp2 = new timeClass();
        x = 0;
        while (x < 11){
            endTime.getItems().add(temp2.toString());
            temp2.hour++;
            x++;
        }
        VBox createSchedule = new VBox();
        createSchedule.setSpacing(20);
        createSchedule.setAlignment(Pos.CENTER);

        Label selectEmployeeLabel = new Label("Select Employee");
        employeeCName = new ComboBox<>();


        createScheduleButton = new Button("Create");


        createSchedule.getChildren().addAll(employeeCName, selectDate,startTime, endTime, createScheduleButton);

        return createSchedule;
    }
}
