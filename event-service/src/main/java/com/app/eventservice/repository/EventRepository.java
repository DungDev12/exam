package com.app.eventservice.repository;

import com.app.eventservice.dto.response.EventResponse;
import com.app.eventservice.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {
    boolean existsByEventName(String eventName);

}
