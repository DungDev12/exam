package com.app.eventservice.mapper;

import com.app.eventservice.dto.request.CreateEventRequest;
import com.app.eventservice.dto.response.EventResponse;
import com.app.eventservice.entity.Event;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EventMapper {

    Event toEntity(CreateEventRequest createEventRequest);
    @Mapping(source = "id", target = "eventId")
    EventResponse toResponse(Event event);
}
