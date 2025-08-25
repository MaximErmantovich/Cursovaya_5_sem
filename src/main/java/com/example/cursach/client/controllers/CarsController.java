package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.server.DTO.CarDTO;
import com.example.cursach.server.Entities.Car;
import com.example.cursach.server.Entities.Characteristics;
import com.example.cursach.server.services.LocalDateAdapter;
import com.example.cursach.server.services.YearAdapter;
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
import javafx.scene.input.MouseEvent;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Type;
import java.net.Socket;
import java.time.LocalDate;
import java.time.Year;
import java.util.List;

public class CarsController {
    @FXML
    private void handleBack() {
        closeWindow();
    }
    @FXML
    private void handleImageClick(MouseEvent event) {
        WindowManager.openWindow("/fxml/AboutUS.fxml", "О компании");
    }
    private void closeWindow() {WindowManager.openWindow("/fxml/main.fxml", "Клиентское приложение");}

    @FXML
    private TableView<CarDTO> carsTable;
    @FXML
    private TableColumn<CarDTO, String> vinColumn;
    @FXML
    private TableColumn<CarDTO, String> modelColumn;
    @FXML
    private TableColumn<CarDTO, String> makeColumn;
    @FXML
    private TableColumn<CarDTO, Integer> priceColumn;
    @FXML
    private TableColumn<CarDTO, String> frameColumn;
    @FXML
    private TableColumn<CarDTO, String> colorColumn;
    @FXML
    private TableColumn<CarDTO, Integer> yearColumn;

    private final ObservableList<CarDTO> cars = FXCollections.observableArrayList();
    @FXML
    private void initialize() {
        setupTableColumns();
        loadCarsFromServer();
    }

    private void setupTableColumns() {
        vinColumn.setCellValueFactory(new PropertyValueFactory<>("vin"));
        modelColumn.setCellValueFactory(new PropertyValueFactory<>("model"));
        makeColumn.setCellValueFactory(new PropertyValueFactory<>("make"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
        frameColumn.setCellValueFactory(new PropertyValueFactory<>("frame"));
        colorColumn.setCellValueFactory(new PropertyValueFactory<>("color"));
        yearColumn.setCellValueFactory(new PropertyValueFactory<>("yearOfIssue"));
    }

    private void loadCarsFromServer() {
        try (Socket socket = new Socket("localhost", 8081); // Укажите ваш порт
             ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream input = new ObjectInputStream(socket.getInputStream())) {

            // Отправка запроса серверу
            output.writeObject("GET_CARS");
            output.flush();
            String jsonResponse = (String) input.readObject();
            //
            Gson gson = new Gson();
            //
            // Используем TypeToken для преобразования JSON в список объектов Car
            Type listType = new TypeToken<List<CarDTO>>() {}.getType();
            List<CarDTO> carList = gson.fromJson(jsonResponse, listType);

            cars.clear();
            cars.addAll(carList);
            carsTable.setItems(cars);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleServiceClick(ActionEvent actionEvent) {
        WindowManager.openWindow("/fxml/Service.fxml", "Клиентское приложение");
    }

}
