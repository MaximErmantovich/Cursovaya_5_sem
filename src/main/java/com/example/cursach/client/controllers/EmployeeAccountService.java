package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Service;
import com.example.cursach.server.Entities.User;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Type;
import java.net.Socket;
import java.util.List;

public class EmployeeAccountService {

    @FXML
    private TableView<Service> serviceTable;
    @FXML
    private TableColumn<Service, Integer> idColumn;
    @FXML
    private TableColumn<Service, String> nameColumn;
    @FXML
    private TableColumn<Service, String> descriptionColumn;

    private final ObservableList<Service> services = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        setupTableColumns();
        loadServicesFromServer();
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("work"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("notes"));
    }

    private void loadServicesFromServer() {
        try (Socket socket = new Socket("localhost", 8081); // Укажите ваш порт
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {

            // Отправка запроса серверу
            output.writeObject("GET_SERVICES");
            output.flush();
            String jsonResponse = (String) input.readObject();
            Gson gson = new Gson();

            // Используем TypeToken для преобразования JSON в список объектов Service
            Type listType = new TypeToken<List<Service>>() {}.getType();
            List<Service> serviceList = gson.fromJson(jsonResponse, listType);

            services.clear();
            services.addAll(serviceList);
            serviceTable.setItems(services);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void CLHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccount.fxml", "Личная статистика", user);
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
            WindowManager.openWindowWithData("/fxml/EmployeeAccountWarranty.fxml", "Работа с гарантиями", user);
        } else {
            WindowManager.showError("Не удалось загрузить работу с гарантиями сотрудника.");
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

    public void onEditButtonClick(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountController.fxml", "Аккаунт сотрудника", user);
        } else {
            WindowManager.showError("Не удалось загрузить работу с услугами сотрудника.");
        }
    }

public void handleUpdateAcc(ActionEvent actionEvent) {
    Service selectedService = serviceTable.getSelectionModel().getSelectedItem(); // Метод для получения выбранной услуги
    if (selectedService != null) {
        WindowManager.openWindowWithDataService("/fxml/EditService.fxml", "Редактирование услуги", selectedService);
    } else {
        WindowManager.showError("Выберите услугу для редактирования.");
    }
}

    public void handleAdd(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/AddService.fxml", "Добавление услуги", user);
        } else {
            WindowManager.showError("Не удалось загрузить работу с услугами сотрудника.");
        }
    }
@FXML
public void handleDelete(ActionEvent actionEvent) {
//    Service selectedService = serviceTable.getSelectionModel().getSelectedItem();
//    if (selectedService != null) {
//        // Создание и отображение диалога подтверждения удаления
//        ServiceDeleteDialog dialog = new ServiceDeleteDialog(selectedService.getWork());
//        dialog.initOwner(serviceTable.getScene().getWindow());
//        dialog.initModality(Modality.WINDOW_MODAL);
//
//        // Получение результата
//        dialog.showAndWait().ifPresent(confirmed -> {
//            if (confirmed) {
//                try {
//                    Socket socket = new Socket("localhost", 8081);
//                    ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
//                    output.writeObject("DELETE_SERVICE");
//                    output.writeObject(selectedService); // Отправляем ID услуги
//                    System.out.println("Sending service ID for deletion: " + selectedService.getId()); // Для отладки
//                    output.flush();
//                    socket.close();
//
//                    // Обновите список услуг
//                    loadServicesFromServer();
//                } catch (IOException e) {
//                    e.printStackTrace();
//                }
//            }
//        });
//    } else {
//        WindowManager.showError("Выберите услугу для удаления.");
//    }
    Service selectedService = serviceTable.getSelectionModel().getSelectedItem(); // Метод для получения выбранной услуги
    if (selectedService != null) {
        WindowManager.openWindowWithDataService("/fxml/DeleteService.fxml", "Удаление услуги", selectedService);
    } else {
        WindowManager.showError("Выберите услугу для удаления.");
    }
}

}
