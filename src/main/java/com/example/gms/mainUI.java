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
import model.Model;
import view.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.Objects;


public class mainUI {
    //public Group root = new Group();
    public StackPane root = new StackPane();

    String userName = new String();
    String passwrod = new String();

    public ArrayList<User> allUsers = new ArrayList<>();



    public EmployeeData dataEmployee;

    public ArrayList<EmployeeData> allEmployees = new ArrayList<>();

    ArrayList<String> userPass = new ArrayList<>();

    public void main (){

        EmployeeData mngr = new EmployeeData("1","tom","", "jerry","123456789",
                "tom.jerry@aol.com",LocalDate.of(2000, Month.JANUARY, 1),"123456789","manager");

        Model n = new Model();
        n.addEmployee(mngr);
        n.addUser(mngr,mngr.getFirstName(),"12345");

        EmployeeData owner = new EmployeeData("2","jack","", "james","123456789",
                "jack.james@aol.com",LocalDate.of(2005, Month.FEBRUARY, 20),"1879897889","owner");

        n.addEmployee(owner);
        n.addUser(mngr,owner.getFirstName(),"12345");


        EmployeeData cashier = new EmployeeData("3","anas","", "mub","1546565789",
                "anas.mub@aol.com",LocalDate.of(2007, Month.DECEMBER, 3),"8989877889","cashier");

        n.addEmployee(cashier);
        n.addUser(mngr,cashier.getFirstName(),"12345");


        EmployeeData mechanic = new EmployeeData("4","sunny","", "jan","8778899129",
                "sunny.jan@aol.com",LocalDate.of(2009, Month.JULY, 7),"645465889","cashier");

        n.addEmployee(mechanic);
        n.addUser(mngr,mechanic.getFirstName(),"12345");


        EmployeeData maintaince = new EmployeeData("5","joy","", "hunter","8777799129",
                "joy.h@aol.com",LocalDate.of(2002, Month.JULY, 4),"645466889","maintenance");

        n.addEmployee(maintaince);
        n.addUser(mngr,maintaince.getFirstName(),"12345");










        root.setAlignment(Pos.CENTER);

        userPass.add("manager");
        userPass.add("cashier");
        userPass.add("mechanic");
        userPass.add("owner");
        userPass.add("maintenance");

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

        ownerMainMenuView ownerMenuView = new ownerMainMenuView();
        ownerMenuView.mainMenu();

        maintenanceMainMenuView maintenanceMainMenu = new maintenanceMainMenuView();
        maintenanceMainMenu.mainMenuMaintenance();


        root.getChildren().add(loginPage.loginGroup);



        loginPage.submit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                userName = loginPage.userName.getText().toLowerCase();
                passwrod = loginPage.userPass.getText();



                if (Objects.equals(userName, userPass.get(0)) && Objects.equals(passwrod, "12345")){
                    root.getChildren().clear();
                    root.getChildren().add(managerMainMenu.mainMenu);
                }

                if (Objects.equals(userName,userPass.get(1)) && Objects.equals(passwrod, "12345")){
                    root.getChildren().clear();
                    root.getChildren().add(cashierMainMenuView.mainMenu);
                }

                if (Objects.equals(userName,userPass.get(2)) && Objects.equals(passwrod, "12345")){
                    root.getChildren().clear();
                    root.getChildren().add(mechanicMainMenuView.mainMenu);
                }

                if (Objects.equals(userName,userPass.get(3)) && Objects.equals(passwrod, "12345")){
                    root.getChildren().clear();
                    root.getChildren().add(ownerMenuView.mainMenuOwner);
                }

                if (Objects.equals(userName,userPass.get(4)) && Objects.equals(passwrod, "12345")){
                    root.getChildren().clear();
                    root.getChildren().add(maintenanceMainMenu.mainMenuMaintenance);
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
