package com.TicketingSystem.entity;

import java.time.Instant;



import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
public class Comment {
	@Id 
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch=FetchType.LAZY)
    private Ticket ticket;

    @ManyToOne(fetch=FetchType.LAZY)
    private User author;

    @Column(length=2000)
    private String text;

    private Instant createdAt=Instant.now();

}
