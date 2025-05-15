package com.ssafy.dangyo.report.domain.glucose.dto.response;

import lombok.Builder;

@Builder
public record CPFResponseDto(
	Integer calories,
	Float carbohydrate,
	Float protein,
	Float fat,
	Float sugar
) {
}

