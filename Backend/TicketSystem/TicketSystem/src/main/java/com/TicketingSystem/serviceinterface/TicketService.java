package com.TicketingSystem.serviceinterface;

import org.springframework.data.domain.Page;


import org.springframework.data.domain.Pageable;

import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.TicketStatus;

public interface TicketService {
	 Ticket create(Ticket t);
	    Ticket findById(int id);
	    Page<Ticket> findAll(Pageable p);
	    Page<Ticket> findByOwner(int ownerId, Pageable p);
	    Ticket changeStatus(int id, TicketStatus status);
	    Ticket assign(int id, int agentId);
	    Ticket update(int id, Ticket update, int actorId);
	    void delete(int id);

}
