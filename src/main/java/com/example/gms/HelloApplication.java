package com.example.gms;


import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import model.Database;
import model.Model;

import java.io.IOException;

public class HelloApplication extends Application {

//    public static Model model = new Model();
    @Override
    public void start(Stage stage) throws IOException {

        mainUI root = new mainUI();
        root.main();
        Scene scene = new Scene(root.root, 600, 600);
        scene.getStylesheets().add("GMSStyles.css");
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void stop(){

        Database.exit();

    }

    public static void main(String[] args) {launch();}
}