package com.app.customerservice.dto.request;

import java.util.UUID;

public record BookingRequest(
        UUID customer,
        Long eventId,
        Interg
) {
}
