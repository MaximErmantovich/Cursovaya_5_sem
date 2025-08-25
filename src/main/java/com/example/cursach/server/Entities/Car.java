package com.example.cursach.server.Entities;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "car")
public class Car implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    private String vin;
    @Column(name = "model")
    private String model;
    @Column(name = "make")
    private String make;
    @Column(name = "price")
    private int price;

    @OneToOne
    @JoinColumn(name = "characteristics_id", unique = true)
    private Characteristics characteristics;

    @OneToOne
    @JoinColumn(name = "warranty_id", unique = true)
    private Warranty warranty;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    // Геттеры и сеттеры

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

    public Characteristics getCharacteristics() {
        return characteristics;
    }

    public void setCharacteristics(Characteristics characteristics) {
        this.characteristics = characteristics;
    }

    public Warranty getWarranty() {
        return warranty;
    }

    public void setWarranty(Warranty warranty) {
        this.warranty = warranty;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Car() {
    }

    public Car(String vin, String model, String make, int price, Characteristics characteristics, Warranty warranty, Client client) {
        this.vin = vin;
        this.model = model;
        this.make = make;
        this.price = price;
        this.characteristics = characteristics;
        this.warranty = warranty;
        this.client = client;
    }

    @Override
    public String toString() {
        return "vin='" + vin + '\'' +
                ", model='" + model + '\'' +
                ", make='" + make + '\'';
    }
}

