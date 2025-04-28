package com.ssafy.dangyo.common.exception;

import jakarta.validation.ConstraintViolationException;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.BindException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// 1) 비즈니스(CommonException)
	@ExceptionHandler(CommonException.class)
	public ResponseEntity<ErrorResponseDto> handleCommon(CommonException ex) {
		return ErrorResponseDto.of(ex.getErrorCode());
	}

	// 2) @Valid, @RequestBody 바인딩 오류
	@ExceptionHandler({ MethodArgumentNotValidException.class, BindException.class })
	public ResponseEntity<ErrorResponseDto> handleValidation(Exception ex) {
		return ErrorResponseDto.of(ErrorCode.INVALID_INPUT_VALUE);
	}

	// 3) RequestParam 누락
	@ExceptionHandler(MissingServletRequestParameterException.class)
	public ResponseEntity<ErrorResponseDto> handleMissingParam(
		MissingServletRequestParameterException ex) {
		return ErrorResponseDto.of(ErrorCode.BAD_REQUEST);
	}

	// 4) JSON 파싱 오류
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<ErrorResponseDto> handleNotReadable(HttpMessageNotReadableException ex) {
		return ErrorResponseDto.of(ErrorCode.BAD_REQUEST);
	}

	// 5) ConstraintViolation (서비스 레벨 검증)
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<ErrorResponseDto> handleConstraintViolation(
		ConstraintViolationException ex) {
		return ErrorResponseDto.of(ErrorCode.INVALID_INPUT_VALUE);
	}

	// 6) HTTP 메서드 오류
	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	public ResponseEntity<ErrorResponseDto> handleMethodNotAllowed(
		HttpRequestMethodNotSupportedException ex) {
		return ErrorResponseDto.of(ErrorCode.METHOD_NOT_ALLOWED);
	}

	// 7) 인증 실패 (401)
	@ExceptionHandler(AuthenticationException.class)
	public ResponseEntity<ErrorResponseDto> handleAuthentication(AuthenticationException ex) {
		return ErrorResponseDto.of(ErrorCode.UNAUTHORIZED);
	}

	// 8) 권한 부족 (403)
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ErrorResponseDto> handleAccessDenied(AccessDeniedException ex) {
		return ErrorResponseDto.of(ErrorCode.FORBIDDEN);
	}

	// 9) 리소스 없음 (404)
	@ExceptionHandler(NoHandlerFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleNotFound(NoHandlerFoundException ex) {
		return ErrorResponseDto.of(ErrorCode.NOT_FOUND);
	}

	// 10) 그 외 예외 (500)
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDto> handleAll(Exception ex) {
		ex.printStackTrace();
		return ErrorResponseDto.of(ErrorCode.INTERNAL_SERVER_ERROR);
	}
}
