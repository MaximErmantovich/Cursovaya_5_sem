package com.example.cursach.client.controllers;

import com.example.cursach.client.WindowManager;
import com.example.cursach.client.utility.UserSession;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.Entities.Warranty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.io.ObjectOutputStream;
import java.net.Socket;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AddWarrantyController {

    @FXML
    private TextField warrantyStartField;

    @FXML
    private TextField warrantyEndField;

    @FXML
    private TextField warrantyTextField;

    @FXML
    public void handleAddWarranty(ActionEvent actionEvent) {
        String start = warrantyStartField.getText();
        String end = warrantyEndField.getText();
        String text = warrantyTextField.getText();

        if (start.isEmpty() || end.isEmpty() || text.isEmpty()) {
            WindowManager.showError("Все поля должны быть заполнены.");
            return;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd"); // Убедитесь, что формат соответствует вашему вводу
        try {
            Date startDate = dateFormat.parse(start);
            Date endDate = dateFormat.parse(end);

            try (Socket socket = new Socket("localhost", 8081);
                 ObjectOutputStream output = new ObjectOutputStream(socket.getOutputStream())) {
                output.writeObject("ADD_WARRANTY");
                Warranty newWarranty = new Warranty();
                newWarranty.setWarrantyStart(startDate);
                newWarranty.setWarrantyEnd(endDate);
                newWarranty.setWarrantyText(text);
                output.writeObject(newWarranty);
                output.flush();

                WindowManager.showInfo("Гарантия успешно добавлена.");
            } catch (Exception e) {
                e.printStackTrace();
                WindowManager.showError("Ошибка добавления гарантии.");
            }
        } catch (ParseException e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка формата даты. Используйте формат ГГГГ-ММ-ДД.");
        }
    }
    public void handleBack(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountWarranty.fxml", "Аккаунт клиента, работа с услугами", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу комментриев пользователя.");
        }
    }
}

