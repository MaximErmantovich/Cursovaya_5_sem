package com.example.cursach.client.utility;

import com.example.cursach.server.Entities.User;

public class UserSession {
    private static String sessionId;
    private static User userData;

    // Получение sessionId
    public static String getSessionId() {
        return sessionId;
    }

    // Установка sessionId
    public static void setSessionId(String sessionId) {
        UserSession.sessionId = sessionId;
    }

    // Получение данных пользователя
    public static User getUserData() {
        return userData;
    }

    // Установка данных пользователя
    public static void setUserData(User userData) {
        UserSession.userData = userData;
    }

    // Очистка данных сессии
    public static void clearSession() {
        sessionId = null;
        userData = null;
    }
}


