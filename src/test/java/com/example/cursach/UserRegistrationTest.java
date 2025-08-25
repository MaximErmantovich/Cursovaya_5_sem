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

public class UserRegistrationTest {

    private UserDAO userDAO;
    private PersonDAO personDAO;
    private RoleDAO roleDAO;
    private ClientDAO clientDAO;
    private int testUserId;
    private User testUser;

    @BeforeEach
    public void setUp() {
        personDAO = new PersonDAO();
        userDAO = new UserDAO();
        roleDAO = new RoleDAO();
        clientDAO = new ClientDAO();
        // Создаем тестового пользователя
        Person person = new Person();
        person.setFirstName("Test");
        person.setLastName("User");
        person.setEmail("test@example.com");
        person.setPhone("1234567890");
        personDAO.save(person);

        testUser = new User();
        testUser.setLogin("test_user");
        testUser.setPassword("password");
        testUser.setPerson(person);

        Role role = new Role();
        role.setRole(CLIENT); // Убедитесь, что роль задана корректно
        roleDAO.save(role);
        testUser.setRole(role);
// Сохраняем тестового пользователя в базе данных
        userDAO.save(testUser);
        Client client = new Client();
        client.setUser(testUser);
        clientDAO.save(client); // Предполагается, что у вас есть метод для сохранения клиента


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
    public void testRegisterUser() {
        User registeredUser = userDAO.findById(testUserId);
        assertNotNull(registeredUser, "Пользователь должен существовать после регистрации.");

        // Проверяем данные пользователя
        assertEquals("test_user", registeredUser.getLogin(), "Логин должен совпадать.");
        assertEquals("password", registeredUser.getPassword(), "Пароль должен совпадать.");
        assertNotNull(registeredUser.getPerson(), "Связанный объект Person должен существовать.");

        // Проверяем, что связанные данные корректны
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            long personCount = session.createQuery("SELECT COUNT(p) FROM Person p WHERE p.id = :id", Long.class)
                    .setParameter("id", registeredUser.getPerson().getId())
                    .uniqueResult();
            assertEquals(1, personCount, "Связанные данные из таблицы Person должны существовать.");

            long clientCount = session.createQuery("SELECT COUNT(c) FROM Client c WHERE c.user.id = :userId", Long.class)
                    .setParameter("userId", registeredUser.getId())
                    .uniqueResult();
            assertEquals(1, clientCount, "Связанные данные из таблицы Client должны существовать.");

            transaction.commit();
        } catch (Exception e) {
            fail("Ошибка при проверке связанных данных: " + e.getMessage());
        }
    }
}

