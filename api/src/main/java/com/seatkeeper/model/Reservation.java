package com.seatkeeper.model;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "reservations", uniqueConstraints = @UniqueConstraint(columnNames = {"event_id", "seat_key"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Reservation {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(optional = false)
    @JoinColumn(name = "event_id")
    private Event event;


    @Column(name = "seat_key", nullable = false)
    private String seatKey; // e.g., R3-C5


    @Column(name = "user_id", nullable = false)
    private String userId;


    @Version
    private Long version; // optimistic locking
}