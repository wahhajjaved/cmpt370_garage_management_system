module com.example.gms {
    requires javafx.controls;
    requires javafx.fxml;
	requires mongo.java.driver;
	requires java.xml;


    opens com.example.gms to javafx.fxml;
    exports com.example.gms;
}