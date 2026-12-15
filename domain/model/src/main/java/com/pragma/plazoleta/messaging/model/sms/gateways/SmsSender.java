package com.pragma.plazoleta.messaging.model.sms.gateways;

import com.pragma.plazoleta.messaging.model.sms.Sms;

public interface SmsSender {

    void send(Sms sms);
}
