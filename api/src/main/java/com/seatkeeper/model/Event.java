package com.seatkeeper.model;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "events")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Event {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String venue;

    @Column(name = "rows_count") // avoid MySQL keyword ROWS
    private int rows;

    @Column(name = "cols_count") // also rename cols to be consistent
    private int cols;
}
