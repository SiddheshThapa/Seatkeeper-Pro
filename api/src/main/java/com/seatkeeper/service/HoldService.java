package com.seatkeeper.service;


import com.seatkeeper.model.Event;
import com.seatkeeper.repository.ReservationRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


import java.time.Duration;
import java.util.List;


@Service
public class HoldService {
    private final StringRedisTemplate redis;
    private final ReservationRepository reservations;
    @Value("${app.holds.ttl-seconds}")
    private int ttl;


    public HoldService(StringRedisTemplate redis, ReservationRepository reservations) {
        this.redis = redis; this.reservations = reservations;
    }


    public void hold(Event event, List<String> seats, String userId) {
// simple atomic: only set a key if not exists; each key has TTL.
// If any seat is already booked or held, we skip that seat (idempotent-ish for demo).
        for (String s : seats) {
            boolean booked = !reservations.findByEventIdAndSeatKeyIn(event.getId(), List.of(s)).isEmpty();
            if (booked) continue;
            String key = "hold:" + event.getId() + ":" + s;
            Boolean ok = redis.opsForValue().setIfAbsent(key, userId, Duration.ofSeconds(ttl));
// ok == null or false means already held -> ignore
        }
    }


    public boolean isHeldByUser(Long eventId, String seatKey, String userId) {
        String key = "hold:" + eventId + ":" + seatKey;
        String val = redis.opsForValue().get(key);
        return userId.equals(val);
    }
}