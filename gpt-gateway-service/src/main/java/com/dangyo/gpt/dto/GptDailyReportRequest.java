package com.dangyo.gpt.dto;

import lombok.Data;

@Data
public class GptDailyReportRequest {
    private float carbs;
    private float protein;
    private float fat;
    private float sugar;
    private String date;

    private String gender; // "M" or "F"
    private int age;
}