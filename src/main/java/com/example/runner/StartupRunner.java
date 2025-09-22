package com.example.runner;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.example.dto.WebhookRequest;
import com.example.dto.WebhookResponse;
import com.example.service.WebhookService;
@Component
public class StartupRunner implements ApplicationRunner {
    @Value("${app.generate-webhook.url}") private String generateUrl;
    @Value("${app.test-webhook.url}") private String testUrl;
    @Value("${app.name}") private String name;
    @Value("${app.regNo}") private String regNo;
    @Value("${app.email}") private String email;

    private final WebhookService webhookService;

    public StartupRunner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // Step 1: Generate webhook
        WebhookRequest req = new WebhookRequest(name, regNo, email);
        WebhookResponse resp = webhookService.generateWebhook(req, generateUrl);
        System.out.println("Response from generateWebhook: " + resp);

        // Step 2: Pick SQL query manually for your regNo
        String finalQuery = "SELECT * FROM students;"; // Replace with actual solution

        // Step 3: Submit to webhook/testWebhook
        String submissionResp = webhookService.submitFinalQuery(
                resp.getWebhook() != null ? resp.getWebhook() : testUrl,
                resp.getAccessToken(),
                finalQuery
        );
        System.out.println("Submission Response: " + submissionResp);
    }
}
	
	