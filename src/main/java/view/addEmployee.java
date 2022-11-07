package view;


import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class addEmployee {
    public TextField employeeFNameTF;
    public TextField employeeLNameTF;
    public TextField employeeDOBTF;
    public Button addEmployee;
    public ToggleGroup genderGroup;
    public ToggleGroup typeGroup;
    public TextField employeeSinTF;
    public GridPane createAddEmployeeForm(){

        GridPane addEmployeeForm = new GridPane();
        addEmployeeForm.setMinSize(400, 400);
        addEmployeeForm.setPadding(new Insets(10, 10, 10, 10));
        addEmployeeForm.setVgap(5);
        addEmployeeForm.setHgap(20);
        addEmployeeForm.setAlignment(Pos.CENTER);

        // Employee First Name.
        Label employeeFNameLabel = new Label("First Name");
        employeeFNameTF = new TextField();

        Label employeeLNameLabel = new Label("Last Name");
        employeeLNameTF = new TextField();



        // Employee Date of Birth.
        Label employeeDOBLabel = new Label("Date Of Birth");
        employeeDOBTF = new TextField();

        // Employee Gender.
        Label employeeGenderLabel = new Label("Gender");
        genderGroup = new ToggleGroup();
        RadioButton maleRB = new RadioButton("Male");
        maleRB.setToggleGroup(genderGroup);
        RadioButton femaleRB = new RadioButton("Female");
        femaleRB.setToggleGroup(genderGroup);

        // Employee Type.
        Label employeeTypeLabel = new Label("Type");
        typeGroup = new ToggleGroup();
        RadioButton mechanicRB = new RadioButton("Mechanic");
        mechanicRB.setToggleGroup(typeGroup);
        RadioButton cashierRB = new RadioButton("Cashier");
        cashierRB.setToggleGroup(typeGroup);

        // Employee SIN Number
        Label employeeSINLabel = new Label("SIN");
        employeeSinTF = new TextField();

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

        return addEmployeeForm;
    }
}
