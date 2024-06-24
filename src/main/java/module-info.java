module com.example.demo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires commons.dbutils;
    requires java.desktop;


    opens com.example to javafx.fxml;
    exports com.example;
    exports Beans;
}