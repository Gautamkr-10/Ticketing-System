package com.TicketingSystem.entity;

import jakarta.persistence.*;


import lombok.*;
import java.time.Instant;

@Entity
@Getter
@Setter
public class Rating {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch=FetchType.LAZY)
    private Ticket ticket;

    @ManyToOne(fetch=FetchType.LAZY)
    private User user;

    private int rating;
    @Column(length=2000)
    private String feedback;

    private Instant createdAt = Instant.now();



}
