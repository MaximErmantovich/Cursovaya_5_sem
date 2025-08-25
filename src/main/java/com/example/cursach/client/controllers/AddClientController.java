package com.example.cursach.client.controllers;

import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.client.WindowManager;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AddClientController {

    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField birthDateField;
    @FXML
    private TextField loginField; // Новое поле
    @FXML
    private TextField passwordField; // Новое поле
    @FXML
    private TextField vipField; // Новое поле
    @FXML
    private TextField driveLicenseField; // Новое поле

    @FXML
    public void handleAddClient() {
//        ClientDTO client = new ClientDTO();
//        client.setFirstName(firstNameField.getText());
//        client.setLastName(lastNameField.getText());
//        client.setPhone(phoneField.getText());
//        client.setEmail(emailField.getText());
//        client.setBirthDate(LocalDate.parse(birthDateField.getText(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
//        client.setLogin(loginField.getText()); // Получаем логин
//        client.setPassword(passwordField.getText()); // Получаем пароль
//        client.setVip(Boolean.parseBoolean(vipField.getText())); // Получаем статус VIP
//        client.setDriveLicense(Boolean.parseBoolean(driveLicenseField.getText())); // Получаем наличие прав
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("ADD_CLIENT");
            //System.out.println(client);
            ClientDTO client = new ClientDTO();
            client.setFirstName(firstNameField.getText());
            client.setLastName(lastNameField.getText());
            client.setPhone(phoneField.getText());
            client.setEmail(emailField.getText());
            client.setBirthDate(LocalDate.parse(birthDateField.getText(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
            client.setLogin(loginField.getText()); // Получаем логин
            client.setPassword(passwordField.getText()); // Получаем пароль
            client.setVip(Boolean.parseBoolean(vipField.getText())); // Получаем статус VIP
            client.setDriveLicense(Boolean.parseBoolean(driveLicenseField.getText()));
            output.writeObject(client);
            output.flush();

            WindowManager.showInfo("Клиент добавлен успешно.");
        } catch (IOException e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка при добавлении клиента.");
        }
    }

    public void handleBack(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccountController.fxml", "Аккаунт клиента, работа с услугами", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
        }
    }
}


