package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.ClientSocket;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.Request;
import com.example.cursach.server.services.Response;
import com.google.gson.Gson;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class LoginController {
    @FXML
    private void handleImageClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/AboutUS.fxml", "О компании");
    }
    @FXML
    public void openRegistration(ActionEvent event) {
        WindowManager.openWindow("/fxml/registration.fxml", "Регистрация");
    }
    @FXML
    public void openOficy(MouseEvent event) {
        WindowManager.openWindow("/fxml/Map.fxml", "Наши офисы");
    }
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;
    @FXML
    private void authorization(){
        try {
            if (validateFields()) {
                User user = createUser();
                sendAuthorizationData(user);
            }
        } catch (Exception e) {
            WindowManager.showError("Ошибка при авторизации: " + e.getMessage());
        }
    }
    private boolean validateFields() {
        if (usernameField.getText().isEmpty() || passwordField.getText().isEmpty() ) {
            WindowManager.showError("Все поля должны быть заполнены");
            return false;
        }
        return true;
    }
    private User createUser() {
        User user = new User();
        user.setLogin(usernameField.getText());
        user.setPassword(passwordField.getText());
        return user;
    }
    public void openLoginClient(User user) {
        WindowManager.openWindowWithData("/fxml/ClientAccount1.fxml", "Аккаунт Клиента", user);
    }

    public void openLoginEmployee(User user) {
        WindowManager.openWindowWithData("/fxml/EmployeeAccount.fxml", "Аккаунт Сотрудника", user);
    }

    //private void sendAuthorizationData(User user) {
//    try {
//        socket = new Socket("localhost", 8081);
//        output = new ObjectOutputStream(socket.getOutputStream());
//        input = new ObjectInputStream(socket.getInputStream());
//
//        output.writeObject("LOGIN");
//        output.writeObject(user);
//        output.flush();
//
//        String sessionId = (String) input.readObject();
//        User userData = (User) input.readObject();
//
//        if (sessionId != null && userData != null) {
//            WindowManager.showInfo("Авторизация успешна!");
//            UserSession.setSessionId(sessionId);
//            UserSession.setUserData(userData);
//
//            if (userData.getRole().getRole() == Role.RoleType.CLIENT) {
//                openLoginClient();
//            } else if (userData.getRole().getRole() == Role.RoleType.EMPLOYEE) {
//                openLoginEmployee();
//            }
//        } else {
//            WindowManager.showError("Неверный логин или пароль.");
//        }
//    } catch (Exception e) {
//        WindowManager.showError("Ошибка подключения к серверу: " + e.getMessage());
//    } finally {
//        closeResources();
//    }
//}
private void sendAuthorizationData(User user) {
    try {
        socket = new Socket("localhost", 8081);
        output = new ObjectOutputStream(socket.getOutputStream());
        input = new ObjectInputStream(socket.getInputStream());

        output.writeObject("LOGIN");
        output.writeObject(user);
        output.flush();

        String sessionId = (String) input.readObject();
        User userData = (User) input.readObject();

        if (sessionId != null && userData != null) {
            WindowManager.showInfo("Авторизация успешна!");
            UserSession.setSessionId(sessionId);
            UserSession.setUserData(userData);

            if (userData.getRole().getRole() == Role.RoleType.CLIENT) {
                openLoginClient(userData);
            } else if (userData.getRole().getRole() == Role.RoleType.EMPLOYEE) {
                openLoginEmployee(userData);
            }
        } else {
            WindowManager.showError("Неверный логин или пароль.");
        }
    } catch (Exception e) {
        WindowManager.showError("Ошибка подключения к серверу: " + e.getMessage());
    } finally {
        closeResources();
    }
}

    private void closeResources() {
        try {
            if (output != null) output.close();
            if (input != null) input.close();
            if (socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void handleButtonClick(ActionEvent actionEvent) {
        WindowManager.openWindow("/fxml/Service.fxml", "Достпуные услуги");
    }
}


