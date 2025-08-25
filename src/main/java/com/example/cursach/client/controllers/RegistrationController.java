package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.server.Entities.Person;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.LocalDateAdapter;
import com.example.cursach.server.services.Response;
import com.google.gson.Gson;

import com.google.gson.GsonBuilder;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.time.LocalDate;

public class RegistrationController {
    @FXML private TextField nameField;
    @FXML private TextField surnameField;
    @FXML private TextField phoneField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField emailField;
    @FXML private DatePicker birthDatePicker;
    //@FXML private ComboBox<String> roleComboBox;
    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    @FXML
    private void register() {
        try {
            if (validateFields()) {
                Person person = createPerson();
                User user = createUser();
                sendRegistrationData(person, user);
            }
        } catch (Exception e) {
            WindowManager.showError("Ошибка при регистрации: " + e.getMessage());
        }
    }

    private boolean validateFields() {
        if (nameField.getText().isEmpty() || surnameField.getText().isEmpty() || 
            phoneField.getText().isEmpty() || usernameField.getText().isEmpty() || 
            passwordField.getText().isEmpty()) {
            WindowManager.showError("Все поля должны быть заполнены");
            return false;
        }
        return true;
    }

    private Person createPerson() {
        Person person = new Person();
        person.setFirstName((nameField.getText()));
        person.setLastName(surnameField.getText());
        person.setPhone(phoneField.getText());
        person.setEmail(emailField.getText());
        person.setBirthDate(birthDatePicker.getValue());
        return person;
    }

    private User createUser() {
        User user = new User();
        user.setLogin(usernameField.getText());
        user.setPassword(passwordField.getText());
        //String selectedRole = roleComboBox.getValue();
        //user.setRole("client");
        //user.setBlocked(false);
        return user;
    }

    private void sendRegistrationData(Person person, User user) throws Exception {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
    try {
        socket = new Socket("localhost", 8081);
        output = new ObjectOutputStream(socket.getOutputStream());
        input = new ObjectInputStream(socket.getInputStream());

        // Отправка команды регистрации
        output.writeObject("REGISTER");

        // Сериализация объектов в JSON
        String personJson = gson.toJson(person);
        String userJson = gson.toJson(user);

        // Отправка JSON-строк
        output.writeObject(personJson);
        output.writeObject(userJson);
        output.flush();

        // Чтение результата
        String resultJson = (String) input.readObject();
        Response result = gson.fromJson(resultJson, Response.class);

        if (result.isSuccess()) {
            WindowManager.showInfo("Регистрация успешна");
            //WindowManager.openWindow("/fxml/ClientAccountController.fxml", "Аккаунт Клиента");
        } else {
            WindowManager.showError("Ошибка при регистрации: " + result.getMessage());
            System.out.println(result.getMessage());
        }
    } catch (RuntimeException e) {
        WindowManager.showError("Ошибка подключения к серверу");
        throw e;
    } finally {
        closeResources();
    }
}
    private void sendRegistrationEmployeeData(Person person, User user) throws Exception {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
        try {
            socket = new Socket("localhost", 8081);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());

            // Отправка команды регистрации
            output.writeObject("REGISTERempl");

            // Сериализация объектов в JSON
            String personJson = gson.toJson(person);
            String userJson = gson.toJson(user);

            // Отправка JSON-строк
            output.writeObject(personJson);
            output.writeObject(userJson);
            output.flush();

            // Чтение результата
            String resultJson = (String) input.readObject();
            Response result = gson.fromJson(resultJson, Response.class);

            if (result.isSuccess()) {
                WindowManager.showInfo("Регистрация успешна");
                closeWindow();
            } else {
                WindowManager.showError("Ошибка при регистрации: " + result.getMessage());
                System.out.println(result.getMessage());
            }
        } catch (RuntimeException e) {
            WindowManager.showError("Ошибка подключения к серверу");
            throw e;
        } finally {
            closeResources();
        }
    }
    private void closeWindow() {
        Stage stage = (Stage) nameField.getScene().getWindow();
        stage.close();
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
    @FXML
    private void handleBack() {
        WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");
    }
    @FXML
    private void handleImageClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/AboutUS.fxml", "О компании");
    }


}

