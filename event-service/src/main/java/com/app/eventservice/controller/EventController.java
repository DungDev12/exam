package com.app.eventservice.controller;

import com.app.eventservice.common.dto.response.ApiResponse;
import com.app.eventservice.dto.request.CreateEventRequest;
import com.app.eventservice.dto.response.EventResponse;
import com.app.eventservice.service.EventService;
import com.sun.jdi.request.EventRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @PostMapping
    public ResponseEntity<ApiResponse<EventResponse>> createEvent(@Valid @RequestBody CreateEventRequest eventRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success(eventService.createEvent(eventRequest), "Đăng ký thành công", HttpStatus.CREATED));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EventResponse>>> getAllEvents() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(eventService.getAllEvents(), "Lấy dữ liệu thành công", HttpStatus.OK));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EventResponse>> getEventById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success(eventService.getEventById(id), "Lấy dữ liệu thành công", HttpStatus.OK));
    }
}