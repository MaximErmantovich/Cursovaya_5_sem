package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.Service;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.Entities.Warranty;
import com.example.cursach.server.services.DateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Type;
import java.net.Socket;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public class EmployeeAccountWarranty {
    public void handleUpdate(ActionEvent actionEvent) {
        Warranty selectedWarranty = warrantyTable.getSelectionModel().getSelectedItem();
        if (selectedWarranty != null) {
            WindowManager.openWindowWithDataWarranty("/fxml/EditWarranty.fxml", "Редактирование гарантии", selectedWarranty);
        } else {
            WindowManager.showError("Выберите гарантию для редактирования.");
        }
    }

    public void handleDelete(ActionEvent actionEvent) {
        Warranty selectedWarranty = warrantyTable.getSelectionModel().getSelectedItem();
        if (selectedWarranty != null) {
            try (Socket socket = new Socket("localhost", 8081);
                 ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
                output.writeObject("DELETE_WARRANTY");
                output.writeObject(selectedWarranty);
                output.flush();

                WindowManager.showInfo("Гарантия успешно удалена.");
                // Обновите таблицу после удаления
                loadWarrantyFromServer();
            } catch (Exception e) {
                e.printStackTrace();
                WindowManager.showError("Ошибка удаления гарантии.");
            }
        } else {
            WindowManager.showError("Выберите гарантию для удаления.");
        }
    }

    public void handleCreate(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        WindowManager.openWindowWithData("/fxml/AddWarranty.fxml", "Добавление гарантии", user);
    }



    @FXML
    private TableView<Warranty> warrantyTable;
    @FXML
    private TableColumn<Warranty, Integer> Column1;
    @FXML
    private TableColumn<Warranty, Date> Column2;
    @FXML
    private TableColumn<Warranty, Date> Column3;
    @FXML
    private TableColumn<Warranty, String> Column4;
    private final ObservableList<Warranty> warranties = FXCollections.observableArrayList();


    @FXML
    private void initialize() {
        setupTableColumns();
        loadWarrantyFromServer();
    }

    private void setupTableColumns() {
        Column1.setCellValueFactory(new PropertyValueFactory<>("id"));
        Column2.setCellValueFactory(new PropertyValueFactory<>("warrantyStart"));
        Column3.setCellValueFactory(new PropertyValueFactory<>("warrantyEnd"));
        Column4.setCellValueFactory(new PropertyValueFactory<>("warrantyText"));
    }

    private void loadWarrantyFromServer() {
        try (Socket socket = new Socket("localhost", 8081); // Укажите ваш порт
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {

            // Отправка запроса серверу
            output.writeObject("GET_WARRANTY");
            output.flush();
            String jsonResponse = (String) input.readObject();
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new DateAdapter())
                    .create();

            // Используем TypeToken для преобразования JSON в список объектов Service
            Type listType = new TypeToken<List<Warranty>>() {}.getType();
            List<Warranty> serviceList = gson.fromJson(jsonResponse, listType);

            warranties.clear();
            warranties.addAll(serviceList);
            warrantyTable.setItems(warranties);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void CLHandler(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/WorkEmployeeAccountController.fxml", "Работа с пользователями", user);
        } else {
            WindowManager.showError("Не удалось загрузить.");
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
            WindowManager.showError("Не удалось загрузить.");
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
            WindowManager.openWindowWithData("/fxml/EmployeeAccount.fxml", "Аккаунт сотрудника", user);
        } else {
            WindowManager.showError("Не удалось загрузить акк сотрудника.");
        }

    }
}
//package com.example.cursach.client.controllers;
//
//import com.example.cursach.client.WindowManager;
//import com.example.cursach.client.utility.UserSession;
//import com.example.cursach.server.Entities.Service;
//import com.example.cursach.server.Entities.Warranty;
//import com.example.cursach.server.Entities.User;
//import javafx.collections.FXCollections;
//import javafx.collections.ObservableList;
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.scene.control.TableColumn;
//import javafx.scene.control.TableView;
//
//import java.io.ObjectOutputStream;
//import java.net.Socket;
//import java.util.Date;

//public class EmployeeAccountWarranty {
//
//
//    public void handleCreate(ActionEvent actionEvent) {
//        // Открытие формы для добавления новой гарантии
//        WindowManager.openWindowWithData("/fxml/AddWarranty.fxml", "Добавление гарантии", null);
//    }
//
//    public void handleDelete(ActionEvent actionEvent) {
////        Warranty selectedWarranty = warrantyTable.getSelectionModel().getSelectedItem();
////        if (selectedWarranty != null) {
////            try (Socket socket = new Socket("localhost", 8081);
////                 ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
////                output.writeObject("DELETE_WARRANTY");
////                output.writeObject(selectedWarranty);
////                output.flush();
////
////                WindowManager.showInfo("Гарантия успешно удалена.");
////                // Обновите таблицу после удаления
////                refreshTable();
////            } catch (Exception e) {
////                e.printStackTrace();
////                WindowManager.showError("Ошибка удаления гарантии.");
////            }
////        } else {
////            WindowManager.showError("Выберите гарантию для удаления.");
////        }
//    }
//
//    public void handleUpdate(ActionEvent actionEvent) {
//        Warranty selectedWarranty = warrantyTable.getSelectionModel().getSelectedItem();
//        if (selectedWarranty != null) {
//            WindowManager.openWindowWithDataWarranty("/fxml/EditWarranty.fxml", "Редактирование гарантии", selectedWarranty);
//        } else {
//            WindowManager.showError("Выберите гарантию для редактирования.");
//        }
//    }
//
//    private void refreshTable() {
//        // Логика для обновления данных в таблице
//    }
//}
//
