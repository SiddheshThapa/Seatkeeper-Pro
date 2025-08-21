package com.seatkeeper.repository;


import com.seatkeeper.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EventRepository extends JpaRepository<Event, Long> { }