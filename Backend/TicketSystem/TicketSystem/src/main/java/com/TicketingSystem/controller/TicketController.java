package com.TicketingSystem.controller;

import org.springframework.data.domain.Page;


import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.TicketStatus;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.serviceinterface.TicketService;
import com.TicketingSystem.serviceinterface.UserService;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {
	private final TicketService ticketService;
    private final UserService userService;

    public TicketController(TicketService ticketService, UserService userService) {
        this.ticketService = ticketService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Ticket> create(@RequestBody Ticket ticket, @AuthenticationPrincipal UserDetails userDetails) {
        User owner = userService.findByUsername(userDetails.getUsername());
        ticket.setOwner(owner);
        return ResponseEntity.ok(ticketService.create(ticket));
    }

    @GetMapping
    public ResponseEntity<Page<Ticket>> list(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "20") int size,
                                             @AuthenticationPrincipal UserDetails userDetails) {
        User current = userService.findByUsername(userDetails.getUsername());
        if (current.getRole().name().equals("ROLE_ADMIN")) {
            return ResponseEntity.ok(ticketService.findAll(PageRequest.of(page, size)));
        } else if (current.getRole().name().equals("ROLE_AGENT")) {
            return ResponseEntity.ok(ticketService.findByOwner(current.getId(), PageRequest.of(page, size)));
        } else {
            return ResponseEntity.ok(ticketService.findByOwner(current.getId(), PageRequest.of(page, size)));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ticket> get(@PathVariable int id) {
        return ResponseEntity.ok(ticketService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ticket> update(@PathVariable int id, @RequestBody Ticket update, @AuthenticationPrincipal UserDetails userDetails) {
        User current = userService.findByUsername(userDetails.getUsername());
        Ticket updated = ticketService.update(id, update, current.getId());
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<Ticket> changeStatus(@PathVariable int id, @RequestParam TicketStatus status) {
        return ResponseEntity.ok(ticketService.changeStatus(id, status));
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<Ticket> assign(@PathVariable int id, @RequestParam int agentId) {
        return ResponseEntity.ok(ticketService.assign(id, agentId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) {
        ticketService.delete(id);
        return ResponseEntity.ok().build();
    }

}
