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

public class AddServiceController {

    @FXML
    private TextField serviceNameField;

    @FXML
    private TextField serviceDescriptionField;

    @FXML
    public void handleAddService(ActionEvent actionEvent) {
        String name = serviceNameField.getText();
        String description = serviceDescriptionField.getText();

        if (name.isEmpty() || description.isEmpty()) {
            WindowManager.showError("Все поля должны быть заполнены.");
            return;
        }

        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("ADD_SERVICE");
            Service newService = new Service();
            newService.setWork(name);
            newService.setNotes(description);
            output.writeObject(newService);
            output.flush();

            WindowManager.showInfo("Услуга успешно добавлена.");
        } catch (Exception e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка добавления услуги.");
        }
    }

    public void handleBack(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountService.fxml", "Аккаунт клиента, работа с услугами", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
        }
    }

}

