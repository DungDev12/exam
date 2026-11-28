package com.app.eventservice.common.exception;

import com.app.eventservice.common.dto.response.ApiResponse;
import com.app.eventservice.common.dto.response.ErrorDetail;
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

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFoundException(NotFoundException e){
        ApiResponse<Void> response = ApiResponse.error(ErrorCode.NOTFOUND,e.getMessage().toString());
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(AlreadyExitsException.class)
    public ResponseEntity<ApiResponse<?>> handleAlreadyExitsException(AlreadyExitsException e){
        ApiResponse<Void> response = ApiResponse.error(ErrorCode.ALREADY_EXITS,e.getMessage().toString());
        return ResponseEntity.badRequest().body(response);
    }
}
