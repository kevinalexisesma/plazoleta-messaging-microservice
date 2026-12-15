package com.pragma.plazoleta.messaging.model.exception;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ExternalServiceExceptionTest {

    @Test
    void shouldKeepMessageAndOriginalCause() {
        IllegalStateException cause = new IllegalStateException("Connection refused");

        ExternalServiceException exception = new ExternalServiceException(
                ErrorMessage.SMS_SERVICE_UNAVAILABLE.format(), cause);

        assertThat(exception)
                .isInstanceOf(DomainException.class)
                .hasMessage("The SMS service is not available")
                .hasCause(cause);
    }
}
