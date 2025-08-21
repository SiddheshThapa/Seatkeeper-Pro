package com.seatkeeper.controller;


import com.seatkeeper.dto.*;
import com.seatkeeper.model.Event;
import com.seatkeeper.repository.ReservationRepository;
import com.seatkeeper.service.*;
import com.seatkeeper.service.algo.SeatAllocator;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;


import java.util.*;


@RestController
@RequestMapping("/api/reservations")
@Tag(name = "Reservations")
public class ReservationController {
    private final EventService events; private final HoldService holds; private final ReservationService confirm;
    private final ReservationRepository reservations; private final SeatMapService maps;


    public ReservationController(EventService events, HoldService holds, ReservationService confirm,
                                 ReservationRepository reservations, SeatMapService maps) {
        this.events = events; this.holds = holds; this.confirm = confirm; this.reservations = reservations; this.maps = maps;
    }


    @PostMapping("/hold/{eventId}")
    @Operation(summary = "Hold seats (TTL) using Redis")
    public ApiResponse<String> hold(@PathVariable Long eventId, @Valid @RequestBody HoldRequest req, Authentication auth) {
        String user = auth != null ? auth.getName() : "anon";
        Event e = events.get(eventId);
        holds.hold(e, req.getSeats(), user);
        return new ApiResponse<>(true, "OK", "held if available");
    }


    @PostMapping("/confirm/{eventId}")
    @Operation(summary = "Confirm seats → MySQL unique(event,seat) prevents oversell; emits RabbitMQ event")
    public ApiResponse<String> confirm(@PathVariable Long eventId, @Valid @RequestBody ConfirmRequest req, Authentication auth) {
        String user = auth != null ? auth.getName() : "anon";
        Event e = events.get(eventId);
        confirm.confirm(e, req.getSeats(), user);
        return new ApiResponse<>(true, "OK", "confirmed if free");
    }


    @GetMapping("/suggest/{eventId}")
    @Operation(summary = "Suggest contiguous block near center (DSA in the app)")
    public ApiResponse<List<String>> suggest(@PathVariable Long eventId, @RequestParam int count) {
        Event e = events.get(eventId);
        java.util.Map<String, String> map = maps.mapFor(e);
        Set<String> bad = new HashSet<>();
        map.forEach((k,v) -> { if (!"AVAILABLE".equals(v)) bad.add(k); });
        List<String> block = SeatAllocator.suggest(e.getRows(), e.getCols(), bad, count);
        return new ApiResponse<>(true, block, "OK");
    }
}