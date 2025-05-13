package com.ssafy.dangyo.bff.domain.report.dto;

import lombok.Data;

@Data
public class UserInfoResponse {
    private String gender;      // "M" or "F"
    private String birthDate;   // "yyyy-MM-dd"
}
