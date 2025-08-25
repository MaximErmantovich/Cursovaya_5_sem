package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class EmployeeAccountOrderController {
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

    public void handleUpdateAcc(ActionEvent actionEvent) {
    }

    public void onEditButtonClick(ActionEvent actionEvent) {
    }
}
