package com.springboot.tickets.events;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
public class EventController {
    private final OrganiserRepository organiserRepository;
    private final EventRepository eventRepository;
    private final ProductRepository productRepository;

    public EventController(OrganiserRepository organiserRepository,
                           EventRepository eventRepository,
                           ProductRepository productRepository) {
        this.organiserRepository = organiserRepository;
        this.eventRepository = eventRepository;
        this.productRepository = productRepository;
    }

    @GetMapping(path = "/organisers")
    public List<Organiser> getOrganisers() {
        return organiserRepository.findAll();
    }

    @GetMapping(path = "/events")
    public List<Event> getEventsByOrganiser(@RequestParam("organiserId") int organiserId) {
        return eventRepository.findByOrganiserId(organiserId);
    }

    @GetMapping(path = "/events/{id}")
    public Event getEventById(@PathVariable("id") int eventId) {
        return eventRepository.findById(eventId)
                .orElseThrow(() -> new NoSuchElementException("Event with id " + eventId + " not found"));
    }

    @GetMapping(path = "/products")
    public List<Product> getProductsByEvent(@RequestParam("eventId") int eventId) {
        return productRepository.findByEventId(eventId);
    }
}
