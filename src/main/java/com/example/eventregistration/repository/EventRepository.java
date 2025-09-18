package com.example.eventregistration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eventregistration.model.Event;

public interface EventRepository extends JpaRepository<Event, Long> {}
