package com.TicketingSystem.service;

import java.io.IOException;


import java.nio.file.*;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.TicketingSystem.entity.Attachment;
import com.TicketingSystem.entity.Ticket;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.repository.AttachmentRepository;
import com.TicketingSystem.repository.TicketRepository;
import com.TicketingSystem.repository.UserRepository;
import com.TicketingSystem.serviceinterface.AttachmentService;

@Service
public class AttachmentServiceImpl implements AttachmentService{
	private final Path uploadDir;
    private final AttachmentRepository attachmentRepo;
    private final TicketRepository ticketRepo;
    private final UserRepository userRepo;

    public AttachmentServiceImpl(@Value("${app.file.upload-dir}") String uploadDir,AttachmentRepository attachmentRepo,TicketRepository ticketRepo,UserRepository userRepo) {
        this.uploadDir = Paths.get(uploadDir).toAbsolutePath().normalize();
        this.attachmentRepo = attachmentRepo;
        this.ticketRepo = ticketRepo;
        this.userRepo = userRepo;
        try { Files.createDirectories(this.uploadDir); } catch (IOException e) { throw new RuntimeException(e); }
    }

    @Override
    public Attachment store(int ticketId, int userId, MultipartFile file) {
        Ticket t = ticketRepo.findById(ticketId).orElseThrow();
        User u = userRepo.findById(userId).orElseThrow();
        String original = StringUtils.cleanPath(file.getOriginalFilename());
        String ext = "";
        int i = original.lastIndexOf('.');
        if (i >= 0) ext = original.substring(i);
        String storageName = UUID.randomUUID().toString() + ext;
        try {
            Path target = uploadDir.resolve(storageName);
            Files.copy(file.getInputStream(), target, StandardCopyOption.REPLACE_EXISTING);
            Attachment att = new Attachment();
            att.setFilename(original);
            att.setStorageName(storageName);
            att.setContentType(file.getContentType());
            att.setSize(file.getSize());
            att.setTicket(t);
            att.setUploadedBy(u);
            return attachmentRepo.save(att);
        } catch (IOException e) {
            throw new RuntimeException("Failed store file", e);
        }
    }

    @Override
    public Path load(String storageName) {
        return uploadDir.resolve(storageName).normalize();
    }

}
