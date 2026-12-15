package com.pragma.plazoleta.messaging.model.validation;

import com.pragma.plazoleta.messaging.model.exception.DomainValidationException;
import com.pragma.plazoleta.messaging.model.exception.ErrorMessage;

public final class RequiredFieldValidator {

    private RequiredFieldValidator() {
    }

    public static void validateRequired(String fieldName, String value) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException(ErrorMessage.REQUIRED_FIELD.format(fieldName));
        }
    }
}
