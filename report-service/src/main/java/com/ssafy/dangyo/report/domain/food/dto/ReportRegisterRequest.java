package com.ssafy.dangyo.report.domain.food.dto;

import lombok.Data;

@Data
public class ReportRegisterRequest {
    private String foodName;
    private Float amount;
    private Float calories;
    private Float carbs;
    private Float netCarbs;
    private Float dietaryFiber;
    private Float sugar;
    private Float protein;
    private Float fat;
}
