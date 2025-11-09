package com.TicketingSystem.repository;

import org.springframework.data.domain.Page;


import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.TicketStatus;

public interface TicketRepository extends JpaRepository<Ticket, Integer>{
	Page<Ticket> findByOwnerId(int ownerId, Pageable pageable);
    Page<Ticket> findByAssigneeId(int assigneeId, Pageable pageable);
    Page<Ticket> findByStatus(TicketStatus status, Pageable pageable);

}
