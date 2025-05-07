package com.dangyo.gpt.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GptNutritionRequestDto {
    private String model;
    private List<Message> messages;

    public GptNutritionRequestDto(String joinedFoods) {
        this.model = "gpt-4o";
        this.messages = List.of(
                new Message("system", "You are a nutrition analysis assistant."),
                new Message("user",
                        "You must analyze all of the following Korean food items based on FatSecret data. " +
                                "For each item, return exactly the following seven nutritional values as numeric values: " +
                                "Calories (kcal), Carbohydrates (g), Net Carbohydrates (g), Dietary Fiber (g), Sugar(g), Protein (g), Fat (g). " +
                                "Respond only in Korean using strict JSON format with the original Korean food names as keys. " +
                                "Do not omit any field or food. Include all items. Output must contain all six values per item. " +
                                joinedFoods
                )
        );
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Message {
        private String role;
        private String content;
    }
}

