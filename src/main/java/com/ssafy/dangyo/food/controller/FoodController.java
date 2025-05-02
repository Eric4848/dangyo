package com.ssafy.dangyo.food.controller;

import com.ssafy.dangyo.food.dto.FoodRequestDto;
import com.ssafy.dangyo.food.dto.FoodResponseDto;
import com.ssafy.dangyo.food.service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/foods")
@RequiredArgsConstructor
public class FoodController {

    private final FoodService foodService;

    @PostMapping
    public ResponseEntity<FoodResponseDto> addFood(@RequestBody FoodRequestDto requestDto) {
        return ResponseEntity.ok(foodService.saveFood(requestDto));
    }
}