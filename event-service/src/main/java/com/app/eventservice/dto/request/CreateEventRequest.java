package com.app.eventservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateEventRequest(
        @NotBlank(message = "Tên sự kiện không được để trống")
        String eventName,

        String description,

        @NotBlank(message = "Địa điểm không được để trống")
        String address,

        @Min(value = 0, message = "Ghế không thể bằng hoặc thấp hơn 0")
        Integer availableSeats
) {
}
