package com.ssafy.dangyo.report.service;

import com.ssafy.dangyo.report.dto.DailyReportResponse;
import com.ssafy.dangyo.report.dto.ReportRegisterRequest;
import com.ssafy.dangyo.report.entity.Report;
import com.ssafy.dangyo.report.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final ReportRepository reportRepository;

    public void saveReport(DailyReportResponse dto) {
        Report report = Report.builder()
                .userId(dto.getUserId())
                .date(dto.getDate())
                .carbs(dto.getCarbs())
                .protein(dto.getProtein())
                .fat(dto.getFat())
                .sugar(dto.getSugar())
                .summary(dto.getSummary())
                .createdAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
                .build();

        reportRepository.save(report);
    }
}