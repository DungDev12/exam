package com.app.eventservice.common.dto.response;

import com.app.eventservice.common.exception.ErrorCode;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class ApiResponse<T>{
    private int status;
    private String message;
    private T data;
    private List<ErrorDetail> errors;

    public static <T> ApiResponse<T> error(ErrorCode errorCode, List<ErrorDetail> errors){
        return ApiResponse.<T>builder()
                .status(errorCode.getHttpStatus().value())
                .message(errorCode.getDefaultMessage())
                .errors(errors)
                .build();
    }
    public static <T> ApiResponse<T> error(ErrorCode errorCode, String message){
        String result = message.isEmpty() ? errorCode.getDefaultMessage():  message;
        return ApiResponse.<T>builder()
                .status(errorCode.getHttpStatus().value())
                .message(result)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message, HttpStatus httpStatus){
         return ApiResponse.<T>builder()
                .status(httpStatus.value())
                .message(message)
                 .data(data)
                .build();
    }
}
