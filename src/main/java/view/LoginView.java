package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class LoginView {
    public Button submit;
    public VBox loginGroup;
    public TextField userName;
    public TextField userPass;

    public void loginView (){
        loginGroup = new VBox();
        loginGroup.setAlignment(Pos.CENTER);
        loginGroup.setMaxSize(400,300);
        loginGroup.setPadding(new Insets(10, 10, 10, 10));
        loginGroup.setSpacing(7);
        submit = new Button("Submit");
        submit.setPrefWidth(400);
        loginGroup.getStyleClass().add("Login");
        submit.getStyleClass().add("Button");


        //User name and password textFields
        userName = new TextField();
        userName.setPromptText("Enter your User Name");
        userPass = new TextField();
        userPass.setPromptText("Enter Your Password");

        loginGroup.getChildren().addAll(userName,userPass, submit);
    }
}
