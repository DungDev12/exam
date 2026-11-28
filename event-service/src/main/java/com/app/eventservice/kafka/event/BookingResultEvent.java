package com.app.eventservice.kafka.event;

import java.util.UUID;

public record BookingResultEvent(
        UUID customerUuid,
        Long eventId,
        UUID bookingUuid,
        Integer ticketPrice
) {
}
