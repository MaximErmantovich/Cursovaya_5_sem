package com.example.cursach.client.controllers;

import com.example.cursach.server.Entities.Service;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.example.cursach.client.WindowManager;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class UpdateServiceController {

    @FXML
    private TextField serviceNameField;

    @FXML
    private TextField serviceDescriptionField;

    private Service currentService;

    public void setServiceData(Service service) {
        this.currentService = service;
        serviceNameField.setText(service.getWork());
        serviceDescriptionField.setText(service.getNotes());
    }

    @FXML
    public void handleUpdateService(ActionEvent actionEvent) {
        String name = serviceNameField.getText();
        String description = serviceDescriptionField.getText();

        if (name.isEmpty() || description.isEmpty()) {
            WindowManager.showError("Все поля должны быть заполнены.");
            return;
        }

        currentService.setWork(name);
        currentService.setNotes(description);

        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("UPDATE_SERVICE");
            output.writeObject(currentService);
            output.flush();
            WindowManager.showInfo("Услуга успешно обновлена.");
        } catch (Exception e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка обновления услуги.");
        }
    }
}

