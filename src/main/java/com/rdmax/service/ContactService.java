package com.rdmax.service;

import com.rdmax.dto.ContactRequest;
import com.rdmax.entity.ContactMessage;
import com.rdmax.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;

    public ContactMessage saveMessage(ContactRequest request) {
        ContactMessage msg = ContactMessage.builder()
                .name(request.getName())
                .phone(request.getPhone())
                .message(request.getMessage())
                .build();
        return contactMessageRepository.save(msg);
    }

    public List<ContactMessage> getAllMessages() {
        return contactMessageRepository.findAllByOrderByReceivedAtDesc();
    }

    public List<ContactMessage> getUnreadMessages() {
        return contactMessageRepository.findByIsReadFalse();
    }

    public Optional<ContactMessage> markAsRead(Long id) {
        return contactMessageRepository.findById(id).map(msg -> {
            msg.setIsRead(true);
            return contactMessageRepository.save(msg);
        });
    }
}
