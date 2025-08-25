package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Client;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientVIPController {
    @FXML
    public CheckBox vipCheckBox;

    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    @FXML
    public void onEditButtonClick(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/ClientAccount1.fxml", "Аккаунт клиента", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
        }
    }

    @FXML
    private void handleConfirmVip(ActionEvent actionEvent) {
        if (!vipCheckBox.isSelected()) {
            WindowManager.showError("Вы должны подтвердить, что хотите стать VIP-клиентом.");
            return;
        }

        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {
            User user = UserSession.getUserData();
            //Client client = new Client();
            if (user != null) {
                output.writeObject("UPGRADE_TO_VIP");
                output.writeInt(user.getClient().getId()); // Отправляем ID клиента
                output.flush();

                String response = (String) input.readObject(); // Читаем ответ от сервера
                WindowManager.showInfo(response);

                // Обновляем поле VIP локально
                user.getClient().setVip(true);
            } else {
                WindowManager.showError("Ошибка: пользователь не найден.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка подключения к серверу: " + e.getMessage());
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
