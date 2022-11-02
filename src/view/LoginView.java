package view;

import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;

public class LoginView {
    public Button submit;
    public Group loginGroup;
    public TextField userName;
    public TextField userPass;

    public void loginView (){
        loginGroup = new Group();
        submit = new Button("Submit");

        //Headings setup
        Label heading = new Label("Good Day, Please Enter your Credentials");
        heading.setLayoutX(250);
        heading.setLayoutY(0);
        heading.setFont(Font.font(25));


        //User name and password textFields
        userName = new TextField();
        userName.setPromptText("Enter your User Name");
        userPass = new TextField();
        userPass.setPromptText("Enter Your Password");
        userName.setLayoutX(250);
        userName.setLayoutY(250);
        userPass.setLayoutX(250);
        userPass.setLayoutY(300);

        submit.setLayoutX(400);
        submit.setLayoutY(400);








        loginGroup.getChildren().addAll(userPass,userName, heading, submit);
    }
}
