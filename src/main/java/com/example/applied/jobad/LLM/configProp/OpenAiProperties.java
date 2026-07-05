package com.example.applied.jobad.LLM.configProp;


import org.springframework.boot.context.properties.ConfigurationProperties;

import com.openai.models.ChatModel;

@ConfigurationProperties(prefix = "openai")
public record OpenAiProperties(
        String apiKey,
        ChatModel model,
        int timeoutSeconds,
        int maxOutputTokens
) {
}