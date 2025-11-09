package com.TicketingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;



import com.TicketingSystem.entity.Rating;

public interface RatingRepository extends JpaRepository<Rating, Integer>{

}
