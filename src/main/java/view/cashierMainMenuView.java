package view;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class cashierMainMenuView {

    public Button viewSchedule;
    public Button logOut;

    public Group mainMenu;

    public String name;

    public Button totalSales;

    public Button timeOff;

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

        timeOff = new Button("Time Off");
        totalSales = new Button("Total Sales");

        timeOff.setLayoutX(500);
        timeOff.setLayoutY(500);

        totalSales.setLayoutY(500);
        totalSales.setLayoutX(600);

        mainMenu.getChildren().addAll(greeting, timeOff, totalSales, viewSchedule, logOut);


    }
}
