package com.app.eventservice.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "Dữ liệu không hợp lệ"),
    NOTFOUND(HttpStatus.BAD_REQUEST, "Không tìm thấy dữ liệu"),
    ALREADY_EXITS(HttpStatus.CONFLICT,"Dữ liệu bị trùng");
    private final HttpStatus httpStatus;
    private final String defaultMessage;
}
