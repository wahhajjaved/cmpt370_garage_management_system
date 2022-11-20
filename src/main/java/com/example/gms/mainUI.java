package com.example.gms;

import dataStructures.EmployeeData;
import dataStructures.User;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import view.LoginView;
import view.managerMainMenuView;
import view.cashierMainMenuView;
import view.addEmployee;
import view.removeEmployee;
import view.viewSchedule;
import view.mechanicMainMenuView;
import view.createSchedule;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;


public class mainUI {
    //public Group root = new Group();
    public StackPane root = new StackPane();

    String userName = new String();
    String passwrod = new String();

    public EmployeeData dataEmployee;

    public ArrayList<EmployeeData> allEmployees = new ArrayList<>();

    ArrayList<String> userPass = new ArrayList<>();

    public void main (){
        root.setAlignment(Pos.CENTER);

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

        createSchedule createSchedule = new createSchedule();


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
                //TODO the date is the date of birth of the employee
                //but the code below initializes date to the current date
                //Date d = new Date();

                //changed to LocalDate object so the code compiles
                LocalDate d = LocalDate.now();

                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
                dataEmployee = new EmployeeData("1",addEmployee.employeeFNameTF.getText()
                        , "     ", addEmployee.employeeLNameTF.getText(),"Phone #"
                ,"Email", d,addEmployee.employeeSinTF.getText(),"employee");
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
                        removeEmployee.ListOfEmployees.getItems().remove(removeEmployee.ListOfEmployees
                                .getSelectionModel().getSelectedIndex());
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
                root.getChildren().clear();
                root.getChildren().add(createSchedule.cSchedule());
                createSchedule.createScheduleButton.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        root.getChildren().clear();
                        root.getChildren().add(managerMainMenu.mainMenu);
                    }
                });
            }
        });

        managerMainMenu.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                viewSchedule.employeeName.getItems().add("Saeed");
                viewSchedule.employeeName.getItems().add("Ivan");
                viewSchedule.employeeName.getItems().add("Zadck");
                viewSchedule.employeeName.getItems().add("Indder");
                viewSchedule.employeeName.getItems().add("Zara");

                int x = 0;
                while (x < viewSchedule.employeeName.getItems().size()) {
                    viewSchedule.employeeSchedule.getItems().add(viewSchedule.
                            employeeName.getItems().get(x) +
                            "--------> No Currect Schedule on File");
                    x++;
                }
                root.getChildren().clear();

                root.getChildren().add(viewSchedule.viewSchedule);
            }
        });
        managerMainMenu.logOut.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        viewSchedule.goBack.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });

        cashierMainMenuView.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(viewSchedule.viewSchedule);
            }
        });

        cashierMainMenuView.logOut.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        cashierMainMenuView.totalSales.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                Label sale = new Label(" No reported sales");
                sale.setFont(Font.font(25));
                root.getChildren().add(sale);
            }
        });

        cashierMainMenuView.timeOff.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                Label timeOff = new Label(" Time Off Accepted");
                timeOff.setFont(Font.font(25));
                root.getChildren().add(timeOff);
            }
        });

        mechanicMainMenuView.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(viewSchedule.viewSchedule);
            }
        });

        mechanicMainMenuView.machineStatus.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                Label status = new Label("Status for the machines");
                status.setFont(Font.font(25));
                root.getChildren().add(status);
            }
        });

    }
}
