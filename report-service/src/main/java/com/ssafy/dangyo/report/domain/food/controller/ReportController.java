package com.ssafy.dangyo.report.domain.food.controller;

import com.ssafy.dangyo.report.domain.food.dto.DailyReportResponse;
import com.ssafy.dangyo.report.domain.food.dto.ReportRegisterRequest;
import com.ssafy.dangyo.report.domain.food.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;
    @PostMapping
    @Operation(summary = "하루 식단 보고 저장", description = "분석된 식단 결과와 GPT 피드백을 report DB에 저장합니다.")
    public void saveReport(@RequestBody DailyReportResponse dto) {
        reportService.saveReport(dto);
    }
}

