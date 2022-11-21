package com.example.gms;

import dataStructures.*;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import model.Model;
import model.shiftView;
import view.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class mainUI {
    //public Group root = new Group();
    public StackPane root = new StackPane();

    public ListView<status> machineStatus = new ListView<>();
    public ListView<Sale> allSales = new ListView();
    public EmployeeData seletedEmployee;

    String userName = new String();
    String passwrod = new String();

    public ArrayList<User> allUsers = new ArrayList<>();

    private int counter = 6;

    public ArrayList<shiftView> shifts = new ArrayList<>();



    public EmployeeData dataEmployee;

    public ArrayList<EmployeeData> allEmployees = new ArrayList<>();

    ArrayList<String> userPass = new ArrayList<>();

    public void main (){
        Model n = new Model();

        //adding employees
        EmployeeData mngr = new EmployeeData("1","tom","", "jerry","123456789",
                "tom.jerry@aol.com",LocalDate.of(2000, Month.JANUARY, 1),"123456789","manager");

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
                "sunny.jan@aol.com",LocalDate.of(2009, Month.JULY, 7),"645465889","mechanic");

        n.addEmployee(mechanic);
        n.addUser(mngr,mechanic.getFirstName(),"12345");


        EmployeeData maintaince = new EmployeeData("5","joy","", "hunter","8777799129",
                "joy.h@aol.com",LocalDate.of(2002, Month.JULY, 4),"645466889","maintenance");

        n.addEmployee(maintaince);
        n.addUser(mngr,maintaince.getFirstName(),"12345");

        List<EmployeeData> allEmployees = n.getAllEmployees();







        root.setAlignment(Pos.CENTER);

        userPass.add("manager");
        userPass.add("cashier");
        userPass.add("mechanic");
        userPass.add("owner");
        userPass.add("maintenance");


        //intiliazation of views and creating objects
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



        viewScheduleManagerOwner viewScheduleManagerOwner = new viewScheduleManagerOwner();
        viewScheduleManagerOwner.view();

        mechanicMainMenuView mechanicMainMenuView = new mechanicMainMenuView();
        mechanicMainMenuView.mainMenu();

        createSchedule createScheduleview = new createSchedule();
        VBox createSchedule =  createScheduleview.cSchedule();

        ownerMainMenuView ownerMenuView = new ownerMainMenuView();
        ownerMenuView.mainMenu();

        maintenanceMainMenuView maintenanceMainMenu = new maintenanceMainMenuView();
        maintenanceMainMenu.mainMenuMaintenance();


        root.getChildren().add(loginPage.loginGroup);


        /**
         * manager features
         */

        //login page
        loginPage.submit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                userName = loginPage.userName.getText().toLowerCase();
                passwrod = loginPage.userPass.getText();


                int x = 0;
                int found = -1;

                while (x < allEmployees.size()){
                    if (Objects.equals(userName, allEmployees.get(x).getFirstName())){
                        found = x;
                    }
                    x++;
                }
                if (found != -1){

                    if (Objects.equals("manager",allEmployees.get(found).getEmployeeType()) && Objects.equals(passwrod, "12345")){
                        root.getChildren().clear();
                        root.getChildren().add(managerMainMenu.mainMenu);
                    }

                    if (Objects.equals("cashier",allEmployees.get(found).getEmployeeType())  && Objects.equals(passwrod, "12345")){
                        root.getChildren().clear();
                        root.getChildren().add(cashierMainMenuView.mainMenu);
                    }

                    if (Objects.equals("mechanic",allEmployees.get(found).getEmployeeType())  && Objects.equals(passwrod, "12345")){
                        root.getChildren().clear();
                        root.getChildren().add(mechanicMainMenuView.mainMenu);
                    }

                    if (Objects.equals("owner",allEmployees.get(found).getEmployeeType())  && Objects.equals(passwrod, "12345")){
                        root.getChildren().clear();
                        root.getChildren().add(ownerMenuView.mainMenuOwner);
                    }

                    if (Objects.equals("maintenance",allEmployees.get(found).getEmployeeType())  && Objects.equals(passwrod, "12345")){
                        root.getChildren().clear();
                        root.getChildren().add(maintenanceMainMenu.mainMenuMaintenance);
                    }
                }
            }
        });

        //adding employee feature
        managerMainMenu.addEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
            }
        });

        //ading employee feature
        addEmployee.addEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                counter++;
                EmployeeData newEmployee = new EmployeeData(Integer.toString(counter), addEmployee.employeeFNameTF.getText(), "n/a", addEmployee.employeeLNameTF.getText(),
                        addEmployee.employeePhone.getText(), addEmployee.employeeEmail.getText(), addEmployee.employeeDOBTF.getValue(), addEmployee.employeeSinTF.getText(),
                        addEmployee.typeGroup.getSelectedToggle().toString());

                n.addEmployee(newEmployee);
                n.addUser(newEmployee,newEmployee.getFirstName(),"12345");
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });

        //setonAction for removeEmployee button
        managerMainMenu.removeEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < n.getAllEmployees().size()){
                    removeEmployee.ListOfEmployees.getItems().addAll(n.getAllEmployees().get(x));
                    x++;
                }
                root.getChildren().add(removeEmployeeVbox);
            }
        });

    //set on acttion for goBack button
        removeEmployee.goBack.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });

        //removing employee on removeEmployee button
        removeEmployee.removeEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
//                root.getChildren().clear();
                allEmployees.remove(removeEmployee.ListOfEmployees.getSelectionModel().getSelectedItem());
                removeEmployee.ListOfEmployees.getItems().remove(removeEmployee.ListOfEmployees.getSelectionModel().getSelectedItem());
//                root.getChildren().add(removeEmployeeVbox);
            }
        });

        //checking employee on checkEmployee setOnAction
        managerMainMenu.checkEmployees.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < n.getAllEmployees().size()){
                    removeEmployee.ListOfEmployees.getItems().addAll(n.getAllEmployees().get(x));
                    x++;
                }
                root.getChildren().add(removeEmployeeVbox);
            }
        });


        //creating schedule setOnAction
        managerMainMenu.createSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while(x < n.getAllEmployees().size()){
                    createScheduleview.employeeCName.getItems().add(n.getAllEmployees().get(x).getFirstName());
                    x++;
                }
                root.getChildren().add(createSchedule);
            }
        });

        //creating scheudles
        createScheduleview.createScheduleButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                String selectedEmp = createScheduleview.employeeCName.getSelectionModel().getSelectedItem();
                DatePicker date = createScheduleview.selectDate;
                String startTime = createScheduleview.startTime.getSelectionModel().getSelectedItem();

                int x = 0;
                int found = -1;
                while (x < n.getAllEmployees().size()){
                    if (Objects.equals(n.getAllEmployees().get(x).getFirstName(), selectedEmp))
                    {
                        found = x;
                    }
                        x++;
                }
                if (found != -1){
                    seletedEmployee = n.getAllEmployees().get(found);
                }


                String endTime = createScheduleview.endTime.getSelectionModel().getSelectedItem();

                shiftView shift = new shiftView();
                shift.date = date.getValue().toString();
                shift.name = seletedEmployee.getFirstName();
                shift.endTime = endTime;
                shift.startTime = startTime;
                shifts.add(shift);

                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);




//                EmployeeData currentEmployee = HelloApplication.model.getEmployee(selectedEmp);
//                String endTime = createScheduleview.endTime.getSelectionModel().getSelectedItem();
//                List<String> punches = new ArrayList<>();
//                punches.add("No past punches");
//                Shiftv2 shift = new Shiftv2(currentEmployee.getId(),startTime, endTime,punches);
//                HelloApplication.model.addShift(shift);
            }
        });


        //setonAction for logOut button
        managerMainMenu.logOut.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        //setOnaction for viewSchedule
        managerMainMenu.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < shifts.size()){
                    viewScheduleManagerOwner.employeeSchedule.getItems().add(shifts.get(x));
                    x++;
                }

                root.getChildren().add(viewScheduleManagerOwner.viewSchedule);
            }
        });

        //setOnaction for goBack
        viewScheduleManagerOwner.goBack.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });


        /**
         * owner features
         */

        ownerMenuView.addEmployeeOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
            }
        });

        ownerMenuView.removeEmployeeOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < n.getAllEmployees().size()){
                    removeEmployee.ListOfEmployees.getItems().addAll(n.getAllEmployees().get(x));
                    x++;
                }
                root.getChildren().add(removeEmployeeVbox);
            }
        });

        ownerMenuView.checkEmployeesOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < n.getAllEmployees().size()){
                    removeEmployee.ListOfEmployees.getItems().addAll(n.getAllEmployees().get(x));
                    x++;
                }
                root.getChildren().add(removeEmployeeVbox);
            }
        });


        ownerMenuView.createScheduleOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while(x < n.getAllEmployees().size()){
                    createScheduleview.employeeCName.getItems().add(n.getAllEmployees().get(x).getFirstName());
                    x++;
                }
                root.getChildren().add(createSchedule);
            }
        });

        ownerMenuView.viewScheduleOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                int x = 0;
                while (x < shifts.size()){
                    viewScheduleManagerOwner.employeeSchedule.getItems().add(shifts.get(x));
                    x++;
                }

                root.getChildren().add(viewScheduleManagerOwner.viewSchedule);
            }
        });

        ownerMenuView.logOutOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        ownerMenuView.addManagerOwner.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
            }
        });

        /**
         * cashier features
         */

        cashierMainMenuView.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(viewScheduleManagerOwner.viewSchedule);

            }
        });

        cashierMainMenuView.totalSales.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                VBox n = new VBox();
                n.setMinSize(400, 400);
                n.setPadding(new Insets(10, 10, 10, 10));
                n.setSpacing(20);
                n.setAlignment(Pos.CENTER);
                Button goBack = new Button("Go Back");

                goBack.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        root.getChildren().clear();
                        root.getChildren().add(cashierMainMenuView.mainMenu);
                    }
                });
                n.getChildren().addAll(allSales, goBack);
                root.getChildren().clear();
                root.getChildren().add(n);

            }
        });

        cashierMainMenuView.timeOff.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                VBox n = new VBox();
                n.setMinSize(400, 400);
                n.setPadding(new Insets(10, 10, 10, 10));
                n.setSpacing(20);
                n.setAlignment(Pos.CENTER);
                Button goBack = new Button("Go Back");

                Label x = new Label("Time off Accepted");
                x.setFont(Font.font(25));

                goBack.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        root.getChildren().clear();
                        root.getChildren().add(cashierMainMenuView.mainMenu);
                    }
                });

                n.getChildren().addAll(x, goBack);
                root.getChildren().clear();
                root.getChildren().add(n);

            }
        });

        cashierMainMenuView.logOut.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        maintenanceMainMenu.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(viewScheduleManagerOwner.viewSchedule);
            }
        });

        maintenanceMainMenu.logout.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(loginPage.loginGroup);
            }
        });

        maintenanceMainMenu.checkMachineStatus.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                VBox n = new VBox();
                n.setMinSize(400, 400);
                n.setPadding(new Insets(10, 10, 10, 10));
                n.setSpacing(20);
                n.setAlignment(Pos.CENTER);
                Button goBack = new Button("Go Back");

                n.getChildren().addAll(machineStatus, goBack);

                goBack.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        root.getChildren().clear();
                        root.getChildren().add(maintenanceMainMenu.mainMenuMaintenance);
                    }
                });


                root.getChildren().clear();
                root.getChildren().add(n);

            }
        });

        mechanicMainMenuView.viewSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(viewScheduleManagerOwner.viewSchedule);
            }
        });

        mechanicMainMenuView.machineStatus.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                VBox n = new VBox();
                n.setMinSize(400, 400);
                n.setPadding(new Insets(10, 10, 10, 10));
                n.setSpacing(20);
                n.setAlignment(Pos.CENTER);
                Button goBack = new Button("Go Back");

                n.getChildren().addAll(machineStatus, goBack);

                goBack.setOnAction(new EventHandler<ActionEvent>() {
                    @Override
                    public void handle(ActionEvent actionEvent) {
                        root.getChildren().clear();
                        root.getChildren().add(maintenanceMainMenu.mainMenuMaintenance);
                    }
                });


                root.getChildren().clear();
                root.getChildren().add(n);

            }
        });

    }
}
