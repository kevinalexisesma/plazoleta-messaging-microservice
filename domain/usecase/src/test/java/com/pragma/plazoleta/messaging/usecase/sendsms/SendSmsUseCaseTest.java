package com.pragma.plazoleta.messaging.usecase.sendsms;

import com.pragma.plazoleta.messaging.model.exception.DomainValidationException;
import com.pragma.plazoleta.messaging.model.exception.ErrorMessage;
import com.pragma.plazoleta.messaging.model.exception.ExternalServiceException;
import com.pragma.plazoleta.messaging.model.sms.Sms;
import com.pragma.plazoleta.messaging.model.sms.gateways.SmsSender;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class SendSmsUseCaseTest {

    private static final String PHONE_NUMBER = "+573005698325";
    private static final String MESSAGE = "Your order 7 is ready. Your pickup PIN is 048213";

    @Mock
    private SmsSender smsSender;

    @InjectMocks
    private SendSmsUseCase sendSmsUseCase;

    @Test
    void shouldSendTheSms() {
        Sms sms = new Sms(PHONE_NUMBER, MESSAGE);

        sendSmsUseCase.sendSms(sms);

        verify(smsSender).send(sms);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void shouldRejectAMissingPhoneNumberWithoutSending(String phoneNumber) {
        Sms sms = new Sms(phoneNumber, MESSAGE);

        assertThatThrownBy(() -> sendSmsUseCase.sendSms(sms))
                .isInstanceOf(DomainValidationException.class)
                .hasMessage("phoneNumber is required");

        verify(smsSender, never()).send(any(Sms.class));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = "   ")
    void shouldRejectAMissingMessageWithoutSending(String message) {
        Sms sms = new Sms(PHONE_NUMBER, message);

        assertThatThrownBy(() -> sendSmsUseCase.sendSms(sms))
                .isInstanceOf(DomainValidationException.class)
                .hasMessage("message is required");

        verify(smsSender, never()).send(any(Sms.class));
    }

    @Test
    void shouldPropagateTheFailureOfTheSmsService() {
        Sms sms = new Sms(PHONE_NUMBER, MESSAGE);
        ExternalServiceException failure = new ExternalServiceException(
                ErrorMessage.SMS_SERVICE_UNAVAILABLE.format(), new IllegalStateException("Timeout"));
        doThrow(failure).when(smsSender).send(sms);

        assertThatThrownBy(() -> sendSmsUseCase.sendSms(sms))
                .isSameAs(failure);
    }
}
