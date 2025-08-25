package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.LocalDateAdapter;
import com.example.cursach.server.services.Response;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.time.LocalDate;

public class ClientAccountController {

    @FXML private TextField nameField;
    @FXML private TextField surnameField;
    @FXML private TextField phoneField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField emailField;
    @FXML private DatePicker birthDatePicker;

    @FXML private Button updatebutton;
    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;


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
    private void showAlert(AlertType alertType, String title, String message) {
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
    private void handleImageClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/AboutUS.fxml", "О компании");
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


    @FXML
    private void handleDeleteAcc(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user == null) {
            WindowManager.showError("Ошибка: Пользователь не авторизован.");
            return;
        }

        // Подтверждение действия
        Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmationAlert.setTitle("Подтверждение удаления");
        confirmationAlert.setHeaderText("Вы уверены, что хотите удалить аккаунт?");
        confirmationAlert.setContentText("Это действие необратимо.");

        if (confirmationAlert.showAndWait().get() == ButtonType.OK) {
            try {
                // Отправка данных на сервер
                socket = new Socket("localhost", 8081);
                output = new ObjectOutputStream(socket.getOutputStream());
                input = new ObjectInputStream(socket.getInputStream());

                // Отправляем команду на сервер
                output.writeObject("DELETE_ACCOUNT");
                output.writeObject(user); // Передаём ID пользователя
                output.flush();

                // Читаем ответ от сервера
                String response = (String) input.readObject();
                if ("SUCCESS".equals(response)) {
                    WindowManager.showInfo("Ваш аккаунт был успешно удалён.");
                    UserSession.clearSession();
                    WindowManager.openWindowWithData("/fxml/login.fxml", "Авторизация", null);
                } else {
                    WindowManager.showError("Ошибка удаления аккаунта: " + response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                WindowManager.showError("Ошибка подключения к серверу.");
            }
        }
    }



    @FXML
    private void handleBecomeVIP(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        WindowManager.openWindowWithData("/fxml/ClientAccountVIP.fxml", "Оформление VIP", user);
    }
    @FXML
    private void handleApplyForTO(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        WindowManager.openWindowWithData("/fxml/WorkClientAccount.fxml", "Заявка на ТО", user);
    }

    @FXML
    private void handleWriteFeedback(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/ClientAccountOtzyv.fxml", "Оставить отзыв", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
        }
    }

    @FXML
    private void handleStat(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/ClientAccountStat.fxml", "Личная статистика", user);
        } else {
            WindowManager.showError("Не удалось загрузить статистику пользователя.");
        }
    }

    @FXML
    private void handleLogout(ActionEvent actionEvent) {
        UserSession.clearSession(); // Очистка сессии
        WindowManager.showInfo("Вы успешно вышли из системы.");
        WindowManager.openWindowWithData("/fxml/main.fxml", "Авторизация", null);

    }


}
