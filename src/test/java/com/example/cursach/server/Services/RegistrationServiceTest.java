package com.example.cursach.server.Services;
import com.example.cursach.server.Entities.*;
import com.example.cursach.server.Servises.UserService;
import com.example.cursach.server.services.RegistrationService;
import com.example.cursach.server.services.Response;
import com.example.cursach.server.DAO.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Collections;

public class RegistrationServiceTest {

    private RegistrationService registrationService;
    private UserService mockUserService;
    private Session mockSession;
    private SessionFactory mockSessionFactory;

    @BeforeEach
    public void setUp() {
        mockUserService = mock(UserService.class);
        registrationService = new RegistrationService(mockUserService);
        mockSession = mock(Session.class);
        mockSessionFactory = mock(SessionFactory.class);

        // Настройка заглушки для SessionFactory
        when(mockSessionFactory.openSession()).thenReturn(mockSession);
        //HibernateUtil.setSessionFactory(mockSessionFactory); // Устанавливаем заглушку SessionFactory
    }

    @Test
    public void testRegisterClient_Success() {
        // Arrange
        Person person = new Person();
        User user = new User();
        Client client = new Client();
        Role role = new Role();

        when(mockUserService.findAll()).thenReturn(Collections.emptyList());
        when(mockSession.beginTransaction()).thenReturn(mock(Transaction.class));

        // Act
        Response response = registrationService.registerClient(person, user, client, role);

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("Регистрация завершена успешно.", response.getMessage());
    }

    @Test
    public void testRegisterClient_UserExists() {
        // Arrange
        Person person = new Person();
        User user = new User();
        Client client = new Client();
        Role role = new Role();

        // Simulate existing user
        when(mockUserService.findAll()).thenReturn(Collections.singletonList(new User("existingUser", "password")));

        // Act
        Response response = registrationService.registerClient(person, user, client, role);

        // Assert
        assertFalse(response.isSuccess());
        assertEquals("Ошибка регистрации: пользователь с таким логином уже существует.", response.getMessage());
    }

    @Test
    public void testRegisterClient_Exception() {
        // Arrange
        Person person = new Person();
        User user = new User();
        Client client = new Client();
        Role role = new Role();

        when(mockUserService.findAll()).thenReturn(Collections.emptyList());
        when(mockSession.beginTransaction()).thenThrow(new RuntimeException("Database error"));

        // Act
        Response response = registrationService.registerClient(person, user, client, role);

        // Assert
        assertFalse(response.isSuccess());
        assertTrue(response.getMessage().contains("Ошибка регистрации: Database error"));
    }
}


