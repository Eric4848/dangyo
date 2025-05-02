package com.dangyo.gpt.service;

import com.dangyo.gpt.dto.GptImageRequestDto;
import com.dangyo.gpt.dto.GptNutritionRequestDto;
import com.dangyo.gpt.dto.GptResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GptService {

    private final WebClient gptWebClient;

    public String analyzeImage(String base64Image) {
        System.out.println("🟡 [1] analyzeImage() 호출됨");

        // base64 길이 체크
        if (base64Image == null || base64Image.length() < 30) {
            System.out.println("[!] base64 이미지가 너무 짧거나 비어 있음");
            return "[]";
        }

        System.out.println("[2] Base64 prefix: " + base64Image.substring(0, 30));

        // DTO 생성
        GptImageRequestDto request = new GptImageRequestDto(base64Image);
        System.out.println("[3] GptRequestDto 생성 완료");

        // WebClient 구성 확인
        if (gptWebClient == null) {
            System.out.println("[!] gptWebClient 가 null 상태임");
            return "[]";
        }

        System.out.println("[4] GPT WebClient 요청 전송 시작");

        // 요청 전송 및 응답 수신
        GptResponseDto response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponseDto.class)
                .doOnNext(res -> System.out.println("📥 [5] GPT 응답 수신 완료: " + res))
                .block();

        // 응답 널 체크
        if (response == null) {
            System.out.println("[!] GPT 응답이 null임");
            return "[]";
        }

        if (response.getChoices() == null || response.getChoices().isEmpty()) {
            System.out.println("[!] choices 가 null 또는 비어 있음");
            return "[]";
        }

        // 응답 문자열 파싱
        String raw = response.getChoices().get(0).getMessage().getContent();
        System.out.println("[6] GPT 응답 원문: " + raw);

        return raw;
    }


    public String analyzeNutrition(List<String> foods) {
        System.out.println("🟡 [1] analyzeNutrition() 호출됨");

        if (foods == null || foods.isEmpty()) {
            System.out.println("[!] 음식명이 비어 있음");
            return "{}";
        }

        String joinedFoods = String.join(", ", foods);
        GptNutritionRequestDto request = new GptNutritionRequestDto(joinedFoods);

        GptResponseDto response = gptWebClient.post()
                .uri("/chat/completions")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GptResponseDto.class)
                .block();

        if (response == null || response.getChoices() == null || response.getChoices().isEmpty()) {
            return "{}";
        }

        String raw = response.getChoices().get(0).getMessage().getContent();
        System.out.println("[2] 영양성분 GPT 응답: " + raw);
        return raw;
    }



}
