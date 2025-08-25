package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.CarDAO;
import com.example.cursach.server.DTO.CarDTO;
import com.example.cursach.server.Entities.Car;

import java.util.List;

public class CarService implements GenericService<Car> {
    private final CarDAO carDAO = new CarDAO();

    @Override
    public void save(Car car) {
        carDAO.save(car);
    }

    @Override
    public void update(Car car) {
        carDAO.update(car);
    }

    @Override
    public void delete(int id) {
        Car car = carDAO.findById(id);
        if (car != null) {
            carDAO.delete(car);
        }
    }

    @Override
    public Car findById(int id) {
        return carDAO.findById(id);
    }

    @Override
    public List<Car> findAll() {
        return carDAO.findAll();
    }
    public List<CarDTO> findAllCars() {
        return carDAO.findAllCars();
    }
    public List<String> findCarsByUserId(int id){return carDAO.findCarsByUserId(id);}
}

