package com.ssafy.dangyo.bff.domain.meal.dto;

import lombok.Data;

@Data
public class MealGoalUpdateRequest {
    private Float goalCalories;
    private Float goalCarbs;
    private Float goalProtein;
    private Float goalFat;
    private Float goalSugar;
    private String createdAt;
}
