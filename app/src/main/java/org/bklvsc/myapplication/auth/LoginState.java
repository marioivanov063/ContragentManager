package org.bklvsc.myapplication.auth;

public enum LoginState {
    BAD_CREDENTIALS("Bad credentials"),
    SUCCESS("Success");

    private final String message;

    LoginState(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
