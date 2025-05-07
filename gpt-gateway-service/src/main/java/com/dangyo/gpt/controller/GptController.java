package com.dangyo.gpt.controller;

import com.dangyo.gpt.service.GptService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Tag(name = "GPT 이미지 인식 API")
@RestController
@RequestMapping("/api/v1/gpt")
@RequiredArgsConstructor
public class GptController {

    private final GptService gptService;

    @Operation(summary = "이미지 → 음식명 분석", description = "이미지를 업로드하면 GPT-4o가 음식명을 분석하여 반환합니다.")
    @PostMapping(value = "/analyze-image", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String analyzeImage(@RequestPart List<MultipartFile> images) {
        for (MultipartFile image : images) {
            try {
                byte[] imageBytes = image.getBytes();
                String base64 = Base64.getEncoder().encodeToString(imageBytes);

                String result = gptService.analyzeImage(base64);
                if (result != null && !result.isBlank()) {
                    return result; // ★★★ 그대로 String 반환 ★★★
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "";
    }

    @PostMapping("/analyze-nutrition")
    public String analyzeNutrition(@RequestBody List<Map<String, Object>> foods) {
        List<String> foodDescriptions = foods.stream()
                .map(f -> f.get("name") + " " + f.get("amount") + "g")
                .map(Object::toString)
                .collect(Collectors.toList());

        return gptService.analyzeNutrition(foodDescriptions);
    }

}
