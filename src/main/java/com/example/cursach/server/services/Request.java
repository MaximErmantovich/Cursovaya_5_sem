package com.example.cursach.server.services;

public class Request {
    private String requestType;
    private String message;

    public Request() {

    }

    public Request(String requestType, String message) {
        this.requestType = requestType;
        this.message = message;
    }

    public String getRequestType() {
        return requestType;
    }

    public void setRequestType(String requestType) {
        this.requestType = requestType;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
