package org.example.kejarn4.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label pageTitle;

    @FXML
    private Label pageText;

    @FXML
    private Parent materialPane;

    @FXML
    private Button dashboardButton;

    @FXML
    private Button materiButton;

    private Button activeButton;

    @FXML
    private void initialize() {
        activeButton = dashboardButton;
        showMaterial(false);
    }

    @FXML
    private void handleMenuClick(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();

        activeButton.getStyleClass().remove("menu-button-active");
        clickedButton.getStyleClass().add("menu-button-active");
        activeButton = clickedButton;

        pageTitle.setText(clickedButton.getText());
        showMaterial(clickedButton == materiButton);
    }

    private void showMaterial(boolean show) {
        materialPane.setVisible(show);
        materialPane.setManaged(show);
        pageText.setVisible(!show);
        pageText.setManaged(!show);
    }
}