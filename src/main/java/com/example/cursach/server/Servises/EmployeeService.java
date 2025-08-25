package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.EmployeeDAO;
import com.example.cursach.server.Entities.Employee;

import java.util.List;

public class EmployeeService implements GenericService<Employee> {
    private final EmployeeDAO clientDAO = new EmployeeDAO();

    @Override
    public void save(Employee client) {
        clientDAO.save(client);
    }

    @Override
    public void update(Employee client) {
        clientDAO.update(client);
    }

    @Override
    public void delete(int id) {
        Employee client = clientDAO.findById(id);
        if (client != null) {
            clientDAO.delete(client);
        }
    }

    @Override
    public Employee findById(int id) {
        return clientDAO.findById(id);
    }

    @Override
    public List<Employee> findAll() {
        return clientDAO.findAll();
    }

    public Employee findByUserId(int id) {return clientDAO.findByUserId(id);
    }
}