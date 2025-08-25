package com.example.cursach.server.Entities;

import javax.persistence.*;


@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "post")
    private String post;
    @Column(name = "qualification")
    private String qualification;
    @Column(name = "keyEmp")
    private int keyEmp;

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

    public String getPost() {
        return post;
    }

    public void setPost(String post) {
        this.post = post;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public int getKeyEmp() {
        return keyEmp;
    }

    public void setKeyEmp(int keyEmp) {
        this.keyEmp = keyEmp;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Employee(int id, String post, String qualification, int keyEmp, User user) {
        this.id = id;
        this.post = post;
        this.qualification = qualification;
        this.keyEmp = keyEmp;
        this.user = user;
    }

    public Employee() {

    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", post='" + post + '\'' +
                ", qualification='" + qualification + '\'' +
                ", keyEmp=" + keyEmp +
                ", user=" + user +
                '}';
    }
}

