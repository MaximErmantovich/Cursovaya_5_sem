package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ClientAccountOtzyv {
    private static final String FILE_PATH = "reviews.txt"; // Путь к файлу с отзывами

    @FXML
    private TextField feedbackField; // Поле для ввода отзыва

    @FXML
    private TextArea feedbackDisplayArea; // Поле для отображения всех отзывов

    @FXML
    public void initialize() {
        // Загрузка отзывов при открытии окна
        loadFeedbacks();
    }

    @FXML
    private void handleSendFeedback(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user == null) {
            WindowManager.showError("Ошибка: Пользователь не авторизован.");
            return;
        }

        String feedback = feedbackField.getText();
        if (feedback.isEmpty()) {
            WindowManager.showError("Пожалуйста, введите текст отзыва.");
            return;
        }

        String login = user.getLogin();
        String review = "Логин: " + login + "\nОтзыв: " + feedback + "\n\n";

        // Сохранение отзыва в файл
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(review);
        } catch (IOException e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка сохранения отзыва.");
            return;
        }

        // Очистка поля ввода
        feedbackField.clear();

        // Обновление списка отзывов
        loadFeedbacks();
        WindowManager.showInfo("Ваш отзыв успешно отправлен!");
    }

    private void loadFeedbacks() {
        // Чтение отзывов из файла и отображение их в TextArea
        try {
            String feedbacks = Files.readString(Paths.get(FILE_PATH));
            feedbackDisplayArea.setText(feedbacks);
        } catch (IOException e) {
            // Если файл не существует, отображаем сообщение
            feedbackDisplayArea.setText("Пока нет отзывов. Будьте первым!");
        }
    }

    @FXML
    public void onEditButtonClick(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/ClientAccount1.fxml", "Аккаунт клиента", user);
        } else {
            WindowManager.showError("Не удалось загрузить страницу комментариев пользователя.");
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
            WindowManager.openWindowWithData("/fxml/ClientAccountOtzyv.fxml", "Оставить отзыв", user);
        } else {
            WindowManager.showError("Не удалось загрузить страницу комментариев пользователя.");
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

