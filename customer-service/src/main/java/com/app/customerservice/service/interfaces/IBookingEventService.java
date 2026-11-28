package com.app.customerservice.service.interfaces;

import com.app.customerservice.dto.response.BookingResponse;
import com.app.customerservice.kafka.event.BookingRequestedEvent;

public interface IBookingEventService {

    BookingResponse bookingEvent(BookingRequestedEvent bookingRequest);
}
