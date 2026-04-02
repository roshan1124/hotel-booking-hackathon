package com.Hotel.booking_system.auth.dto;

public class AuthResponse {
    private int id;
    private String email;
    private String fullName;
    private String message;
    private String token;  // ← ADD THIS

    public AuthResponse() {
    }

    // Constructor without token (for registration)
    public AuthResponse(int id, String email, String fullName, String message) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.message = message;
        this.token = null;
    }

    // Constructor with token (for login)
    public AuthResponse(int id, String email, String fullName, String message, String token) {
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.message = message;
        this.token = token;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {  // ← ADD THIS
        return token;
    }

    public void setToken(String token) {  // ← ADD THIS
        this.token = token;
    }
}