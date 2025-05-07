package com.ssafy.dangyo.bff.domain.meal.dto;

import lombok.Data;

@Data
public class NutritionGoalRequest {

    private Float calories;           // 총 섭취 칼로리 목표
    private Float carbohydrates;      // 총 탄수화물
    private Float netCarbohydrates;   // 순탄수화물
    private Float dietaryFiber;       // 식이섬유
    private Float sugar;              // 당
    private Float protein;            // 단백질
    private Float fat;                // 지방
}
