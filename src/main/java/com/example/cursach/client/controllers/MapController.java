package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.input.MouseEvent;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MapController {
    @FXML
    private WebView webView;

    @FXML
    public void initialize() {
        WebEngine webEngine = webView.getEngine();
        System.out.println("Loading map.html...");
        webEngine.load(getClass().getResource("/map.html").toExternalForm());
        System.out.println("Map.html loaded.");
    }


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

