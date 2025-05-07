package com.ssafy.dangyo.bff.domain.meal.dto;

import lombok.Data;

@Data
public class NutritionGoalResponse {

    private Float calories;
    private Float carbohydrates;
    private Float netCarbohydrates;
    private Float dietaryFiber;
    private Float sugar;
    private Float protein;
    private Float fat;
}
