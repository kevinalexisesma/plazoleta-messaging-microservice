package com.pragma.plazoleta.messaging.api.dto;

public record SendSmsRequest(
        String phoneNumber,
        String message
) {
}
