package com.lostandfound.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML private Button lostItemsButton;
    @FXML private Button foundItemsButton;
    @FXML private Button usersButton;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        lostItemsButton.setOnAction(event -> openModule("/fxml/LostItems.fxml", "Lost Items Management"));
        foundItemsButton.setOnAction(event -> openModule("/fxml/FoundItems.fxml", "Found Items Management"));
        usersButton.setOnAction(event -> openModule("/fxml/Users.fxml", "Users Management"));
    }

    private void openModule(String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root, 800, 600));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


