package com.TicketingSystem.controller;

import java.util.List;


import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.TicketingSystem.entity.*;
import com.TicketingSystem.serviceinterface.CommentService;
import com.TicketingSystem.serviceinterface.UserService;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class CommentController {
	private final CommentService commentService;
    private final UserService userService;

    public CommentController(CommentService commentService, UserService userService) {
        this.commentService = commentService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Comment> add(@PathVariable int ticketId, @RequestBody String text,@AuthenticationPrincipal UserDetails principal) {
        User u = userService.findByUsername(principal.getUsername());
        Comment c = commentService.add(ticketId, u.getId(), text);
        return ResponseEntity.ok(c);
    }

    @GetMapping
    public ResponseEntity<List<Comment>> list(@PathVariable int ticketId) {
        return ResponseEntity.ok(commentService.list(ticketId));
    }

}
