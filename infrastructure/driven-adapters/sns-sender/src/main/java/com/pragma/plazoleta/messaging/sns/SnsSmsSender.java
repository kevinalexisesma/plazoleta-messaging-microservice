package com.pragma.plazoleta.messaging.sns;

import com.pragma.plazoleta.messaging.model.exception.ErrorMessage;
import com.pragma.plazoleta.messaging.model.exception.ExternalServiceException;
import com.pragma.plazoleta.messaging.model.sms.Sms;
import com.pragma.plazoleta.messaging.model.sms.gateways.SmsSender;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.MessageAttributeValue;
import software.amazon.awssdk.services.sns.model.PublishRequest;

import java.util.Map;

@Component
public class SnsSmsSender implements SmsSender {

    private static final String INTERNATIONAL_PREFIX = "+";
    private static final String SMS_TYPE_ATTRIBUTE = "AWS.SNS.SMS.SMSType";
    private static final MessageAttributeValue TRANSACTIONAL_SMS_TYPE = MessageAttributeValue.builder()
            .dataType("String")
            .stringValue("Transactional")
            .build();

    private final SnsClient snsClient;
    private final String defaultCountryCode;

    public SnsSmsSender(SnsClient snsClient,
                        @Value("${adapter.sns.default-country-code}") String defaultCountryCode) {
        this.snsClient = snsClient;
        this.defaultCountryCode = defaultCountryCode;
    }

    @Override
    public void send(Sms sms) {
        PublishRequest publishRequest = PublishRequest.builder()
                .phoneNumber(toInternationalFormat(sms.getPhoneNumber()))
                .message(sms.getMessage())
                .messageAttributes(Map.of(SMS_TYPE_ATTRIBUTE, TRANSACTIONAL_SMS_TYPE))
                .build();
        try {
            snsClient.publish(publishRequest);
        } catch (SdkException exception) {
            throw new ExternalServiceException(ErrorMessage.SMS_SERVICE_UNAVAILABLE.format(), exception);
        }
    }

    private String toInternationalFormat(String phoneNumber) {
        return phoneNumber.startsWith(INTERNATIONAL_PREFIX) ? phoneNumber : defaultCountryCode + phoneNumber;
    }
}
