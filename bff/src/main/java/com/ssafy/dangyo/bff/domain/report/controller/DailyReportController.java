package com.ssafy.dangyo.bff.domain.report.controller;

import com.ssafy.dangyo.bff.domain.report.dto.DailyReportResponse;
import com.ssafy.dangyo.bff.domain.report.service.DailyReportService;
// import com.ssafy.dangyo.bff.global.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class DailyReportController {

    private final DailyReportService dailyReportService;

    @GetMapping("/daily")
    public DailyReportResponse generateDailyReport(
            @RequestHeader("Authorization") String token,
            @RequestParam String date
    ) {
        // int userId = JwtUtil.parse(token).get("userId", Integer.class);
        int userId = 1;
        return dailyReportService.generateReport(userId, date);
    }
}
