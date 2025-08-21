package com.seatkeeper.controller;


import com.seatkeeper.dto.ApiResponse;
import com.seatkeeper.dto.CreateEventRequest;
import com.seatkeeper.model.Event;
import com.seatkeeper.service.EventService;
import com.seatkeeper.service.SeatMapService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.Map;


@RestController
@RequestMapping("/api/events")
@Tag(name = "Events")
public class EventController {
    private final EventService events; private final SeatMapService maps;
    public EventController(EventService events, SeatMapService maps) { this.events = events; this.maps = maps; }


    @PostMapping
    @Operation(summary = "Create event")
    public ApiResponse<Event> create(@Valid @RequestBody CreateEventRequest req) {
        return new ApiResponse<>(true, events.create(req), "OK");
    }


    @GetMapping("/map/{eventId}")
    @Operation(summary = "Get seat map: AVAILABLE/HELD/BOOKED")
    public ApiResponse<Map<String,String>> map(@PathVariable Long eventId) {
        Event e = events.get(eventId);
        return new ApiResponse<>(true, maps.mapFor(e), "OK");
    }
}