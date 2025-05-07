package com.ssafy.dangyo.bff.domain.meal.service;

import com.ssafy.dangyo.bff.domain.meal.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MealService {

    private final WebClient gptWebClient;
    private final WebClient foodWebClient;

    // [1] 이미지 기반 음식명 추출
    public List<String> analyzeImage(List<String> base64Images) {
        for (String base64 : base64Images) {
            try {
                return gptWebClient.post()
                        .uri("/api/v1/gpt/analyze-image")
                        .bodyValue(Map.of("image", base64))
                        .retrieve()
                        .bodyToMono(new ParameterizedTypeReference<List<String>>() {})
                        .block();
            } catch (Exception ignored) {}
        }
        return Collections.emptyList();
    }

    // [2] 이미지 기반 식단 등록
    public MealRegisterResponse registerImage(ImageRegisterRequest request) {
        List<Map<String, Object>> nutritionList = gptWebClient.post()
                .uri("/api/v1/gpt/analyze-nutrition")
                .bodyValue(request.getFoods())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {})
                .block();

        return toResponse(request.getMealTime(), request.getMealIndex(), request.getMemo(), nutritionList);
    }

    // [3] 수기 입력 기반 등록
    public MealRegisterResponse registerManual(ManualRegisterRequest request) {
        List<Map<String, Object>> nutritionList = gptWebClient.post()
                .uri("/api/v1/gpt/analyze-nutrition")
                .bodyValue(request.getFoods())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {})
                .block();

        return toResponse(request.getMealTime(), request.getMealIndex(), request.getMemo(), nutritionList);
    }

    private MealRegisterResponse toResponse(String mealTime, Integer mealIndex, String memo, List<Map<String, Object>> nutritionList) {
        MealRegisterResponse response = new MealRegisterResponse();
        response.setMealTime(mealTime);
        response.setMealIndex(mealIndex);
        response.setMemo(memo);

        List<MealRegisterResponse.FoodNutritionDto> foods = new ArrayList<>();
        for (Map.Entry<String, Object> entry : nutritionList.get(0).entrySet()) {
            Map<String, Object> nutrient = (Map<String, Object>) entry.getValue();

            MealRegisterResponse.FoodNutritionDto dto = new MealRegisterResponse.FoodNutritionDto();
            dto.setName(entry.getKey());
            dto.setAmount(getFloat(nutrient.get("amount")));
            dto.setCalories(getFloat(nutrient.get("calories")));
            dto.setCarbohydrates(getFloat(nutrient.get("carbohydrates")));
            dto.setNetCarbohydrates(getFloat(nutrient.get("netCarbohydrates")));
            dto.setDietaryFiber(getFloat(nutrient.get("dietaryFiber")));
            dto.setSugar(getFloat(nutrient.get("sugar")));
            dto.setProtein(getFloat(nutrient.get("protein")));
            dto.setFat(getFloat(nutrient.get("fat")));

            foods.add(dto);
        }

        response.setFoods(foods);
        return response;
    }

    private Float getFloat(Object value) {
        if (value instanceof Number) return ((Number) value).floatValue();
        if (value instanceof String) return Float.parseFloat((String) value);
        return 0f;
    }
}
