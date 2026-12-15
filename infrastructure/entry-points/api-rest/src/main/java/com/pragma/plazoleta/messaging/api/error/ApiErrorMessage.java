package com.pragma.plazoleta.messaging.api.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ApiErrorMessage {

    MALFORMED_BODY("Malformed request body"),
    MISSING_BODY("Request body is missing"),
    AUTHENTICATION_REQUIRED("A valid access token is required"),
    ACCESS_DENIED("Your role is not allowed to perform this action"),
    UNEXPECTED_ERROR("An unexpected error occurred");

    private final String message;
}
