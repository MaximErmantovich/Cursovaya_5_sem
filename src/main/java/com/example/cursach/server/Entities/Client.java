package com.example.cursach.server.Entities;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "client")
public class Client implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "vip")
    private boolean vip = false;
    @Column(name = "driveLicense")
    private boolean driveLicense = false;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    // Геттеры и сеттеры

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isVip() {
        return vip;
    }

    public void setVip(boolean vip) {
        this.vip = vip;
    }

    public boolean isDriveLicense() {
        return driveLicense;
    }

    public void setDriveLicense(boolean driveLicense) {
        this.driveLicense = driveLicense;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Client(int id, boolean vip, boolean driveLicense, User user) {
        this.id = id;
        this.vip = vip;
        this.driveLicense = driveLicense;
        this.user = user;
    }

    public Client() {
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", vip=" + vip +
                ", driveLicense=" + driveLicense +
                ", user=" + user +
                '}';
    }
}

