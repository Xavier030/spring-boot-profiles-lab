package com.eventhub.service;

import com.eventhub.model.Event;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * In-memory implementation of EventService.
 * Stores events in a list instead of a database.
 */
@Service
public class EventServiceImpl implements EventService {

    private final List<Event> events = new ArrayList<>();
    private long nextId = 1;

    @Override
    public List<Event> findAll() {
        return events;
    }

    @Override
    public Optional<Event> findById(Long id) {
        return events.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    @Override
    public Event create(Event event) {
        event.setId(nextId++);
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());
        events.add(event);
        return event;
    }

    @Override
    public Optional<Event> update(Long id, Event updatedEvent) {
        return findById(id).map(event -> {
            event.setName(updatedEvent.getName());
            event.setDescription(updatedEvent.getDescription());
            event.setCategory(updatedEvent.getCategory());
            event.setEventDate(updatedEvent.getEventDate());
            event.setTicketPrice(updatedEvent.getTicketPrice());
            event.setIsActive(updatedEvent.getIsActive());
            event.setUpdatedAt(LocalDateTime.now());
            return event;
        });
    }

    @Override
    public boolean delete(Long id) {
        return events.removeIf(e -> e.getId().equals(id));
    }
}