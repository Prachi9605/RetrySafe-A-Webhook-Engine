
package com.retrysafe.backend.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.retrysafe.backend.entity.Event;
import com.retrysafe.backend.repository.EventRepository;
import com.retrysafe.backend.dto.EventRequest;

import java.util.List;

import tools.jackson.databind.ObjectMapper;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final ObjectMapper objectMapper;

    @Autowired
    public EventService(EventRepository eventRepository, ObjectMapper objectMapper) {
        this.eventRepository = eventRepository;
        this.objectMapper = objectMapper;
    }

    public Event createEvent(EventRequest request) throws Exception {

        Event event = new Event();

        event.setEventType(request.getEventType());
        event.setPayload(objectMapper.writeValueAsString(request.getPayload()));

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
}
