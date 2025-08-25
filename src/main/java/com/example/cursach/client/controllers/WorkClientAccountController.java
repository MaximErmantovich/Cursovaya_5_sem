package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Orders;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.Entities.Service; // Импортируем сущность Service
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.time.LocalDate;
import java.util.List;

public class WorkClientAccountController {
    @FXML private TextField vin;
    @FXML private DatePicker birthDatePicker;
    @FXML private TextField words; // Комментарии
    @FXML private ComboBox<Service> serviceComboBox;

    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    @FXML
    public void initialize() {
        loadServices(); // Загружаем услуги при инициализации
    }

    private void loadServices() {
        try {
            socket = new Socket("localhost", 8081);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());

            output.writeObject("GET_SERVICES_LIST"); // Запрос на получение услуг
            output.flush();

            Object response = input.readObject(); // Читаем ответ от сервера

            if (response instanceof List<?>) {
                List<Service> services = (List<Service>) response; // Приводим к List<Service>
                serviceComboBox.getItems().clear(); // Очищаем ComboBox перед добавлением новых данных
                for (Service service : services) {
                    serviceComboBox.getItems().add(service); // Добавляем объект услуги в ComboBox
                }
            } else {
                WindowManager.showError("Неверный ответ от сервера: " + response);
            }
        } catch (Exception e) {
            WindowManager.showError("Ошибка загрузки услуг.");
            e.printStackTrace();
        } finally {
            closeResources();
        }
    }




    @FXML
    public void handleSubmitRequest(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        String vinValue = vin.getText();
        LocalDate date = birthDatePicker.getValue();
        String comments = words.getText();
        Service selectedService = serviceComboBox.getValue(); // Получаем выбранный объект Service

        // Проверка на заполненность полей
        if (vinValue.isEmpty() || date == null || selectedService == null) {
            WindowManager.showError("Пожалуйста, заполните все обязательные поля.");
            return;
        }

        // Проверка, что дата не раньше текущей
        if (date.isBefore(LocalDate.now())) {
            WindowManager.showError("Дата не может быть раньше текущей.");
            return;
        }
        // Создание объекта заявки
        Orders order = new Orders();
        order.setUser(user);
        order.setOrderDate(java.sql.Timestamp.valueOf(date.atStartOfDay()));
        order.setWords(comments);
        order.setVin(vinValue); // Устанавливаем VIN
        order.setService(selectedService); // Устанавливаем объект услуги

        // Отправка данных на сервер
        try {
            socket = new Socket("localhost", 8081);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());

            output.writeObject("SUBMIT_TO_REQUEST"); // Команда для сервера
            output.writeObject(order); // Отправляем объект заявки
            output.flush();

            String response = (String) input.readObject(); // Читаем ответ от сервера
            if ("SUCCESS".equals(response)) {
                WindowManager.showInfo("Заявка на ТО успешно отправлена!");
            } else {
                WindowManager.showError("Ошибка при отправке заявки: " + response);
            }
        } catch (Exception e) {
            WindowManager.showError("Ошибка подключения к серверу.");
            e.printStackTrace();
        } finally {
            closeResources();
        }
    }




    private int getServiceId(String serviceName) {
        try {
            socket = new Socket("localhost", 8081);
            output = new ObjectOutputStream(socket.getOutputStream());
            input = new ObjectInputStream(socket.getInputStream());

            output.writeObject("GET_SERVICE_ID");
            output.writeObject(serviceName); // Отправляем название услуги
            output.flush();

            Integer serviceId = (Integer) input.readObject(); // Читаем ID услуги

            if (serviceId != null) {
                return serviceId; // Возвращаем ID услуги
            } else {
                WindowManager.showError("Не удалось получить ID услуги.");
                return -1; // Возвращаем -1 в случае ошибки
            }
        } catch (Exception e) {
            WindowManager.showError("Ошибка подключения к серверу.");
            e.printStackTrace();
            return -1; // Возвращаем -1 в случае ошибки
        } finally {
            closeResources(); // Закрываем ресурсы
        }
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
    public void onEditButtonClick(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/ClientAccount1.fxml", "Аккаунт клиента", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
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
