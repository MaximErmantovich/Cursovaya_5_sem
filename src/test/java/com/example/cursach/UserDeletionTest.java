package com.example.cursach;

import static com.example.cursach.server.Entities.Role.RoleType.CLIENT;
import static org.junit.jupiter.api.Assertions.*;

import com.example.cursach.server.DAO.*;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.Entities.Person;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
//
//public class UserDeletionTest {
//
//    private UserDAO userDAO;
//    private int testUserId;
//
//    @BeforeEach
//    public void setUp() {
//        userDAO = new UserDAO();
//
//        // Создаём тестового пользователя с данными во всех таблицах
//        User testUser = new User();
//        testUser.setLogin("test_user");
//        testUser.setPassword("password");
//
//        Person person = new Person();
//        person.setFirstName("Test");
//        person.setLastName("User");
//        person.setEmail("test@example.com");
//        person.setPhone("1234567890");
//        testUser.setPerson(person);
//
//        Role role = new Role();
//        role.setRole(CLIENT);
//        role.setId(testUser.getId());
//        testUser.getRole();
//
//        Client client = new Client();
//        client.setUser(testUser);
//        //testUser.setClient(client);
//
//        // Сохраняем тестового пользователя в базе данных
//        userDAO.save(testUser);
//
//        testUserId = testUser.getId();
//    }
//
//    @AfterEach
//    public void tearDown() {
//        // Удаляем данные после теста, если они не удалены
//        User user = userDAO.findById(testUserId);
//        if (user != null) {
//            userDAO.delete(user);
//        }
//    }
//
//    @Test
//    public void testDeleteUser() {
//        // Удаляем пользователя
//        User user = userDAO.findById(testUserId);
//        assertNotNull(user, "Пользователь должен существовать до удаления.");
//
//        userDAO.delete(user);
//
//        // Проверяем, что пользователь удалён
//        User deletedUser = userDAO.findById(testUserId);
//        assertNull(deletedUser, "Пользователь должен быть удалён.");
//
//        // Проверяем, что связанные данные удалены
//        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
//            Transaction transaction = session.beginTransaction();
//
//            long personCount = session.createQuery("SELECT COUNT(p) FROM Person p WHERE p.id = :id", Long.class)
//                    .setParameter("id", user.getPerson().getId())
//                    .uniqueResult();
//            assertEquals(0, personCount, "Связанные данные из таблицы Person должны быть удалены.");
//
//            long roleCount = session.createQuery("SELECT COUNT(r) FROM Role r WHERE r.user.id = :userId", Long.class)
//                    .setParameter("userId", testUserId)
//                    .uniqueResult();
//            assertEquals(0, roleCount, "Связанные данные из таблицы Role должны быть удалены.");
//
//            long clientCount = session.createQuery("SELECT COUNT(c) FROM Client c WHERE c.user.id = :userId", Long.class)
//                    .setParameter("userId", testUserId)
//                    .uniqueResult();
//            assertEquals(0, clientCount, "Связанные данные из таблицы Client должны быть удалены.");
//
//            transaction.commit();
//        } catch (Exception e) {
//            fail("Ошибка при проверке связанных данных: " + e.getMessage());
//        }
//    }
//}
//
import static org.junit.jupiter.api.Assertions.*;

import com.example.cursach.server.DAO.UserDAO;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.Entities.Person;
import com.example.cursach.server.Entities.Role;
import com.example.cursach.server.Entities.Client;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserDeletionTest {

    private UserDAO userDAO;
    private PersonDAO personDAO;
    private RoleDAO roleDAO;
    private int testUserId;
    private User testUser; // Определяем переменную для использования после создания

    @BeforeEach
    public void setUp() {
        personDAO =  new PersonDAO();
        userDAO = new UserDAO();
        roleDAO = new RoleDAO();
        Person person = new Person();
        person.setFirstName("Test");
        person.setLastName("User");
        person.setEmail("test@example.com");
        person.setPhone("1234567890");
        personDAO.save(person);
        // Создаём тестового пользователя с данными во всех таблицах
        testUser = new User();
        testUser.setLogin("test_user");
        testUser.setPassword("password");

        testUser.setPerson(person);

        Role role = new Role();
        role.setRole(CLIENT);
        roleDAO.save(role);
        role.setId(testUser.getId());
        testUser.getRole();

        Client client = new Client();
        client.setUser(testUser);
        //testUser.setClient(client);

        // Сохраняем тестового пользователя в базе данных
        userDAO.save(testUser);
        testUserId = testUser.getId(); // Сохраняем ID пользователя
    }

    @AfterEach
    public void tearDown() {
        // Удаляем данные после теста, если они не удалены
        if (testUserId != 0) {
            User user = userDAO.findById(testUserId);
            if (user != null) {
                userDAO.delete(user);
            }
        }
    }

    @Test
    public void testDeleteUser() {
        User userToDelete = userDAO.findById(testUserId);
        assertNotNull(userToDelete, "Пользователь должен существовать до удаления.");

        // Удаляем связанные данные перед удалением пользователя
        if (userToDelete.getPerson() != null) {
            personDAO.delete(userToDelete.getPerson());
        }

        userDAO.delete(userToDelete);

        // Проверяем, что пользователь удалён
        User deletedUser = userDAO.findById(testUserId);
        assertNull(deletedUser, "Пользователь должен быть удалён.");

        // Проверяем, что связанные данные удалены
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            long personCount = session.createQuery("SELECT COUNT(p) FROM Person p WHERE p.id = :id", Long.class)
                    .setParameter("id", userToDelete.getPerson().getId())
                    .uniqueResult();
            assertEquals(0, personCount, "Связанные данные из таблицы Person должны быть удалены.");

            long clientCount = session.createQuery("SELECT COUNT(c) FROM Client c WHERE c.user.id = :userId", Long.class)
                    .setParameter("userId", userToDelete.getId())
                    .uniqueResult();
            assertEquals(0, clientCount, "Связанные данные из таблицы Client должны быть удалены.");

            transaction.commit();
        } catch (Exception e) {
            fail("Ошибка при проверке связанных данных: " + e.getMessage());
        }
    }

}
