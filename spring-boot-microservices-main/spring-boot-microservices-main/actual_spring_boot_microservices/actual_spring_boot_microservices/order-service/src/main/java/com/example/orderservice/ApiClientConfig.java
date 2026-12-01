package com.example.orderservice;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ApiClientConfig {

    @Bean
    RestClient userRestClient(
            RestClient.Builder builder,
            @Value("${services.user.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean
    RestClient productRestClient(
            RestClient.Builder builder,
            @Value("${services.product.base-url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }
}
