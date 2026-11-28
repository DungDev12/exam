package com.app.customerservice.common.exception;

import com.app.customerservice.common.dto.response.ApiResponse;
import com.app.customerservice.common.dto.response.ErrorDetail;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        log.warn("Validation error: {}",e.getMessage());
        List<ErrorDetail> errors = e.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> {
                    return ErrorDetail.builder()
                            .field(fieldError.getField())
                            .rejectedValue(fieldError.getRejectedValue())
                            .message(fieldError.getDefaultMessage())
                            .build();
                }).collect(Collectors.toList());

        ApiResponse<Void> response = ApiResponse.error(
                ErrorCode.VALIDATION_FAILED,
                errors
        );
        return ResponseEntity.badRequest().body(response);
    }
}
