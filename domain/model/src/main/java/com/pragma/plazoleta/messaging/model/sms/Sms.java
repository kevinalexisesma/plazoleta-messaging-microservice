package com.pragma.plazoleta.messaging.model.sms;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder(toBuilder = true)
public class Sms {

    private String phoneNumber;
    private String message;
}
