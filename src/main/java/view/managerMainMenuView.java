package view;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Font;

public class managerMainMenuView {

    public Button addEmployee;
    public Button removeEmployee;
    public Button checkEmployees;
    public Button viewSchedule;
    public Button createSchedule;
    public Button logOut;

    public Group mainMenu;

    public String name;

    public void mainMenu() {
        mainMenu = new Group();
        addEmployee = new Button("Add an Employee");
        removeEmployee = new Button("Remove an Employee");
        checkEmployees = new Button("Check the current staff");
        viewSchedule = new Button("View Current Schedules");
        createSchedule = new Button("Create Schedule");
        logOut = new Button("Log Out");

        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + name);
        greeting.setLayoutX(400);
        greeting.setLayoutY(-100);
        greeting.setFont(Font.font(25));

        //buttons orrienations
        addEmployee.setLayoutX(400);
        addEmployee.setLayoutY(100);

        removeEmployee.setLayoutX(400);
        removeEmployee.setLayoutY(150);

        checkEmployees.setLayoutX(400);
        checkEmployees.setLayoutY(200);

        viewSchedule.setLayoutX(400);
        viewSchedule.setLayoutY(250);

        createSchedule.setLayoutX(400);
        createSchedule.setLayoutY(300);

        logOut.setLayoutX(400);
        logOut.setLayoutY(350);


        mainMenu.getChildren().addAll(greeting, addEmployee, removeEmployee, checkEmployees, viewSchedule, createSchedule, logOut);


    }

    }
