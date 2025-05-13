package com.ssafy.report.common.exception;

import com.ssafy.report.common.error.ErrorCode;

public class TemplateException extends BusinessException {
	public TemplateException(ErrorCode errorCode) {
		super(errorCode);
	}
}