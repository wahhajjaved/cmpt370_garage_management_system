package view;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class mechanicMainMenuView {


    public Button viewSchedule;
    public Button logOut;

    public Group mainMenu;

    public String name;

    public Button machineStatus;

    public void mainMenu() {
        mainMenu = new Group();

        viewSchedule = new Button("View Current Schedules");
        logOut = new Button("Log Out");

        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + name);
        greeting.setLayoutX(400);
        greeting.setLayoutY(-100);
        greeting.setFont(Font.font(25));

        viewSchedule.setLayoutX(400);
        viewSchedule.setLayoutY(250);


        logOut.setLayoutX(400);
        logOut.setLayoutY(350);

        machineStatus = new Button("View Machines Status");
        machineStatus.setLayoutY(500);
        machineStatus.setLayoutX(500);


        mainMenu.getChildren().addAll(greeting, machineStatus, viewSchedule, logOut);


    }
}
