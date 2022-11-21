package com.example.gms;

import dataStructures.EmployeeData;
import dataStructures.Shift;
import dataStructures.User;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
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

    private int counter = 6;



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

        ArrayList<EmployeeData> allEmployees = n.getAllEmployees();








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

        managerMainMenu.addEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(addEmployeeGridPane);
            }
        });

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


        removeEmployee.goBack.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                root.getChildren().clear();
                root.getChildren().add(managerMainMenu.mainMenu);
            }
        });

        removeEmployee.removeEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
//                root.getChildren().clear();
                allEmployees.remove(removeEmployee.ListOfEmployees.getSelectionModel().getSelectedItem());
                removeEmployee.ListOfEmployees.getItems().remove(removeEmployee.ListOfEmployees.getSelectionModel().getSelectedItem());
//                root.getChildren().add(removeEmployeeVbox);
            }
        });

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


        managerMainMenu.createSchedule.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {

                int x = 0;
                while(x < n.getAllEmployees().size()){
                    createScheduleview.employeeCName.getItems().add(n.getAllEmployees().get(x).getFirstName());
                    x++;
                }

                String selectedEmp = createScheduleview.employeeCName.getSelectionModel().getSelectedItem();

                Shift newShift = new Shift(createScheduleview.selectDate.getValue(),)
                root.getChildren().clear();
                root.getChildren().add(createSchedule);
            }
        });



    }
}
