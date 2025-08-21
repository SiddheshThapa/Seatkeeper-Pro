package com.seatkeeper.repository;


import com.seatkeeper.model.Event;
import com.seatkeeper.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Collection;
import java.util.List;


public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByEvent(Event event);
    List<Reservation> findByEventId(Long eventId);
    List<Reservation> findByEventIdAndSeatKeyIn(Long eventId, Collection<String> seatKeys);
}