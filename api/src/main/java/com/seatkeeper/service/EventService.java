package com.seatkeeper.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.seatkeeper.dto.CreateEventRequest;
import com.seatkeeper.model.Event;
import com.seatkeeper.repository.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class EventService {
    private final EventRepository repo;
    public EventService(EventRepository repo) { this.repo = repo; }


    @Transactional
    public Event create(CreateEventRequest req) {
        Event e = Event.builder()
                .name(req.getName()).venue(req.getVenue())
                .rows(req.getRows()).cols(req.getCols())
                .build();
        return repo.save(e);
    }


    public Event get(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Event not found"));
    }

}