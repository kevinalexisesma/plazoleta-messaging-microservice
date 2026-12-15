package com.pragma.plazoleta.messaging.usecase.sendsms;

import com.pragma.plazoleta.messaging.model.sms.Sms;
import com.pragma.plazoleta.messaging.model.sms.gateways.SmsSender;
import com.pragma.plazoleta.messaging.model.validation.RequiredFieldValidator;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SendSmsUseCase {

    private static final String PHONE_NUMBER_FIELD = "phoneNumber";
    private static final String MESSAGE_FIELD = "message";

    private final SmsSender smsSender;

    public void sendSms(Sms sms) {
        RequiredFieldValidator.validateRequired(PHONE_NUMBER_FIELD, sms.getPhoneNumber());
        RequiredFieldValidator.validateRequired(MESSAGE_FIELD, sms.getMessage());
        smsSender.send(sms);
    }
}
