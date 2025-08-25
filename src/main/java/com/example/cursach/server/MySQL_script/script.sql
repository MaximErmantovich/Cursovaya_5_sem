DROP SCHEMA IF EXISTS vroomrentals;
CREATE SCHEMA vroomrentals;

USE vroomrentals;

-- Таблица характеристики
CREATE TABLE characteristics (
                                 id INT AUTO_INCREMENT PRIMARY KEY,
                                 color VARCHAR(50),
                                 frame VARCHAR(50),
                                 `fuel` varchar(45) NOT NULL DEFAULT 'Бензин',
                                 `fuel_consumption` varchar(45) NOT NULL,
                                 year_of_issue YEAR
);

-- Таблица гарантия
CREATE TABLE warranty (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          warranty_start DATE,
                          warranty_end DATE,
                          warranty_text TEXT
);

-- Таблица роль
CREATE TABLE role (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      role ENUM('admin', 'client', 'employee')
);

-- Таблица человек
CREATE TABLE person (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        first_name VARCHAR(50),
                        last_name VARCHAR(50),
                        phone VARCHAR(20),
                        email VARCHAR(100),
                        birth_date DATE
);
-- Таблица пользователь
CREATE TABLE user (
                      id INT AUTO_INCREMENT PRIMARY KEY,
                      login VARCHAR(50),
                      password VARCHAR(50),
                      person_id INT UNIQUE,
                      role_id INT UNIQUE ,
                      FOREIGN KEY (role_id) REFERENCES role(id) ON DELETE CASCADE,
                      FOREIGN KEY (person_id) REFERENCES person(id) ON DELETE CASCADE,
);

CREATE TABLE car (
                     vin VARCHAR(50) PRIMARY KEY,
                     model VARCHAR(50),
                     make VARCHAR(50),
                     price int NOT NULL,
                     characteristics_id INT UNIQUE,
                     FOREIGN KEY (characteristics_id) REFERENCES characteristics(id) ON DELETE CASCADE,
                     warranty_id INT UNIQUE,
                     FOREIGN KEY (warranty_id) REFERENCES warranty(id) ON DELETE CASCADE

);
CREATE TABLE employee (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          post VARCHAR(50),
                          qualification VARCHAR(50),
                          keyEmp INT UNIQUE,
                          user_id INT UNIQUE ,
                          FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
);
CREATE TABLE client(
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       vip BOOLEAN NOT NULL DEFAULT FALSE,
                       driveLicense BOOLEAN NOT NULL DEFAULT FALSE,
                       user_id INT UNIQUE ,
                       FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE,
                       car_id VARCHAR(50),
                       FOREIGN KEY (car_id) REFERENCES car(vin) ON DELETE CASCADE
);
-- Таблица услуги
CREATE TABLE service (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         work VARCHAR(100),
                         notes TEXT
                         order_id INT,
                         FOREIGN KEY (order_id) REFERENCES order(id) ON DELETE CASCADE
);
CREATE TABLE order (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         status ENUM('pending', 'completed', 'canceled') DEFAULT 'pending',
                         words VARCHAR(50),
                         order_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                         service_id INT,
                         user_id INT UNIQUE,
                         FOREIGN KEY (service_id) REFERENCES service(id) ON DELETE CASCADE,
                         FOREIGN KEY (user_id) REFERENCES user(id) ON DELETE CASCADE

);

