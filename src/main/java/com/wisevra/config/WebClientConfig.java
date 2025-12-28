package com.wisevra.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {
    @Bean
    public WebClient asaasWebClient(@org.springframework.beans.factory.annotation.Value("${asaas.api-url}") String asaasApiUrl) {
        return WebClient.builder().baseUrl(asaasApiUrl).build();
    }
}
