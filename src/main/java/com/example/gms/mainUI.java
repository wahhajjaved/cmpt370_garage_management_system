package com.example.gms;

import dataStructures.EmployeeData;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import view.LoginView;
import view.managerMainMenuView;
import view.cashierMainMenuView;
import view.addEmployee;
import view.removeEmployee;
import view.viewSchedule;
import view.mechanicMainMenuView;

import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;


public class mainUI {
    public Group root = new Group();

    String userName = new String();
    String passwrod = new String();

    public EmployeeData dataEmployee;

    public ArrayList<EmployeeData> allEmployees = new ArrayList<>();

    ArrayList<String> userPass = new ArrayList<>();

    public void main (){
        userPass.add("manager");
        userPass.add("cashier");
        userPass.add("mechanic");
        userPass.add("1234");

        LoginView loginPage = new LoginView();
        loginPage.loginView();

        managerMainMenuView managerMainMenu = new managerMainMenuView();
        managerMainMenu.mainMenu();

        cashierMainMenuView cashierMainMenuView = new cashierMainMenuView();
        cashierMainMenuView.mainMenu();

        addEmployee addEmployee = new addEmployee();
        GridPane addEmployeeGridPane = addEmployee.createAddEmployeeForm();

        removeEmployee removeEmployee = new removeEmployee();
        VBox removeEmployeeVbox = removeEmployee.createRemoveEmployeeForm();



        viewSchedule viewSchedule = new viewSchedule();
        viewSchedule.view();

        mechanicMainMenuView mechanicMainMenuView = new mechanicMainMenuView();
        mechanicMainMenuView.mainMenu();

        root.getChildren().add(loginPage.loginGroup);



        loginPage.submit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                userName = loginPage.userName.getText();
                passwrod = loginPage.userPass.getText();
                if (Objects.equals(userName, userPass.get(0))){
                    root.getChildren().clear();
                    root.getChildren().add(managerMainMenu.mainMenu);
                }

                if (Objects.equals(userName,userPass.get(1))){
                    root.getChildren().clear();
                    root.getChildren().add(cashierMainMenuView.mainMenu);
                }

                if (Objects.equals(userName,userPass.get(2))){
                    root.getChildren().clear();
                    root.getChildren().add(mechanicMainMenuView.mainMenu);
                }



            }
        });

        //add employee in main manger view
        managerMainMenu.addEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                Date d = new Date();
                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
                dataEmployee = new EmployeeData("1",addEmployee.employeeFirstName, addEmployee.employeeFirstName, addEmployee.employeeLastName,"Phone #"
                ,"Email", d,addEmployee.employeeSIN,"employee");
                addEmployee.addEmployee.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        allEmployees.add(dataEmployee);
                        root.getChildren().clear();
                        root.getChildren().add(managerMainMenu.mainMenu);
                    }
                });
            }
        });

        managerMainMenu.removeEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < allEmployees.size()){
                    removeEmployee.ListOfEmployees.getItems().add(allEmployees.get(x));
                    x++;
                }
                root.getChildren().add(removeEmployeeVbox);
                removeEmployee.removeEmployee.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        removeEmployee.ListOfEmployees.getItems().remove(removeEmployee.ListOfEmployees.getSelectionModel().getSelectedIndex());
                        root.getChildren().clear();
                        root.getChildren().add(removeEmployeeVbox);
                    }
                });

            }
        });

        removeEmployee.goBack.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });

        managerMainMenu.createSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

            }
        });







    }
}
