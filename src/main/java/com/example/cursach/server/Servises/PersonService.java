package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.OrdersDAO;
import com.example.cursach.server.DAO.PersonDAO;
import com.example.cursach.server.Entities.Orders;
import com.example.cursach.server.Entities.Person;

import java.util.List;

public class PersonService implements GenericService{
    private final PersonDAO personDAO = new PersonDAO();

//    @Override
    public void save(Person person) {
        personDAO.save(person);
    }

//    @Override
    public void update(Person person) {
        personDAO.update(person);
    }

    @Override
    public void save(Object entity) {

    }

    @Override
    public void update(Object entity) {

    }

    @Override
    public void delete(int id) {
        Person person = personDAO.findById(id);
        if (person != null) {
            personDAO.delete(person);
        }
    }

    @Override
    public Person findById(int id) {
        return personDAO.findById(id);
    }

    @Override
    public List<Person> findAll() {
        return personDAO.findAll();
    }
}
