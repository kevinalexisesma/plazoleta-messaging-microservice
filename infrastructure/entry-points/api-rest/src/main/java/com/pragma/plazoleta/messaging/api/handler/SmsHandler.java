package com.pragma.plazoleta.messaging.api.handler;

import com.pragma.plazoleta.messaging.api.dto.SendSmsRequest;
import com.pragma.plazoleta.messaging.api.mapper.SmsRestMapper;
import com.pragma.plazoleta.messaging.usecase.sendsms.SendSmsUseCase;
import jakarta.servlet.ServletException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class SmsHandler {

    private final SendSmsUseCase sendSmsUseCase;

    public ServerResponse sendSms(ServerRequest request) throws ServletException, IOException {
        SendSmsRequest sendSmsRequest = RequestBodyReader.readBody(request, SendSmsRequest.class);
        sendSmsUseCase.sendSms(SmsRestMapper.toDomain(sendSmsRequest));

        return ServerResponse.accepted().build();
    }
}
