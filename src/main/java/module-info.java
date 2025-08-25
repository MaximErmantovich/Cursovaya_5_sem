module com.example.cursach {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires java.naming;
    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;
    requires java.persistence;
    requires org.hibernate.orm.core;
    requires gson;
    requires spring.security.crypto;
    requires java.sql;

    opens com.example.cursach.client to javafx.fxml;
    //opens com.example.cursach.client.controllers to javafx.fxml;
    opens com.example.cursach.server.Entities to org.hibernate.orm.core,gson;
    exports com.example.cursach.server.DTO;
    opens com.example.cursach.server.DTO to gson;
    exports com.example.cursach.client;
    //exports com.example.cursach.client.controllers;
    exports com.example.cursach.server.Entities;
    exports com.example.cursach.client.controllers;
    opens com.example.cursach.client.controllers to javafx.fxml;
    opens com.example.cursach to gson;
    opens com.example.cursach.server.services to gson;
}