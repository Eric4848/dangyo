package com.ssafy.dangyo.report.repository;

import com.ssafy.dangyo.report.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReportRepository extends JpaRepository<Report, Integer> {
}
