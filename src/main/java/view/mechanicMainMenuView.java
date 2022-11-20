package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class mechanicMainMenuView {


    public Button viewSchedule;
    public Button logOut;

    public VBox mainMenu;

    public String name;

    public Button machineStatus;

    public void mainMenu() {
        mainMenu = new VBox();
        mainMenu.setMinSize(400, 400);
        mainMenu.setPadding(new Insets(10, 10, 10, 10));
        mainMenu.setSpacing(20);
        mainMenu.setAlignment(Pos.CENTER);

        viewSchedule = new Button("View Current Schedules");
        logOut = new Button("Log Out");

        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + name);
        greeting.setFont(Font.font(25));

        machineStatus = new Button("View Machines Status");


        mainMenu.getChildren().addAll(greeting, machineStatus, viewSchedule, logOut);


    }
}
