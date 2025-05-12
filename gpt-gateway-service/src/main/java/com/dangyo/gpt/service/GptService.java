package com.dangyo.gpt.service;

import com.dangyo.gpt.dto.GptImageRequestDto;
import com.dangyo.gpt.dto.GptNutritionRequestDto;
import com.dangyo.gpt.dto.GptResponseDto;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GptService {

    private final WebClient gptWebClient;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String analyzeImage(String base64Image) {
        if (base64Image == null || base64Image.length() < 30) {
            return "[]";
        }

        GptImageRequestDto request = new GptImageRequestDto(base64Image);

        GptResponseDto response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponseDto.class)
                .block();

        if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
            return "[]";
        }

        return response.getChoices().get(0).getMessage().getContent();
    }

    public Map<String, Map<String, Object>> analyzeNutrition(GptNutritionRequestDto request) {
        GptResponseDto response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponseDto.class)
                .block();

        if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
            throw new RuntimeException("GPT response is empty.");
        }

        String rawJson = response.getChoices().get(0).getMessage().getContent();
        String cleaned = rawJson.replaceAll("(?s)^```(json)?\\s*", "").replaceAll("```\\s*$", "").trim();

        if (!cleaned.startsWith("{") || !cleaned.endsWith("}")) {
            throw new RuntimeException("GPT response is not a valid JSON format:\n" + cleaned);
        }

        try {
            return objectMapper.readValue(cleaned, new TypeReference<>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse GPT response", e);
        }
    }
}

