package com.TicketingSystem.service;

import org.springframework.stereotype.Service;



import com.TicketingSystem.entity.*;
import com.TicketingSystem.repository.*;
import com.TicketingSystem.serviceinterface.RatingService;

@Service
public class RatingServiceImpl implements RatingService{
	private final RatingRepository ratingRepo;
    private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    public RatingServiceImpl(RatingRepository ratingRepo, TicketRepository ticketRepo, UserRepository userRepo) {
        this.ratingRepo = ratingRepo;
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Rating submit(int ticketId, int userId, int rating, String feedback) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();
        if (t.getStatus() != com.TicketingSystem.entity.TicketStatus.RESOLVED) throw new RuntimeException("Ticket not resolved yet");
        User u = userRepo.findById(userId).orElseThrow();
        Rating r = new Rating();
        r.setTicket(t);
        r.setUser(u);
        r.setRating(rating);
        r.setFeedback(feedback);
        return ratingRepo.save(r);
    }

}
