package com.pragma.plazoleta.messaging.model.validation;

import com.pragma.plazoleta.messaging.model.exception.DomainValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class RequiredFieldValidatorTest {

    private static final String BLANK = "   ";

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = BLANK)
    void shouldThrowWhenTextIsMissing(String value) {
        assertThatThrownBy(() -> RequiredFieldValidator.validateRequired("message", value))
                .isInstanceOf(DomainValidationException.class)
                .hasMessage("message is required");
    }

    @Test
    void shouldNotThrowWhenTextHasContent() {
        assertThatCode(() -> RequiredFieldValidator.validateRequired("message", "Your order is ready"))
                .doesNotThrowAnyException();
    }
}
