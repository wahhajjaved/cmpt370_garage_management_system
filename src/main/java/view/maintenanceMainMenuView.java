package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class maintenanceMainMenuView {
    public Button viewSchedule;
    public Button checkMachineStatus;
    public Button logout;
    public VBox mainMenuMaintenance;
    public String nameMaintenance;
    public void mainMenuMaintenance(){
        mainMenuMaintenance = new VBox();
        mainMenuMaintenance.setMinSize(400, 400);
        mainMenuMaintenance.setPadding(new Insets(10, 10, 10, 10));
        mainMenuMaintenance.setSpacing(20);
        mainMenuMaintenance.setAlignment(Pos.CENTER);

        viewSchedule = new Button("View Schedule");
        checkMachineStatus = new Button("Check Machine Status");
        logout = new Button("Logout");
        //Greetings with the name of the USER
        Label greeting = new Label("Greeting: " + nameMaintenance);
        greeting.setFont(Font.font(25));

        mainMenuMaintenance.getChildren().addAll(greeting, viewSchedule, checkMachineStatus, logout);
    }


}
