package com.app.customerservice.kafka.event;

import java.util.UUID;

public record  BookingRequestedEvent (
    UUID customerUuid,
    Long eventId,
    Integer ticketPrice
){

}
