package org.bklvsc.myapplication.auth;

public enum RegisterState {
    USER_ALREADY_REGISTERED("User already registered"),
    SUCCESS("User registered successfully"),
    ERROR("Something went wrong"),
    INVALID_USERNAME_PASSWORD("Invalid username or password");
    private final String message;

    RegisterState(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
