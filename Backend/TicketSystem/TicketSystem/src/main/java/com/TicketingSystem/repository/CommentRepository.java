package com.TicketingSystem.repository;

import java.util.List;



import org.springframework.data.jpa.repository.JpaRepository;

import com.TicketingSystem.entity.Comment;

public interface CommentRepository extends JpaRepository<Comment, Integer>{
	List<Comment> findByTicketIdOrderByCreatedAtAsc(int ticketId);

}
