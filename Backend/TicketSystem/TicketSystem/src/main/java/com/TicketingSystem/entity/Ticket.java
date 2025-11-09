package com.TicketingSystem.entity;

import java.time.Instant;


import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
public class Ticket {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    private String subject;

    @Column(length=5000)
    private String description;

    @Enumerated(EnumType.STRING)
    private Priority priority;
    
    @Enumerated(EnumType.STRING)
    private TicketStatus status=TicketStatus.OPEN;

    @ManyToOne(fetch=FetchType.LAZY)
    private User owner;

    @ManyToOne(fetch=FetchType.LAZY)
    private User assignee;

    private Instant createdAt=Instant.now();
    private Instant updatedAt=Instant.now();
    private Instant resolvedAt;

    @OneToMany(mappedBy="ticket",cascade=CascadeType.ALL,orphanRemoval = true)
    private List<Comment> comments=new ArrayList<>();

}
