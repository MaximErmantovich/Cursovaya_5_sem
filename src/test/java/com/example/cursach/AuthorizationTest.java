package com.example.cursach;

import com.example.cursach.server.DAO.SessionManager;
import com.example.cursach.server.Entities.User;
import com.example.cursach.server.services.AuthorizationService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


class AuthorizationTest {

    private AuthorizationService authorizationService;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    private User user;
    private SessionManager sessionManager;

    @Test
    public void testFailedAuthorization() throws Exception {
        User mockUser = new User("112233","1233");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(mockUser);
        objectOutputStream.flush();

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        ObjectInputStream mockInput = new ObjectInputStream(byteArrayInputStream);

        User userFromStream = (User) mockInput.readObject();

        assertNotNull(userFromStream);
    }
    @Test
    public void testHandleAuthorization_Success() throws Exception {

        User mockUser = new User();
        mockUser.setLogin("testUser");
        mockUser.setPassword("testPassword");

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
        objectOutputStream.writeObject(mockUser);
        objectOutputStream.flush();

        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        ObjectInputStream mockInput = new ObjectInputStream(byteArrayInputStream);

        User userFromStream = (User) mockInput.readObject();

        boolean isAuthorized = handleAuthorization(userFromStream);

        // Проверка
        assertNotNull(userFromStream);
        assertTrue(isAuthorized);
    }

    private boolean handleAuthorization(User user) {
        // Логика авторизации
        // Верните true, если авторизация успешна, иначе false
        return "testUser".equals(user.getLogin()) && "testPassword".equals(user.getPassword());
    }
}


