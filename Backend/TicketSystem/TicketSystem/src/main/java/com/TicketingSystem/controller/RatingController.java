package com.TicketingSystem.controller;

import org.springframework.http.ResponseEntity;


import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.TicketingSystem.entity.Rating;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.serviceinterface.RatingService;
import com.TicketingSystem.serviceinterface.UserService;

@RestController
@RequestMapping("/api/tickets/{ticketId}/rating")
public class RatingController {
	private final RatingService ratingService;
    private final UserService userService;

    public RatingController(RatingService ratingService, UserService userService) {
        this.ratingService = ratingService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Rating> rate(@PathVariable int ticketId,@RequestParam int score, @RequestBody(required = false) String feedback, @AuthenticationPrincipal UserDetails principal) {
        User u = userService.findByUsername(principal.getUsername());
        return ResponseEntity.ok(ratingService.submit(ticketId, u.getId(), score, feedback));
    }

}
