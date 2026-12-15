package com.pragma.plazoleta.messaging.api.mapper;

import com.pragma.plazoleta.messaging.api.dto.SendSmsRequest;
import com.pragma.plazoleta.messaging.model.sms.Sms;

public final class SmsRestMapper {

    private SmsRestMapper() {}

    public static Sms toDomain(SendSmsRequest request) {
        return Sms.builder()
                .phoneNumber(request.phoneNumber())
                .message(request.message())
                .build();
    }
}
