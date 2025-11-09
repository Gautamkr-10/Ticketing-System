package com.TicketingSystem.serviceinterface;

import java.util.List;



import com.TicketingSystem.entity.Comment;

public interface CommentService {
	Comment add(int ticketId, int authorId, String text);
    List<Comment> list(int ticketId);

}
