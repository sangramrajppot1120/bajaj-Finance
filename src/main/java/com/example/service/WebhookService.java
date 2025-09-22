package com.example.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.example.dto.WebhookRequest;
import com.example.dto.WebhookResponse;
import com.example.dto.FinalSubmissionRequest;

@Service
public class WebhookService {

    private final WebClient webClient;

    public WebhookService(WebClient.Builder builder) {
        this.webClient = builder.build();
    }

    // 🔹 Method 1: Generate Webhook
    public WebhookResponse generateWebhook(WebhookRequest request, String url) {
        return webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .bodyToMono(WebhookResponse.class)
                .block();
    }

    // 🔹 Method 2: Submit Final Query
    public String submitFinalQuery(String url, String accessToken, String finalQuery) {
        return webClient.post()
                .uri(url)
                .contentType(MediaType.APPLICATION_JSON)
                // ❌ Remove "Bearer "
                .header("Authorization", accessToken)
                .bodyValue(new FinalSubmissionRequest(finalQuery))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

}
