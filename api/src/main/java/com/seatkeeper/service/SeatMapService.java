package com.seatkeeper.service;


import com.seatkeeper.model.Event;
import com.seatkeeper.repository.ReservationRepository;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


import java.util.*;


@Service
public class SeatMapService {
    private final ReservationRepository reservations;
    private final StringRedisTemplate redis;


    public SeatMapService(ReservationRepository reservations, StringRedisTemplate redis) {
        this.reservations = reservations; this.redis = redis;
    }


    public Map<String, String> mapFor(Event event) {
        Map<String,String> map = new LinkedHashMap<>();
        for (int r = 1; r <= event.getRows(); r++) {
            for (int c = 1; c <= event.getCols(); c++) {
                String key = "R" + r + "-C" + c;
                map.put(key, "AVAILABLE");
            }
        }
        reservations.findByEvent(event).forEach(res -> map.put(res.getSeatKey(), "BOOKED"));


// Redis holds are individual keys: hold:{eventId}:{seatKey}
        String prefix = "hold:" + event.getId() + ":";
        map.replaceAll((k, v) -> Boolean.TRUE.equals(redis.hasKey(prefix + k)) && !"BOOKED".equals(v) ? "HELD" : v);
        return map;
    }
}