package com.ssafy.dangyo.report.domain.food.repository;

import com.ssafy.dangyo.report.domain.food.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Integer> {
}
