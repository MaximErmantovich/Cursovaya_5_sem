package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.server.Entities.Service;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.lang.reflect.Type;
public class ServiceController {
    @FXML
    private void handleServiceClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");
    }
    @FXML
    public void openRegistration1() {
        WindowManager.openWindow("/fxml/registration.fxml", "Регистрация");
    }
    @FXML
    private void handleBack() {
        closeWindow();
    }
    private void closeWindow() {WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");}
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
    public void handleButtonClick(ActionEvent actionEvent) {
        WindowManager.openWindow("/fxml/cars.fxml", "Клиентское приложение");
    }
}
