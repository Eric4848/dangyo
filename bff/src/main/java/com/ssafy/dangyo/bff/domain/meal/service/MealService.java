package com.ssafy.dangyo.bff.domain.meal.service;

import com.ssafy.dangyo.bff.domain.meal.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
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
    private final WebClient foodWebClient; //food DB에 음식 정보 저장하는 요청을 보낼 WebClient
    private final WebClient mealWebClient; //meal DB에 저장하는 요청을 보낼 WebClient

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
        return ""; // 실패 시 빈 문자열
    }





    // [2] 이미지 기반 식단 등록
    public MealRegisterResponse registerImage(ImageRegisterRequest request) {
        // [1] gpt-service에 영양 분석 요청
        List<Map<String, Object>> nutritionList = gptWebClient.post()
                .uri("/api/v1/gpt/analyze-nutrition")
                .bodyValue(request.getFoods())
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {})
                .block();

        // [2] 응답 구조
        MealRegisterResponse response = toResponse(
                request.getMealTime(),
                request.getMealIndex(),
                request.getMemo(),
                nutritionList
        );

        // [3] meal-service로 등록 요청 전송
        Map<String, Object> payload = new HashMap<>();
        payload.put("userId", 1); // ★ JWT 토큰 기반 처리 예정
        payload.put("mealTime", request.getMealTime());
        payload.put("mealIndex", request.getMealIndex());
        payload.put("memo", request.getMemo());
        payload.put("foods", response.getFoods());
        payload.put("base64Images", request.getBase64Images());

        mealWebClient.post()
                .uri("/meals/register")
                .bodyValue(payload)
                .retrieve()
                .bodyToMono(Void.class)
                .doOnNext(res -> System.out.println("meal 응답 = " + res))
                .doOnError(err -> System.err.println("meal 에러 = " + err.getMessage()))
                .block();

        return response;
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