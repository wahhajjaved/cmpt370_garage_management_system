package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class ownerMainMenuView {

    public Button addEmployeeOwner;
    public Button removeEmployeeOwner;
    public Button checkEmployeesOwner;
    public Button viewScheduleOwner;
    public Button createScheduleOwner;
    public Button addManagerOwner;
    public Button logOutOwner;

    public VBox mainMenuOwner;

    public String nameOwner;

    public void mainMenu() {
        mainMenuOwner = new VBox();
        mainMenuOwner.setMinSize(400, 400);
        mainMenuOwner.setPadding(new Insets(10, 10, 10, 10));
        mainMenuOwner.setSpacing(20);
        mainMenuOwner.setAlignment(Pos.CENTER);

        addEmployeeOwner = new Button("Add an Employee");
        removeEmployeeOwner = new Button("Remove an Employee");
        checkEmployeesOwner = new Button("Check the current staff");
        viewScheduleOwner = new Button("View Current Schedules");
        createScheduleOwner = new Button("Create Schedule");
        addManagerOwner = new Button("Add Manager");
        logOutOwner = new Button("Log Out");

        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + nameOwner);
        greeting.setFont(Font.font(25));


        mainMenuOwner.getChildren().addAll(greeting, addEmployeeOwner, removeEmployeeOwner, checkEmployeesOwner,
                addManagerOwner, viewScheduleOwner, createScheduleOwner, logOutOwner);

    }
}
