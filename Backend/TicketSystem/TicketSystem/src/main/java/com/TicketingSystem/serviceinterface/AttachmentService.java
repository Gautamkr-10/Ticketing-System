package com.TicketingSystem.serviceinterface;

import java.nio.file.Path;


import org.springframework.web.multipart.MultipartFile;

import com.TicketingSystem.entity.Attachment;

public interface AttachmentService {
	Attachment store(int ticketId, int userId, MultipartFile file);
    Path load(String storageName);

}
