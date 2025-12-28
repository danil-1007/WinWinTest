package com.example.auth.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.auth.dto.TransformRequest;
import com.example.auth.dto.TransformResponse;


@Service
public class DataApiClient {

    private final WebClient webClient;
    private final String baseUrl;
    private final String internalToken;

    public DataApiClient(
            WebClient webClient,
            @Value("${data-api.url}") String baseUrl,
            @Value("${data-api.internal-token}") String internalToken
    ) {
        this.webClient = webClient;
        this.baseUrl = baseUrl;
        this.internalToken = internalToken;
    }

    public TransformResponse transform(String text) {
        return webClient.post()
                .uri(baseUrl + "/api/transform")
                .header("X-Internal-Token", internalToken)
                .bodyValue(new TransformRequest(text))
                .retrieve()
                .bodyToMono(TransformResponse.class)
                .block();
    }
}