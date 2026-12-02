package com.example.restservice;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration 
public class HttpClientConfig {
    @Bean
    RestClient pensionPaymentsClient(RestClient.Builder builder) {
        return builder
                .baseUrl("http://localhost:8080")
                .defaultHeader("Accept", "application/json")
                .build();
    }

}
