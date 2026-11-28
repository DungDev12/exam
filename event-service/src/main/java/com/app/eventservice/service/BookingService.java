package com.app.eventservice.service;

import com.app.eventservice.entity.Booking;
import com.app.eventservice.mapper.BookingRepository;
import com.app.eventservice.repository.EventRepository;
import com.app.eventservice.service.interfaces.IBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingService implements IBookingService {

    private final EventRepository eventRepository;
    private final BookingRepository bookingRepository;

    @Override
    public Booking booking() {
        return null;
    }
}
