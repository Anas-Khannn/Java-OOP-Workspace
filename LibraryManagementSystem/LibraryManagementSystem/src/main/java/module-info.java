module com.example.librarymanagementsystem {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.example.librarymanagementsystem to javafx.fxml;
    opens com.example.librarymanagementsystem.controller to javafx.fxml;
    opens com.example.librarymanagementsystem.model to javafx.base;

    exports com.example.librarymanagementsystem;
    exports com.example.librarymanagementsystem.controller;
}