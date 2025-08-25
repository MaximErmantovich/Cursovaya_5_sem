package com.example.cursach.server.services;

import com.example.cursach.server.DAO.HibernateUtil;
import com.example.cursach.server.DAO.SessionManager;
import com.example.cursach.server.Entities.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.UUID;

public class AuthorizationService {
    private SessionFactory sessionFactory;

//    public boolean authorization(User user) {
//        Session session = null;
//        Transaction transaction = null;
//
//        try {
//            session = HibernateUtil.getSessionFactory().openSession();
//            transaction = session.beginTransaction();
//
//            // Проверка существования пользователя
//            User existingUser = (User) session.createQuery("FROM User WHERE login = :login AND password = :password")
//                .setParameter("login", user.getLogin())
//                .setParameter("password", user.getPassword())
//                .uniqueResult();
//
//            transaction.commit();
//            // Возвращаем true, если пользователь найден
//            return existingUser != null;
//        } catch (Exception e) {
//            if (transaction != null) {
//                transaction.rollback();
//            }
//            e.printStackTrace();
//            return false;
//        } finally {
//            if (session != null) {
//                session.close();
//            }
//        }
//    }
public String authorization(User user) {
    Session session = null;
    Transaction transaction = null;

    try {
        session = HibernateUtil.getSessionFactory().openSession();
        transaction = session.beginTransaction();

        User existingUser = session.createQuery("FROM User WHERE login = :login AND password = :password", User.class)
                .setParameter("login", user.getLogin())
                .setParameter("password", user.getPassword())
                .uniqueResult();

        transaction.commit();

        if (existingUser != null) {
            String sessionId = generateSessionId();
            SessionManager.createSession(sessionId, existingUser);
            return sessionId;
        }
        return null;
    } catch (Exception e) {
        if (transaction != null) {
            transaction.rollback();
        }
        e.printStackTrace();
        return null;
    } finally {
        if (session != null) {
            session.close();
        }
    }
}

    private String generateSessionId() {
        return UUID.randomUUID().toString(); // Генерация уникального ID сессии
    }

}
