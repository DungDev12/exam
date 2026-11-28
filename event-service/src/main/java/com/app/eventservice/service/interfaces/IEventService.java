package com.app.eventservice.service.interfaces;

import com.app.eventservice.dto.request.CreateEventRequest;
import com.app.eventservice.dto.response.EventResponse;

import java.util.List;

public interface IEventService {

    EventResponse createEvent(CreateEventRequest createEventRequest);
    List<EventResponse> getAllEvents();
    EventResponse getEventById(Long id);
}
