package org.bklvsc.myapplication.update_contragent;

public enum UpdateContragentResult {
    UPDATE_SUCCESSFUL("Successfully updated"),
    UPDATE_FAILED("Something went wrong");

    private String message;

     UpdateContragentResult(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
