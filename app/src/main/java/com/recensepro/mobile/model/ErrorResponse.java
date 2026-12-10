package com.recensepro.mobile.model;

import java.util.Map;

public class ErrorResponse {
    private int status;
    private String message;
    private Map<String, String> errors; // détail par champ (erreurs de validation)

    public int getStatus() { return status; }
    public String getMessage() { return message; }
    public Map<String, String> getErrors() { return errors; }
}
