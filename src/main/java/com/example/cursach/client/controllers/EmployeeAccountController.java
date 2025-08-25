package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class EmployeeAccountController {

    @FXML private TextField nameField;
    @FXML private TextField surnameField;
    @FXML private TextField phoneField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField emailField;
    @FXML private DatePicker birthDatePicker;


    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void closeResources() {
        try {
            if (input != null) input.close();
            if (output != null) output.close();
            if (socket != null) socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        User user = UserSession.getUserData();
        if (user != null && user.getRole().getRole() == Role.RoleType.EMPLOYEE) {
            // Выполните действия, доступные только сотруднику
        } else {
            WindowManager.showError("Доступ запрещён!");
            WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");
        }
    }

    @FXML
    public void onEditButtonClick(){
        nameField.setEditable(true);
        surnameField.setEditable(true);
        phoneField.setEditable(true);
        usernameField.setEditable(true);
        passwordField.setEditable(true);
        emailField.setEditable(true);
        birthDatePicker.setEditable(true);
    }
    public void setUserData(User user) {
        if (user != null) {
            nameField.setText(user.getPerson().getFirstName());
            surnameField.setText(user.getPerson().getLastName());
            phoneField.setText(user.getPerson().getPhone());
            usernameField.setText(user.getLogin());
            passwordField.setText(user.getPassword()); // Обычно пароль не отображается в открытом виде
            emailField.setText(user.getPerson().getEmail());
            birthDatePicker.setValue(user.getPerson().getBirthDate());
        }
    }



    @FXML
    public void handleUpdateAcc(ActionEvent actionEvent) {
        try {
            User user = UserSession.getUserData(); // Получение текущих данных

            // Обновление данных из полей
            user.getPerson().setFirstName(nameField.getText());
            user.getPerson().setLastName(surnameField.getText());
            user.getPerson().setPhone(phoneField.getText());
            user.getPerson().setEmail(emailField.getText());
            user.getPerson().setBirthDate(birthDatePicker.getValue());
            user.setLogin(usernameField.getText());
            user.setPassword(passwordField.getText());

            // Отправка данных на сервер
            socket = new Socket("localhost", 8081);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());

            output.writeObject("UPDATE_PROFILE");
            output.writeObject(user);
            output.flush();

            String response = (String) input.readObject();
            if ("SUCCESS".equals(response)) {
                showAlert(Alert.AlertType.INFORMATION, "Успех", "Данные обновлены.");
            } else {
                showAlert(Alert.AlertType.ERROR, "Ошибка", "Не удалось обновить данные.");
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Ошибка", "Ошибка подключения к серверу.");
            e.printStackTrace();
        } finally {
            closeResources();
        }
    }
    public void CLHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccountController.fxml", "Личная статистика", user);
        } else {
            WindowManager.showError("Не удалось загрузить статистику пользователя.");
        }
    }

    public void OrdersHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccountController.fxml", "Личная статистика", user);
        } else {
            WindowManager.showError("Не удалось загрузить статистику пользователя.");
        }
    }

    public void WarrantyHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountWarranty.fxml", "Личная статистика", user);
        } else {
            WindowManager.showError("Не удалось загрузить статистику пользователя.");
        }
    }

    public void ServiceHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountService.fxml", "Работа с услугами", user);
        } else {
            WindowManager.showError("Не удалось загрузить работу с услугами сотрудника.");
        }
    }

    public void StatHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccStat.fxml", "Личная статистика сотрудника", user);
        } else {
            WindowManager.showError("Не удалось загрузить статистику сотрудника.");
        }}
    @FXML
    private void handleLogout(ActionEvent actionEvent) {
        UserSession.clearSession(); // Очистка сессии
        WindowManager.showInfo("Вы успешно вышли из системы.");
        WindowManager.openWindowWithData("/fxml/main.fxml", "Авторизация", null);

    }
}
