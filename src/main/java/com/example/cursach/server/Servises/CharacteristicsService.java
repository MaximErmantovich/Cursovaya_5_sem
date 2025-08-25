package com.example.cursach.server.Servises;


import com.example.cursach.server.DAO.CharacteristicsDAO;
import com.example.cursach.server.Entities.Characteristics;

import java.util.List;

public class CharacteristicsService implements GenericService<Characteristics> {
    private final CharacteristicsDAO carDAO = new CharacteristicsDAO();

    @Override
    public void save(Characteristics car) {
        carDAO.save(car);
    }

    @Override
    public void update(Characteristics car) {
        carDAO.update(car);
    }

    @Override
    public void delete(int id) {
        Characteristics car = carDAO.findById(id);
        if (car != null) {
            carDAO.delete(car);
        }
    }

    @Override
    public Characteristics findById(int id) {
        return carDAO.findById(id);
    }

    @Override
    public List<Characteristics> findAll() {
        return carDAO.findAll();
    }
}

