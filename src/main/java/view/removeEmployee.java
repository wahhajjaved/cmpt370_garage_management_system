package view;

import dataStructures.EmployeeData;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class removeEmployee {

    public Button removeEmployee;
    public ListView<EmployeeData> ListOfEmployees = new ListView<>();

    public Button goBack;


    public VBox createRemoveEmployeeForm(){
        VBox removeEmployeeBox = new VBox();
        removeEmployeeBox.setMinSize(400,400);
        removeEmployeeBox.setSpacing(20);

        // Employee Name.
        HBox employeeNameBox = new HBox();
        Label employeeNameL = new Label("Employee Name");
        TextField employeeNameTF = new TextField();
        employeeNameBox.getChildren().addAll(employeeNameL, employeeNameTF);

        // List Of employees.

        // Button to remove.
        removeEmployee = new Button("Remove");

        goBack = new Button("go back");
        removeEmployeeBox.getChildren().addAll(employeeNameBox, ListOfEmployees, goBack, removeEmployee);
        return removeEmployeeBox;
    }
}
