package com.app.eventservice.service;

import com.app.eventservice.common.exception.AlreadyExitsException;
import com.app.eventservice.common.exception.NotFoundException;
import com.app.eventservice.dto.request.CreateEventRequest;
import com.app.eventservice.dto.response.EventResponse;
import com.app.eventservice.entity.Event;
import com.app.eventservice.mapper.EventMapper;
import com.app.eventservice.repository.EventRepository;
import com.app.eventservice.service.interfaces.IEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService implements IEventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    @Override
    public EventResponse createEvent(CreateEventRequest createEventRequest) {
        if(this.exitsByName(createEventRequest.eventName())){
            throw new AlreadyExitsException("Tên sự kiện đã có người đăng ký");
        }
        Event event = eventMapper.toEntity(createEventRequest);

        return eventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EventResponse getEventById(Long id) {
        return eventMapper.toResponse(eventRepository.findById(id)
                .orElseThrow(()-> new NotFoundException("Không tìm thấy sự kiện")));
    }

    private boolean exitsByName(String eventName) {
        return eventRepository.existsByEventName(eventName);
    }
}
