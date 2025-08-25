package com.example.cursach.client;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

import com.example.cursach.client.controllers.*;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.Service;
import com.example.cursach.server.Entities.User;

import com.example.cursach.server.Entities.Warranty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class WindowManager {

    private Socket socket;
    private ObjectOutputStream output;
    private ObjectInputStream input;

    private static Stage primaryStage;
    // Устанавливаем ссылку на основной Stage (ваше основное окно)
    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }
    public static void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Информация");
        alert.setContentText(message);
        alert.showAndWait();
    }
    public static void openWindow(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(WindowManager.class.getResource(fxmlPath));
            Parent root = loader.load();
            primaryStage.setTitle(title); // Устанавливаем заголовок окна
            primaryStage.setScene(new Scene(root)); // Устанавливаем новую сцену
            primaryStage.show(); // Показываем окно
        } catch (IOException e) {
            showError("Ошибка при открытии окна");
            e.printStackTrace();
        }
    }

    public static void openWindowWithData(String fxmlPath, String title, User userData) {
        try {
            FXMLLoader loader = new FXMLLoader(WindowManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof ClientAccountController) {
                ((ClientAccountController) controller).setUserData(userData);
            } else if (controller instanceof EmployeeAccountController) {
                ((EmployeeAccountController) controller).setUserData(userData);
            }

            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showError("Ошибка открытия окна: " + e.getMessage());
        }
    }
    public static void openWindowWithDataService(String fxmlPath, String title, Object data) {
        try {
            FXMLLoader loader = new FXMLLoader(WindowManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            // Получаем контроллер и передаем данные
            if (data instanceof Service) {
                if (fxmlPath.equals("/fxml/DeleteService.fxml")) {
//                    DeleteController controller = loader.getController();
//                    controller.initialize((Service) data);
                } else if (fxmlPath.equals("/fxml/EditService.fxml")) {
                    EditServiceController controller = loader.getController();
                    controller.initialize((Service) data);
                }
            }
            //Stage stage = new Stage();
            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static void openWindowWithDataWarranty(String fxmlPath, String title, Object data) {
        try {
            FXMLLoader loader = new FXMLLoader(WindowManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            // Получаем контроллер и передаем данные
            if (data instanceof Warranty) {
                if (fxmlPath.equals("/fxml/DeleteWarranty.fxml")) {
//                    DeleteController controller = loader.getController();
//                    controller.initialize((Warranty) data);
                } else if (fxmlPath.equals("/fxml/EditWarranty.fxml")) {
                    EditWarrantyController controller = loader.getController();
                    controller.initialize((Warranty) data);
                }
            }
            //Stage stage = new Stage();
            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void openWindowWithDataClient(String fxmlPath, String title, ClientDTO client) {
        try {
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(WindowManager.class.getResource(fxmlPath));
            Parent root = loader.load();

            // Получаем контроллер и устанавливаем клиента
            EditClientController controller = loader.getController();
            if (controller != null && client != null) {
                controller.setClient(client);
            }

            //Stage stage = new Stage();
            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showError("Ошибка при открытии окна.");
        }
    }
}
