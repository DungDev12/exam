package com.app.customerservice.service;

import com.app.customerservice.dto.request.BookingRequest;
import com.app.customerservice.dto.response.BookingResponse;
import com.app.customerservice.kafka.event.BookingRequestProducer;
import com.app.customerservice.kafka.event.BookingRequestedEvent;
import com.app.customerservice.repository.CustomerRepository;
import com.app.customerservice.service.interfaces.IBookingEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class BookingEventService implements IBookingEventService {

    private final CustomerRepository customerRepository;
    private final BookingRequestProducer  bookingRequestProducer;

    @Override
    public BookingResponse bookingEvent(BookingRequestedEvent bookingRequest) {
        CompletableFuture i = bookingRequestProducer.publish(bookingRequest);
        return null;
    }
}
