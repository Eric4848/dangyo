package com.ssafy.dangyo.bff.global.jwt;

import lombok.Data;

@Data
public class TokenInfoResponse {
    private Integer userId;
    private String role;
}
