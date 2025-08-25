package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.LocalDateAdapter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Type;
import java.net.Socket;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class WorkEmployeeAccountController {

    @FXML
    private TableView<ClientDTO> clientView;
    @FXML
    private TableColumn<ClientDTO, String> login;
    @FXML
    private TableColumn<ClientDTO, String> password;
    @FXML
    private TableColumn<ClientDTO, String> name;
    @FXML
    private TableColumn<ClientDTO, String> surname;
    @FXML
    private TableColumn<ClientDTO, String> DateColumn;
    @FXML
    private TableColumn<ClientDTO, String> phone;
    @FXML
    private TableColumn<ClientDTO, String> email;
    @FXML
    private TableColumn<ClientDTO, Boolean> vip;
    @FXML
    private TableColumn<ClientDTO, Boolean> license;

    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField phoneField;
    @FXML
    private TextField emailField;
    @FXML
    private TextField birthDateField; // Можно использовать DatePicker для выбора даты
    @FXML
    private TextField loginField;
    @FXML
    private TextField passwordField;
    @FXML
    private TextField vipField; // boolean
    @FXML
    private TextField driveLicenseField; // boolean

    private ObservableList<ClientDTO> clientList = FXCollections.observableArrayList();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    @FXML
    public void initialize() {
        // Настройка колонок таблицы
        login.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLogin()));
        password.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPassword()));
        name.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFirstName()));
        surname.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getLastName()));
        DateColumn.setCellValueFactory(cellData -> {
            LocalDate birthDate = cellData.getValue().getBirthDate();
            // Возвращаем строку, даже если birthDate равен null
            return new SimpleStringProperty(birthDate != null ? birthDate.format(formatter) : "");
        });
        phone.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPhone()));
        email.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        vip.setCellValueFactory(cellData -> new SimpleBooleanProperty(cellData.getValue().isVip()));
        license.setCellValueFactory(cellData -> new SimpleBooleanProperty(cellData.getValue().isDriveLicense()));

        clientView.setItems(clientList);
        loadClients(); // Загрузка клиентов из сервера
    }

    private void loadClients() {
        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {

            // Отправка запроса серверу
            output.writeObject("GET_CLIENT");
            output.flush();
            String jsonResponse = (String) input.readObject();
            Gson gson = new GsonBuilder()
                    .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                    .create();

            // Используем TypeToken для преобразования JSON в список объектов ClientDTO
            Type listType = new TypeToken<List<ClientDTO>>() {}.getType();
            List<ClientDTO> clients = gson.fromJson(jsonResponse, listType);

            clientList.clear();
            clientList.addAll(clients);

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleAdd(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        WindowManager.openWindowWithData("/fxml/AddClient.fxml", "Добавить клиента", user);

    }

    @FXML
    public void handleDeleteAcc(ActionEvent actionEvent) {
        ClientDTO selectedClient = clientView.getSelectionModel().getSelectedItem();
        if (selectedClient != null) {
            deleteClientFromDatabase(selectedClient);
            loadClients(); // Перезагрузить список клиентов
        } else {
            WindowManager.showError("Выберите клиента для удаления.");
        }
    }

    private void deleteClientFromDatabase(ClientDTO client) {
        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
            output.writeObject("DELETE_CLIENT");
            output.writeObject(client);
            output.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleUpdate(ActionEvent actionEvent) {
        ClientDTO selectedClient = clientView.getSelectionModel().getSelectedItem();
        if (selectedClient != null) {
            WindowManager.openWindowWithDataClient("/fxml/EditClient.fxml", "Редактировать клиента", selectedClient);
        } else {
            WindowManager.showError("Выберите клиента для редактирования.");
        }
    }


    private void updateClientInDatabase(ClientDTO client) {
        try (Socket socket = new Socket("localhost", 8081);
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {

            output.writeObject("UPDATE_CLIENT");
            output.writeObject(client);
            output.flush();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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
        }
    }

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
