package com.example.cursach.client.controllers;

import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Service;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.example.cursach.client.WindowManager;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class EditServiceController {

    @FXML
    private TextField serviceNameField;

    @FXML
    private TextField serviceDescriptionField;

    private Service serviceToEdit;

    // Метод для инициализации контроллера с данными услуги
    public void initialize(Service service) {
        this.serviceToEdit = service;
        serviceNameField.setText(service.getWork());
        serviceDescriptionField.setText(service.getNotes());
    }

    @FXML
    public void handleEditService(ActionEvent actionEvent) {
        String name = serviceNameField.getText();
        String description = serviceDescriptionField.getText();

        if (name.isEmpty() || description.isEmpty()) {
            WindowManager.showError("Все поля должны быть заполнены.");
            return;
        }

        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("UPDATE_SERVICE");
            serviceToEdit.setWork(name);
            serviceToEdit.setNotes(description);
            output.writeObject(serviceToEdit);
            output.flush();

            WindowManager.showInfo("Услуга успешно обновлена.");
        } catch (Exception e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка обновления услуги.");
        }
    }

    public void handleBack(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountService.fxml", "Аккаунт клиента, работа с услугами", user);
        } else {
            WindowManager.showError("Не удалось загрузить страницу комментариев пользователя.");
        }
    }
}

