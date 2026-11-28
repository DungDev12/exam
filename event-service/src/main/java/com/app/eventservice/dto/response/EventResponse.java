package com.app.eventservice.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EventResponse(
        Long eventId,
        String eventName,
        String description,
        String address,
        Integer availableSeats,
        Integer ticketPrice
) {
}
