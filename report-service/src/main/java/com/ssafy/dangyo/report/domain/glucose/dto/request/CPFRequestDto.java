package com.ssafy.dangyo.report.domain.glucose.dto.request;

public record CPFRequestDto(
	Integer calories,
	Float carbohydrate,
	Float protein,
	Float fat,
	Float sugar
) {
}

