//package com.eventhub.service;
//
//import com.eventhub.model.Event;
//import org.springframework.stereotype.Service;
//
//import java.time.LocalDateTime;
//import java.util.*;
//
//@Service
//public class EventService {
//
//    private final Map<Long, Event> events = new HashMap<>();
//    private Long idCounter = 1L;
//
//    public List<Event> findAll() {
//        return new ArrayList<>(events.values());
//    }
//
//    public Event findById(Long id) {
//        return events.get(id);
//    }
//
//    public Event create(Event event) {
//        event.setId(idCounter++);
//        event.setCreatedAt(LocalDateTime.now());
//        events.put(event.getId(), event);
//        return event;
//    }
//
//    public Event update(Long id, Event updated) {
//        Event existing = events.get(id);
//        if (existing == null) return null;
//
//        updated.setId(id);
//        updated.setUpdatedAt(LocalDateTime.now());
//        events.put(id, updated);
//        return updated;
//    }
//
//    public void delete(Long id) {
//        events.remove(id);
//    }
//}

package com.eventhub.service;

import com.eventhub.model.Event;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for managing events.
 */
public interface EventService {

    List<Event> findAll();                  // Get all events

    Optional<Event> findById(Long id);      // Find event by ID

    Event create(Event event);              // Create new event

    Optional<Event> update(Long id, Event event); // Update existing event

    boolean delete(Long id);                // Delete event by ID
}