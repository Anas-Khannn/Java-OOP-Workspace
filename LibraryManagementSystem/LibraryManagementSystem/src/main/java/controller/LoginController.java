package com.example.librarymanagementsystem.controller;

import com.example.librarymanagementsystem.database.DBConnection;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    void login(ActionEvent event) {

        String username = txtUsername.getText();
        String password = txtPassword.getText();

        try {

            Connection con = DBConnection.getConnection();

            String sql =
                    "SELECT * FROM users WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                FXMLLoader loader =
                        new FXMLLoader(getClass().getResource(
                                "/com/example/librarymanagementsystem/library.fxml"));

                Stage stage = new Stage();

                stage.setScene(new Scene(loader.load()));

                stage.show();

                ((Stage) txtUsername.getScene().getWindow()).close();

            }

            else {

                Alert alert =
                        new Alert(Alert.AlertType.ERROR);

                alert.setContentText("Invalid Login");

                alert.show();

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

}