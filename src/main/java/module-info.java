module com.example.lmsdemo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.lmsdemo to javafx.fxml;
    exports com.example.lmsdemo;
}