package com.ssafy.dangyo.common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
	// Common
	BAD_REQUEST(HttpStatus.BAD_REQUEST,      "COMMON-001", "유효하지 않은 요청입니다."),
	INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "COMMON-002", "잘못된 입력값입니다."),
	METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "COMMON-003", "지원하지 않는 메서드입니다."),
	UNAUTHORIZED(HttpStatus.UNAUTHORIZED,    "COMMON-004", "인증 정보가 없습니다."),
	FORBIDDEN(HttpStatus.FORBIDDEN,          "COMMON-005", "권한이 없습니다."),
	NOT_FOUND(HttpStatus.NOT_FOUND,          "COMMON-006", "요청한 리소스를 찾을 수 없습니다."),
	INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "COMMON-999", "서버 내부 오류입니다.");

	private final HttpStatus httpStatus;
	private final String code;
	private final String message;

	ErrorCode(HttpStatus status, String code, String message) {
		this.httpStatus = status;
		this.code       = code;
		this.message    = message;
	}
}
