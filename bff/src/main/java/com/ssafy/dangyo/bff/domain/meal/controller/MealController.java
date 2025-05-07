package com.ssafy.dangyo.bff.domain.meal.controller;

import com.ssafy.dangyo.bff.domain.meal.dto.*;
import com.ssafy.dangyo.bff.domain.meal.service.MealService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;


@Tag(name = "식단 등록 API", description = "수기 및 이미지 기반 식단 등록 기능")
@RestController
@RequestMapping("/api/v1/meals")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    // 이미지 기반 음식명 추출
    @Operation(summary = "이미지 기반 식단 분석 (음식명 추출)")
    @PostMapping("/image")
    public ResponseEntity<List<String>> analyzeImage(@RequestBody ImageAnalyzeRequest request) {
        List<String> foodNames = mealService.analyzeImage(request.getBase64Images());
        return ResponseEntity.ok(foodNames);
    }

    // 이미지 기반 최종 식단 등록
    @Operation(summary = "이미지 기반 최종 식단 등록")
    @PostMapping("/image/register")
    public ResponseEntity<MealRegisterResponse> registerImage(@RequestBody ImageRegisterRequest request) {
        MealRegisterResponse response = mealService.registerImage(request);
        return ResponseEntity.ok(response);
    }

    // 수기 입력 기반 식단 등록
    @Operation(summary = "수기 입력 기반 식단 등록")
    @PostMapping("/manual")
    public ResponseEntity<MealRegisterResponse> registerManual(@RequestBody ManualRegisterRequest request) {
        MealRegisterResponse response = mealService.registerManual(request);
        return ResponseEntity.ok(response);
    }
}
