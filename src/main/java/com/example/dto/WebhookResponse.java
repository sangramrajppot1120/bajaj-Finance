package com.example.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class WebhookResponse {
    private String webhook;
    private String accessToken;
}

