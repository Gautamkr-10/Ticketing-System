package com.TicketingSystem.serviceinterface;

import com.TicketingSystem.entity.Rating;

public interface RatingService {
	Rating submit(int ticketId, int userId, int rating, String feedback);

}
