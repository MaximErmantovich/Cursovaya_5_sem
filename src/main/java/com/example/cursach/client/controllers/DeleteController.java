package com.example.cursach.client.controllers;

import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Service;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import com.example.cursach.client.WindowManager;

import java.io.ObjectOutputStream;
import java.net.Socket;

public class DeleteController {

    @FXML
    private Label serviceNameLabel;

    private Service serviceToDelete;

    // Метод для инициализации контроллера с данными услуги
    public void initialize(Service service) {
        this.serviceToDelete = service;
        serviceNameLabel.setText(service.getWork());
    }

    @FXML
    public void handleDeleteService(ActionEvent actionEvent) {
        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("DELETE_SERVICE");
            output.writeObject(serviceToDelete);
            output.flush();
            WindowManager.showInfo("Услуга успешно удалена.");
            User user = UserSession.getUserData();
            WindowManager.openWindowWithData("/fxml/EmployeeAccountService.fxml", "Аккаунт клиента, работа с услугами", user);

        } catch (Exception e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка удаления услуги.");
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

