package com.dangyo.gpt.service;

import com.dangyo.gpt.dto.GptDailyReportRequest;
import com.dangyo.gpt.dto.GptImageRequest;
import com.dangyo.gpt.dto.GptNutritionRequest;
import com.dangyo.gpt.dto.GptResponse;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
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

        GptImageRequest request = new GptImageRequest(base64Image);

        GptResponse response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponse.class)
                .block();

        if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
            return "[]";
        }

        return response.getChoices().get(0).getMessage().getContent();
    }

    public Map<String, Map<String, Object>> analyzeNutrition(GptNutritionRequest request) {
        GptResponse response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponse.class)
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

    public String generateDailyFeedback(GptDailyReportRequest request) {
        String prompt = buildDailyPrompt(request);

        GptResponse response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(Map.of(
                        "model", "gpt-4o",
                        "messages", List.of(
                                Map.of("role", "system", "content", "You are a professional nutritionist."),
                                Map.of("role", "user", "content", prompt)
                        ),
                        "temperature", 0.7
                ))
                .retrieve()
                .bodyToMono(GptResponse.class)
                .block();

        if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
            throw new RuntimeException("GPT response is empty.");
        }

        return response.getChoices().get(0).getMessage().getContent().trim();
    }

    private String buildDailyPrompt(GptDailyReportRequest dto) {
        return String.format("""
You are a professional nutritionist.

Based on the following nutrient intake for a single day, provide a short dietary feedback.
Use the Korean Dietary Reference Intakes (2020) according to the user's gender and age.

User:
- Gender: %s
- Age: %d

Intake:
- Carbs: %.1fg
- Protein: %.1fg
- Fat: %.1fg
- Sugar: %.1fg

Instructions:
- Write the feedback in Korean.
- Keep it short: 1 to 2 natural sentences.
- Mention if any nutrients are significantly lacking or excessive.
- Do not include numerical values in the response.
""",
                dto.getGender().equals("M") ? "Male" : "Female",
                dto.getAge(),
                dto.getCarbs(),
                dto.getProtein(),
                dto.getFat(),
                dto.getSugar()
        );
    }


}

