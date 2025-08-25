package com.example.cursach.server.DTO;

import java.io.Serializable;
import java.time.Year;

public class CarDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private String vin;
    private String model;
    private String make;
    private int price;
    private String frame;
    private String color;
    private int yearOfIssue;
    public CarDTO() {}

    // Конструктор с параметрами
    public CarDTO(String vin, String model, String make, int price, String frame, String color, int yearOfIssue) {
        this.vin = vin;
        this.model = model;
        this.make = make;
        this.price = price;
        this.frame = frame;
        this.color = color;
        this.yearOfIssue = yearOfIssue;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getFrame() {
        return frame;
    }

    public void setFrame(String frame) {
        this.frame = frame;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getYearOfIssue() {
        return yearOfIssue;
    }

    public void setYearOfIssue(int yearOfIssue) {
        this.yearOfIssue = yearOfIssue;
    }
}
