package com.example.cursach.server.Servises;

import com.example.cursach.server.DAO.OrdersDAO;
import com.example.cursach.server.Entities.Orders;

import java.util.List;

public class OrderService implements GenericService<Orders> {
    private final OrdersDAO orderDAO = new OrdersDAO();

    @Override
    public void save(Orders order) {
        orderDAO.save(order);
    }

    @Override
    public void update(Orders order) {
        orderDAO.update(order);
    }

    @Override
    public void delete(int id) {
        Orders order = orderDAO.findById(id);
        if (order != null) {
            orderDAO.delete(order);
        }
    }

    @Override
    public Orders findById(int id) {
        return orderDAO.findById(id);
    }

    @Override
    public List<Orders> findAll() {
        return orderDAO.findAll();
    }
    public void createOrder(Orders order) {
        orderDAO.save(order); // Метод для сохранения заказа
    }

}

