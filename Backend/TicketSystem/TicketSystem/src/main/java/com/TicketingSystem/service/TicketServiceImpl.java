package com.TicketingSystem.service;

import java.time.Instant;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.TicketStatus;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.repository.TicketRepository;
import com.TicketingSystem.repository.UserRepository;
import com.TicketingSystem.serviceinterface.TicketService;

@Service
public class TicketServiceImpl implements TicketService{
	private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    public TicketServiceImpl(TicketRepository ticketRepo, UserRepository userRepo) {
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Ticket create(Ticket t) {
        t.setStatus(TicketStatus.OPEN);
        t.setCreatedAt(Instant.now());
        return ticketRepo.save(t);
    }

    @Override
    public Ticket findById(int id) {
        return ticketRepo.findById(id).orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    @Override
    public Page<Ticket> findAll(Pageable p) { return ticketRepo.findAll(p); }

    @Override
    public Page<Ticket> findByOwner(int ownerId, Pageable p) {
        return ticketRepo.findByOwnerId(ownerId, p);
    }

    @Override
    public Ticket changeStatus(int id, TicketStatus status) {
        Ticket t = findById(id);
        t.setStatus(status);
        t.setUpdatedAt(Instant.now());
        if (status == TicketStatus.RESOLVED) t.setResolvedAt(Instant.now());
        return ticketRepo.save(t);
    }

    @Override
    public Ticket assign(int id, int agentId) {
        Ticket t = findById(id);
        User agent = userRepo.findById(agentId).orElseThrow(() -> new RuntimeException("Agent not found"));
        t.setAssignee(agent);
        t.setUpdatedAt(Instant.now());
        return ticketRepo.save(t);
    }

    @Override
    public Ticket update(int id, Ticket update, int actorId) {
        Ticket t = findById(id);
        if (t.getStatus() == TicketStatus.OPEN) {
            t.setSubject(update.getSubject());
            t.setDescription(update.getDescription());
            t.setPriority(update.getPriority());
        }
        t.setUpdatedAt(Instant.now());
        return ticketRepo.save(t);
    }

    @Override 
    public void delete(int id) { ticketRepo.deleteById(id); }

}
