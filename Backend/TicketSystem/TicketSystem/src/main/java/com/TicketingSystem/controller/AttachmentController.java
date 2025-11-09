package com.TicketingSystem.controller;

import java.nio.file.Path;



import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.TicketingSystem.entity.Attachment;
import com.TicketingSystem.entity.User;
import com.TicketingSystem.serviceinterface.AttachmentService;
import com.TicketingSystem.serviceinterface.UserService;

@RestController
@RequestMapping("/api/tickets/{ticketId}/attachments")
public class AttachmentController {
	private final AttachmentService attachmentService;
    private final UserService userService;

    public AttachmentController(AttachmentService attachmentService, UserService userService) {
        this.attachmentService = attachmentService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<Attachment> upload(@PathVariable int ticketId,@RequestParam MultipartFile file, @AuthenticationPrincipal UserDetails principal) {
        User uploader = userService.findByUsername(principal.getUsername());
        Attachment a = attachmentService.store(ticketId, uploader.getId(), file);
        return ResponseEntity.ok(a);
    }

    @GetMapping("/{storageName}")
    public ResponseEntity<Resource> download(@PathVariable String storageName) throws Exception {
        Path p = attachmentService.load(storageName);
        Resource r = new UrlResource(p.toUri());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + r.getFilename() + "\"")
                .body(r);
    }

}
