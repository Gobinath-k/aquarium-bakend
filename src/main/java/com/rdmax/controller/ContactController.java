package com.rdmax.controller;

import com.rdmax.dto.ApiResponse;
import com.rdmax.dto.ContactRequest;
import com.rdmax.entity.ContactMessage;
import com.rdmax.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<ApiResponse<ContactMessage>> sendMessage(@Valid @RequestBody ContactRequest request) {
        ContactMessage msg = contactService.saveMessage(request);
        return ResponseEntity.ok(ApiResponse.ok("Message sent successfully", msg));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<ContactMessage>>> getAllMessages() {
        return ResponseEntity.ok(ApiResponse.ok(contactService.getAllMessages()));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<ApiResponse<ContactMessage>> markAsRead(@PathVariable Long id) {
        return contactService.markAsRead(id)
                .map(m -> ResponseEntity.ok(ApiResponse.ok("Message marked as read", m)))
                .orElse(ResponseEntity.notFound().build());
    }
}
