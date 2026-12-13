
package com.retrysafe.backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

import jakarta.validation.Valid;

import com.retrysafe.backend.service.EventService;
import com.retrysafe.backend.dto.EventRequest;
import com.retrysafe.backend.entity.Event;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // POST API - Create a new event
    @PostMapping
    public ResponseEntity<Event> createEvent(
            @Valid @RequestBody EventRequest request) throws Exception {

        Event event = eventService.createEvent(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(event);
    }

    // GET API - Retrieve all events
    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {

        List<Event> events = eventService.getAllEvents();

        return ResponseEntity.ok(events);
    }
}
