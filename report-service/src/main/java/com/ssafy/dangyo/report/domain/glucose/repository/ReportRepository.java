package com.ssafy.dangyo.report.domain.glucose.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ssafy.dangyo.report.domain.glucose.entitiy.Report;

public interface ReportRepository extends JpaRepository<Report, Integer> {

}
