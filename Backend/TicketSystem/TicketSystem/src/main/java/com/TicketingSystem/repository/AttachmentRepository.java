package com.TicketingSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;



import com.TicketingSystem.entity.Attachment;

public interface AttachmentRepository extends JpaRepository<Attachment, Integer>{

}
