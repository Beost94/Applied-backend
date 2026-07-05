package com.example.applied.jobad.LLM;

import com.example.applied.jobad.LLM.configProp.OpenAiProperties;
import com.openai.client.OpenAIClient;
import com.openai.client.okhttp.OpenAIOkHttpClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.StructuredChatCompletionCreateParams;

import org.springframework.stereotype.Service;
import io.github.cdimascio.dotenv.Dotenv;
import com.openai.models.chat.completions.ChatCompletionCreateParams;



@Service
public class LLM {


    private final OpenAiProperties openAiProperties;

    public LLM(OpenAiProperties openAiProperties) {
        this.openAiProperties = openAiProperties;
    }
        private static final String SYSTEM_PROMPT = """
            You extract structured information from job advertisements.

            Rules:
            - Use only the information you are given.
            - Do not guess.
            - Use "unknown" if information is missing.
            - Shorten or clean wording when appropriate, but do not change meaning.
            """;

    public JobAdExtractionResult response(String adText, String url) {

        String apiKey = openAiProperties.apiKey();
        ChatModel chatModel = openAiProperties.model();
        int maxTokens = openAiProperties.maxOutputTokens();
        int timeoutSec = openAiProperties.timeoutSeconds();
        String userPrompt = """
                URL:
                %s

                Job advertisement text:
                %s
                """.formatted(url, adText);

        OpenAIClient client = OpenAIOkHttpClient.builder()
                .apiKey(apiKey)
                .build();

        StructuredChatCompletionCreateParams<JobAdExtractionResult> params =
                ChatCompletionCreateParams.builder()
                        .addSystemMessage(SYSTEM_PROMPT)
                        .addUserMessage(userPrompt)
                        .model(chatModel)
                        .responseFormat(JobAdExtractionResult.class)
                        .build();

        return client.chat()
                .completions()
                .create(params)
                .choices()
                .stream()
                .flatMap(choice -> choice.message().content().stream())
                .findFirst()
                .orElseThrow();
    }
}