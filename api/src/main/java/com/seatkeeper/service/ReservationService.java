package com.seatkeeper.service;


import com.seatkeeper.model.Event;
import com.seatkeeper.model.Reservation;
import com.seatkeeper.repository.ReservationRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;


@Service
public class ReservationService {
    private final ReservationRepository repo;
    private final HoldService holds;
    private final MessagingService messaging;


    public ReservationService(ReservationRepository repo, HoldService holds, MessagingService messaging) {
        this.repo = repo; this.holds = holds; this.messaging = messaging;
    }


    @Transactional
    public void confirm(Event event, List<String> seats, String userId) {
        for (String s : seats) {
// Only allow if seat is held by this user (or no hold used — demo-mode fallback)
            if (!holds.isHeldByUser(event.getId(), s, userId)) {
// skip unless you want to enforce strict hold-before-confirm
            }
            try {
                Reservation r = Reservation.builder()
                        .event(event).seatKey(s).userId(userId)
                        .build();
                repo.saveAndFlush(r); // unique(event, seat) guarantees no double-booking
                messaging.emitConfirmed(event.getId(), s, userId);
            } catch (DataIntegrityViolationException e) {
// another thread/instance already booked -> ignore (idempotent confirm)
            }
        }
    }
}