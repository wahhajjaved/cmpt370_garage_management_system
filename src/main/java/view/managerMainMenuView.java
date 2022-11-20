package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class managerMainMenuView {

    public Button addEmployee;
    public Button removeEmployee;
    public Button checkEmployees;
    public Button viewSchedule;
    public Button createSchedule;
    public Button logOut;

    public VBox mainMenu;

    public String name;

    public void mainMenu() {
        mainMenu = new VBox();
        mainMenu.setMinSize(400, 400);
        mainMenu.setPadding(new Insets(10, 10, 10, 10));
        mainMenu.setSpacing(20);
        mainMenu.setAlignment(Pos.CENTER);

        addEmployee = new Button("Add an Employee");
        removeEmployee = new Button("Remove an Employee");
        checkEmployees = new Button("Check the current staff");
        viewSchedule = new Button("View Current Schedules");
        createSchedule = new Button("Create Schedule");
        logOut = new Button("Log Out");

        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + name);
        greeting.setFont(Font.font(25));


        mainMenu.getChildren().addAll(greeting, addEmployee, removeEmployee, checkEmployees, viewSchedule,
                createSchedule, logOut);

    }

    }
