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

public class EditWarrantyController {


    @FXML
    private TextField warrantyStartField;

    @FXML
    private TextField warrantyEndField;

    @FXML
    private TextField warrantyTextField;

    private Warranty warrantyToEdit;

    public void initialize(Warranty warranty) {
        this.warrantyToEdit = warranty;
        warrantyStartField.setText(warranty.getWarrantyStart().toString());
        warrantyEndField.setText(warranty.getWarrantyEnd().toString());
        warrantyTextField.setText(warranty.getWarrantyText());
    }

    @FXML
    public void handleUpdateWarranty(ActionEvent actionEvent) {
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
                output.writeObject("UPDATE_WARRANTY");
                warrantyToEdit.setWarrantyStart(startDate);
                warrantyToEdit.setWarrantyEnd(endDate);
                warrantyToEdit.setWarrantyText(text);
                output.writeObject(warrantyToEdit);
                output.flush();

                WindowManager.showInfo("Гарантия успешно обновлена.");
            } catch (Exception e) {
                e.printStackTrace();
                WindowManager.showError("Ошибка обновления гарантии.");
            }
        } catch (ParseException e) {
            e.printStackTrace();
            WindowManager.showError("Ошибка формата даты. Используйте формат ГГГГ-ММ-ДД.");
        }
    }

    public void handleBack(ActionEvent actionEvent) {
        User user = UserSession.getUserData();
        if (user != null) {
            WindowManager.openWindowWithData("/fxml/EmployeeAccountWarranty.fxml", "Аккаунт клиента, работа с гарантиями", user);}
        else {
            WindowManager.showError("Не удалось загрузить страницу.");
        }
    }
}

