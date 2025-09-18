package com.example.eventregistration.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.eventregistration.repository.EventRepository;
import com.example.eventregistration.model.Event;
import java.util.List;

@Service
public class EventService {
    @Autowired private EventRepository eventRepo;

    public Event create(Event e) { return eventRepo.save(e); }
    public Event update(Long id, Event e) {
        Event ex = eventRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        ex.setName(e.getName()); ex.setDateTime(e.getDateTime());
        ex.setLocation(e.getLocation()); ex.setRegistrationDetails(e.getRegistrationDetails());
        return eventRepo.save(ex);
    }
    public Event get(Long id) { return eventRepo.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }
    public List<Event> list() { return eventRepo.findAll(); }
    public void delete(Long id) { eventRepo.deleteById(id); }
}
