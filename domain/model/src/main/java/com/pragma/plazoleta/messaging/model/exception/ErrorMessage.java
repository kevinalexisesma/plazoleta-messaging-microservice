package com.pragma.plazoleta.messaging.model.exception;

public enum ErrorMessage {

    REQUIRED_FIELD("%s is required"),
    SMS_SERVICE_UNAVAILABLE("The SMS service is not available");

    private final String template;

    ErrorMessage(String template) {
        this.template = template;
    }

    public String format(Object... args) {
        return String.format(template, args);
    }
}
