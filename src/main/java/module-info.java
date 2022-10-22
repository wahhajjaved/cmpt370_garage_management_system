module com.example.gms {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.gms to javafx.fxml;
    exports com.example.gms;
}