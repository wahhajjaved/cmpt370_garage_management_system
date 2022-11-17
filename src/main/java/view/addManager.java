package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class addManager {
    public TextField managerFNameTF;
    public TextField managerLNameTF;
    public TextField managerDOBTF;
    public Button addManager;
    public ToggleGroup genderGroup;
    public TextField managerSinTF;
    public GridPane createAddManager(){

        GridPane addManagerForm = new GridPane();
        addManagerForm.setMinSize(400, 400);
        addManagerForm.setPadding(new Insets(10, 10, 10, 10));
        addManagerForm.setVgap(5);
        addManagerForm.setHgap(20);
        addManagerForm.setAlignment(Pos.CENTER);

        // Manager First Name.
        Label managerFNameLabel = new Label("First Name");
        managerFNameTF = new TextField();

        Label managerLNameLabel = new Label("Last Name");
        managerLNameTF = new TextField();



        // Manager Date of Birth.
        Label managerDOBLabel = new Label("Date Of Birth");
        managerDOBTF = new TextField();

        // Manager Gender.
        Label managerGenderLabel = new Label("Gender");
        genderGroup = new ToggleGroup();
        RadioButton maleRB = new RadioButton("Male");
        maleRB.setToggleGroup(genderGroup);
        RadioButton femaleRB = new RadioButton("Female");
        femaleRB.setToggleGroup(genderGroup);

        // Manager SIN Number
        Label employeeSINLabel = new Label("SIN");
        managerSinTF = new TextField();

        // Add Button.
        addManager = new Button("Add Manager");

        //Adding to grid.
        addManagerForm.add(managerFNameLabel, 0, 0);
        addManagerForm.add(managerFNameTF, 1, 0);

        addManagerForm.add(managerLNameLabel, 0, 1);
        addManagerForm.add(managerLNameTF, 1, 1);

        addManagerForm.add(managerDOBLabel, 0, 2);
        addManagerForm.add(managerDOBTF, 1, 2);

        addManagerForm.add(managerGenderLabel, 0, 3);
        addManagerForm.add(maleRB, 1, 3);
        addManagerForm.add(femaleRB, 2, 3);

        addManagerForm.add(employeeSINLabel, 0, 4);
        addManagerForm.add(managerSinTF, 1, 4);

        addManagerForm.add(addManager, 0, 5);

        return addManagerForm;
    }
}
