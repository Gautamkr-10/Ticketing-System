package com.TicketingSystem.service;

import java.time.Instant;


import java.util.List;

import org.springframework.stereotype.Service;

import com.TicketingSystem.entity.Comment;
import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.repository.CommentRepository;
import com.TicketingSystem.repository.TicketRepository;
import com.TicketingSystem.repository.UserRepository;
import com.TicketingSystem.serviceinterface.CommentService;

@Service
public class CommentServiceImpl implements CommentService{
	private final CommentRepository commentRepo;
    private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    public CommentServiceImpl(CommentRepository commentRepo, TicketRepository ticketRepo, UserRepository userRepo) {
        this.commentRepo = commentRepo;
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Comment add(int ticketId, int authorId, String text) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow(() -> new RuntimeException("Ticket not found"));
        User u = userRepo.findById(authorId).orElseThrow(() -> new RuntimeException("User not found"));
        Comment c = new Comment();
        c.setTicket(t);
        c.setAuthor(u);
        c.setText(text);
        c.setCreatedAt(Instant.now());
        return commentRepo.save(c);
    }

    @Override public List<Comment> list(int ticketId) {
        return commentRepo.findByTicketIdOrderByCreatedAtAsc(ticketId);
    }

}
