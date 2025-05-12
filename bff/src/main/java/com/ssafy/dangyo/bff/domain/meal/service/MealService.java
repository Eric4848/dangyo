package com.ssafy.dangyo.bff.domain.meal.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.dangyo.bff.domain.food.dto.FoodRegisterRequest;
import com.ssafy.dangyo.bff.domain.meal.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.client.MultipartBodyBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MealService {

    private final WebClient gptWebClient;
    private final WebClient foodWebClient;
    private final WebClient mealWebClient;

    // [1] 이미지 기반 음식명 추출
    public String analyzeImage(MultipartFile[] images) {
        for (MultipartFile image : images) {
            try {
                MultipartBodyBuilder builder = new MultipartBodyBuilder();
                builder.part("images", image.getResource());

                String result = gptWebClient.post()
                        .uri("/api/v1/gpt/analyze-image")
                        .contentType(MediaType.MULTIPART_FORM_DATA)
                        .body(BodyInserters.fromMultipartData(builder.build()))
                        .retrieve()
                        .bodyToMono(String.class)
                        .block();

                if (result != null && !result.isBlank()) return result;

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    // [2] 이미지 기반 식단 등록
    public MealRegisterResponse registerImage(ImageRegisterRequest request) {
        String responseText = gptWebClient.post()
                .uri("/api/v1/gpt/analyze-nutrition")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request.getFoods())
                .retrieve()
                .bodyToMono(String.class)
                .block();

        Map<String, Map<String, Object>> nutritionMap;
        try {
            ObjectMapper mapper = new ObjectMapper();
            nutritionMap = mapper.readValue(responseText, new TypeReference<>() {}); // ✅ JSON Map 구조로 파싱
        } catch (Exception e) {
            throw new RuntimeException("GPT 응답 파싱 실패", e);
        }

        MealRegisterResponse response = toResponse(
                request.getMealTime(),
                request.getMealIndex(),
                request.getMemo(),
                nutritionMap
        );

        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", 1);
        payload.put("mealTime", request.getMealTime());
        payload.put("mealIndex", request.getMealIndex());
        payload.put("memo", request.getMemo());
        payload.put("foods", response.getFoods());
        payload.put("base64Images", request.getBase64Images());

        mealWebClient.post()
                .uri("/api/v1/meals/register")
                .bodyValue(payload)
                .retrieve()
                .bodyToMono(Void.class)
                .block();

        sendFoodsToFoodService(response.getFoods());

        return response;
    }

    public MealRegisterResponse registerManual(ManualRegisterRequest request) {
        String responseText = gptWebClient.post()
                .uri("/api/v1/gpt/analyze-nutrition")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request.getFoods())
                .retrieve()
                .bodyToMono(String.class)
                .block();

        Map<String, Map<String, Object>> nutritionMap;
        try {
            ObjectMapper mapper = new ObjectMapper();
            nutritionMap = mapper.readValue(responseText, new TypeReference<>() {}); // ✅ Map 구조로 파싱
        } catch (Exception e) {
            throw new RuntimeException("GPT 응답 파싱 실패", e);
        }

        MealRegisterResponse response = toResponse(
                request.getMealTime(),
                request.getMealIndex(),
                request.getMemo(),
                nutritionMap
        );

        sendFoodsToFoodService(response.getFoods());
        return response;
    }

    // [4] 음식 정보 저장 요청
    private void sendFoodsToFoodService(List<MealRegisterResponse.FoodNutritionDto> foods) {
        List<FoodRegisterRequest> foodPayload = foods.stream().map(food -> {
            FoodRegisterRequest req = new FoodRegisterRequest();
            req.setFoodName(food.getName());
            req.setAmount(food.getAmount());
            req.setCalories(food.getCalories());
            req.setCarbohydrates(food.getCarbs());
            req.setNetCarbohydrates(food.getNetCarbs());
            req.setDietaryFiber(food.getDietaryFiber());
            req.setSugar(food.getSugar());
            req.setProtein(food.getProtein());
            req.setFat(food.getFat());
            return req;
        }).toList();

        foodWebClient.post()
                .uri("/api/v1/foods/register")
                .bodyValue(foodPayload)
                .retrieve()
                .bodyToMono(Void.class)
                .doOnError(err -> System.err.println("food-service 에러: " + err.getMessage()))
                .block();
    }

    // [5] 응답 변환
    private MealRegisterResponse toResponse(String mealTime, Integer mealIndex, String memo, Map<String, Map<String, Object>> nutritionMap) {
        MealRegisterResponse response = new MealRegisterResponse();
        response.setMealTime(mealTime);
        response.setMealIndex(mealIndex);
        response.setMemo(memo);

        List<MealRegisterResponse.FoodNutritionDto> foods = new ArrayList<>();
        for (Map.Entry<String, Map<String, Object>> entry : nutritionMap.entrySet()) {
            String name = entry.getKey();
            Map<String, Object> data = entry.getValue();

            MealRegisterResponse.FoodNutritionDto dto = new MealRegisterResponse.FoodNutritionDto();
            dto.setName(name);
            dto.setAmount(getFloat(data.get("amount")));
            dto.setCalories(getFloat(data.get("calories")));
            dto.setCarbs(getFloat(data.get("carbs")));
            dto.setNetCarbs(getFloat(data.get("netCarbs")));
            dto.setDietaryFiber(getFloat(data.get("dietaryFiber")));
            dto.setSugar(getFloat(data.get("sugar")));
            dto.setProtein(getFloat(data.get("protein")));
            dto.setFat(getFloat(data.get("fat")));

            foods.add(dto);
        }

        response.setFoods(foods);
        return response;
    }


    // [6] Float 변환
    private Float getFloat(Object value) {
        if (value instanceof Number) return ((Number) value).floatValue();
        if (value instanceof String) return Float.parseFloat((String) value);
        return 0f;
    }
}
