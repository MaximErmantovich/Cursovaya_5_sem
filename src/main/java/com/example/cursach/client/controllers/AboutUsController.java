package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class AboutUsController {
    @FXML
    private void handleBack() {
        closeWindow();
    }
    @FXML
    private void handleImageClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/AboutUS.fxml", "О компании");
    }
    private void closeWindow() {WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");}

}
