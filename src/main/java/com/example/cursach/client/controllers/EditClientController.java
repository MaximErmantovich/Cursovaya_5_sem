package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.User;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EditClientController {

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
    private TextField loginField; // Поле для логина
    @FXML
    private TextField vipField; // Поле для VIP
    @FXML
    private TextField driveLicenseField; // Поле для водительских прав

    private ClientDTO client;

    public void setClient(ClientDTO client) {
        this.client = client;
        firstNameField.setText(client.getFirstName());
        lastNameField.setText(client.getLastName());
        phoneField.setText(client.getPhone());
        emailField.setText(client.getEmail());
        birthDateField.setText(client.getBirthDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        loginField.setText(client.getLogin());
        vipField.setText(String.valueOf(client.isVip()));
        driveLicenseField.setText(String.valueOf(client.isDriveLicense()));
    }

    @FXML
    public void handleUpdateClient() {
        client.setFirstName(firstNameField.getText());
        client.setLastName(lastNameField.getText());
        client.setPhone(phoneField.getText());
        client.setEmail(emailField.getText());
        client.setBirthDate(LocalDate.parse(birthDateField.getText(), DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        client.setLogin(loginField.getText()); // Обновляем логин
        client.setVip(Boolean.parseBoolean(vipField.getText())); // Обновляем статус VIP
        client.setDriveLicense(Boolean.parseBoolean(driveLicenseField.getText())); // Обновляем наличие прав

        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("UPDATE_CLIENT");
            output.writeObject(client);
            output.flush();

            WindowManager.showInfo("Клиент обновлен успешно.");
        } catch (IOException e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка при обновлении клиента.");
        }
    }

    public void handleBack() {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccountController.fxml", "Аккаунт клиента, работа c клиентами", user);
        } else {
            WindowManager.showError("Не удалось загрузить страницу.");
        }
    }
}


