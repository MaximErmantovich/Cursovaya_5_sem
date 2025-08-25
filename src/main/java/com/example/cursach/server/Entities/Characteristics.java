package com.example.cursach.server.Entities;

import com.example.cursach.server.services.YearAttributeConverter;

import javax.persistence.*;
import java.io.Serializable;
import java.time.Year;

@Entity
@Table(name = "characteristics")
public class Characteristics implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "color")
    private String color;
    @Column(name = "frame")
    private String frame;
    @Column(name = "fuel")
    private String fuel;
    @Column(name = "fuelConsumption")
    private String fuelConsumption;
    @Column(name = "yearOfIssue")
    private int yearOfIssue;

    // Геттеры и сеттеры

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFrame() {
        return frame;
    }

    public void setFrame(String frame) {
        this.frame = frame;
    }

    public String getFuel() {
        return fuel;
    }

    public void setFuel(String fuel) {
        this.fuel = fuel;
    }

    public String getFuelConsumption() {
        return fuelConsumption;
    }

    public void setFuelConsumption(String fuelConsumption) {
        this.fuelConsumption = fuelConsumption;
    }

    public int getYearOfIssue() {
        return yearOfIssue;
    }

    public void setYearOfIssue(int yearOfIssue) {
        this.yearOfIssue = yearOfIssue;
    }

    public Characteristics() {

    }

    public Characteristics(int id, String color, String frame, String fuel, String fuelConsumption, int yearOfIssue) {
        this.id = id;
        this.color = color;
        this.frame = frame;
        this.fuel = fuel;
        this.fuelConsumption = fuelConsumption;
        this.yearOfIssue = yearOfIssue;
    }

    @Override
    public String toString() {
        return "Characteristics{" +
                "id=" + id +
                ", color='" + color + '\'' +
                ", frame='" + frame + '\'' +
                ", fuel='" + fuel + '\'' +
                ", fuelConsumption='" + fuelConsumption + '\'' +
                ", yearOfIssue=" + yearOfIssue +
                '}';
    }
}

