package com.TicketingSystem.entity;

import java.time.Instant;



import jakarta.persistence.*;
import lombok.*;


@Entity
@Getter
@Setter
public class Attachment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String filename;
	private String storageName;
	private String contentType;
	private long size;

	@ManyToOne(fetch=FetchType.LAZY)
	private Ticket ticket;

	@ManyToOne(fetch=FetchType.LAZY)
	private User uploadedBy;

	private Instant uploadedAt = Instant.now();

}
