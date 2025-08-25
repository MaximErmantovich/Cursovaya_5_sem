package com.example.cursach.server.services;

import com.example.cursach.server.Entities.*;
import com.example.cursach.server.DAO.HibernateUtil;

// Пример на Java с использованием Hibernate

import com.example.cursach.server.Servises.UserService;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class RegistrationService {
    private final UserService userService;

    public RegistrationService(UserService userService) {
        this.userService = userService;
    }

    public Response registerClient(Person person, User user, Client client, Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            List<User> users = userService.findAll();
            transaction = session.beginTransaction();

            // Проверяем, существует ли пользователь с таким логином
            boolean userExists = users.stream()
                    .anyMatch(existingUser -> existingUser.getLogin() != null && existingUser.getLogin().equals(user.getLogin()));


            if (userExists) {
                return new Response(false, "Ошибка регистрации: пользователь с таким логином уже существует.");
            }

            // Сохранение Person
            session.save(person);
            // Сохранение Role
            session.save(role);
            // Сохранение User
            user.setPerson(person);
            user.setRole(role);
            session.save(user);
            // Сохранение Client
            client.setUser(user);
            session.save(client);
            transaction.commit();
            return new Response(true, "Регистрация завершена успешно.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return new Response(false, "Ошибка регистрации: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    public Response deleteClient(Person person, User user, Client client, Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.delete(person);
            session.delete(role);
            session.delete(user);
            session.delete(client);
            transaction.commit();
            return new Response(true, "Удаление успешно завершено.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return new Response(false, "Ошибка при удалении: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    public Response updateClient(Person person, User user, Client client, Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(person);
            session.update(role);
            user.setPerson(person);
            user.setRole(role);
            session.update(user);
            client.setUser(user);
            session.update(client);
            transaction.commit();
            return new Response(true, "Обновление успешно завершено.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return new Response(false, "Ошибка при обновлении данных: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    public Response updateEmployee(Person person, User user, Employee employee, Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(person);
            session.update(role);
            user.setPerson(person);
            user.setRole(role);
            session.update(user);
            employee.setUser(user);
            session.update(employee);
            transaction.commit();
            return new Response(true, "Обновление успешно завершено.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return new Response(false, "Ошибка при обновлении данных: " + e.getMessage());
        } finally {
            session.close();
        }
    }
    public Response deleteEmployee(Person person, User user, Employee employee, Role role) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.update(person);
            session.update(role);
            user.setPerson(person);
            user.setRole(role);
            session.update(user);
            employee.setUser(user);
            session.update(employee);
            transaction.commit();
            return new Response(true, "Обновление успешно завершено.");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return new Response(false, "Ошибка при обновлении данных: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}
