package org.example.kejarn4.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {

    @FXML private Label pageTitle;
    @FXML private Label pageText;
    @FXML private Parent materialPane;
    @FXML private Parent kotobaPane;
    @FXML private Parent bunpouPane;
    @FXML private Parent flashcardPane;
    @FXML private Button dashboardButton;
    @FXML private Button materiButton;
    @FXML private Button kotobaButton;
    @FXML private Button bunpouButton;
    @FXML private Button flashcardButton;

    private Button activeButton;

    @FXML
    private void initialize() {
        activeButton = dashboardButton;
        showPage(activeButton);
    }

    @FXML
    private void handleMenuClick(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();

        activeButton.getStyleClass().remove("menu-button-active");
        clickedButton.getStyleClass().add("menu-button-active");
        activeButton = clickedButton;

        pageTitle.setText(clickedButton.getText());
        showPage(clickedButton);
    }

    private void showPage(Button button) {
        setShown(materialPane, button == materiButton);
        setShown(kotobaPane, button == kotobaButton);
        setShown(bunpouPane, button == bunpouButton);
        setShown(flashcardPane, button == flashcardButton);
        setShown(pageText, button != materiButton && button != kotobaButton
                && button != bunpouButton && button != flashcardButton);
    }

    private void setShown(Parent page, boolean shown) {
        page.setVisible(shown);
        page.setManaged(shown);
    }
}