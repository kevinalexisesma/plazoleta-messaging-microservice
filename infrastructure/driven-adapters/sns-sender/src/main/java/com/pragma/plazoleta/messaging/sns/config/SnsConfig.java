package com.pragma.plazoleta.messaging.sns.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.SnsClientBuilder;

import java.net.URI;
import java.time.Duration;

@Configuration
public class SnsConfig {

    private final String region;
    private final String endpoint;
    private final Duration apiCallTimeout;

    public SnsConfig(@Value("${adapter.sns.region}") String region,
                     @Value("${adapter.sns.endpoint}") String endpoint,
                     @Value("${adapter.sns.api-call-timeout}") Duration apiCallTimeout) {
        this.region = region;
        this.endpoint = endpoint;
        this.apiCallTimeout = apiCallTimeout;
    }

    @Bean
    public SnsClient snsClient() {
        SnsClientBuilder builder = SnsClient.builder()
                .region(Region.of(region))
                .overrideConfiguration(configuration -> configuration.apiCallTimeout(apiCallTimeout));
        if (!endpoint.isBlank()) {
            builder.endpointOverride(URI.create(endpoint));
        }
        return builder.build();
    }
}
