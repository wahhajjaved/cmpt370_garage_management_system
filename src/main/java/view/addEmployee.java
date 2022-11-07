package view;


import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class addEmployee {
    public String employeeFirstName;
    public String employeeLastName;
    public String employeeDateOfBirth;
    public String employeeGender;
    public String employeeType;
    public String employeeSIN;

    public Button addEmployee;
    public GridPane createAddEmployeeForm(){

        GridPane addEmployeeForm = new GridPane();
        addEmployeeForm.setMinSize(400, 400);
        addEmployeeForm.setPadding(new Insets(10, 10, 10, 10));
        addEmployeeForm.setVgap(5);
        addEmployeeForm.setHgap(20);
        addEmployeeForm.setAlignment(Pos.CENTER);

        // Employee First Name.
        Label employeeFNameLabel = new Label("First Name");
        TextField employeeFNameTF = new TextField();

        Label employeeLNameLabel = new Label("Last Name");
        TextField employeeLNameTF = new TextField();



        // Employee Date of Birth.
        Label employeeDOBLabel = new Label("Date Of Birth");
        TextField employeeDOBTF = new TextField();

        // Employee Gender.
        Label employeeGenderLabel = new Label("Gender");
        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton maleRB = new RadioButton("Male");
        maleRB.setToggleGroup(genderGroup);
        RadioButton femaleRB = new RadioButton("Female");
        femaleRB.setToggleGroup(genderGroup);

        // Employee Type.
        Label employeeTypeLabel = new Label("Type");
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton mechanicRB = new RadioButton("Mechanic");
        mechanicRB.setToggleGroup(genderGroup);
        RadioButton cashierRB = new RadioButton("Cashier");
        cashierRB.setToggleGroup(genderGroup);

        // Employee SIN Number
        Label employeeSINLabel = new Label("SIN");
        TextField employeeSinTF = new TextField();

        // Add Button.
        addEmployee = new Button("Add Employee");

        //Adding to grid.
        addEmployeeForm.add(employeeFNameLabel, 0, 0);
        addEmployeeForm.add(employeeFNameTF, 1, 0);

        addEmployeeForm.add(employeeLNameLabel, 0, 1);
        addEmployeeForm.add(employeeLNameTF, 1, 1);

        addEmployeeForm.add(employeeDOBLabel, 0, 2);
        addEmployeeForm.add(employeeDOBTF, 1, 2);

        addEmployeeForm.add(employeeGenderLabel, 0, 3);
        addEmployeeForm.add(maleRB, 1, 3);
        addEmployeeForm.add(femaleRB, 2, 3);

        addEmployeeForm.add(employeeTypeLabel, 0, 4);
        addEmployeeForm.add(mechanicRB, 1, 4);
        addEmployeeForm.add(cashierRB, 2,4);

        addEmployeeForm.add(employeeSINLabel, 0, 5);
        addEmployeeForm.add(employeeSinTF, 1, 5);

        addEmployeeForm.add(addEmployee, 0, 6);

        addEmployee.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent actionEvent) {
                employeeFirstName = employeeFNameTF.getText();
                employeeLastName = employeeLNameTF.getText();
                employeeDateOfBirth = employeeDOBTF.getText();
                employeeGender = genderGroup.getSelectedToggle().toString();
                employeeType = typeGroup.getSelectedToggle().toString();
                employeeSIN = employeeSinTF.getText();
            }
        });

        return addEmployeeForm;
    }
}
