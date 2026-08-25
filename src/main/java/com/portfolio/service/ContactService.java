package com.portfolio.service;

import com.portfolio.model.ContactMessage;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class ContactService {

    private final List<ContactMessage> receivedMessages = Collections.synchronizedList(new ArrayList<>());

    public boolean saveMessage(ContactMessage message) {
        if (message == null || message.getEmail() == null || message.getMessage() == null) {
            return false;
        }
        receivedMessages.add(message);
        System.out.println("[Portfolio Contact System] New Message Received From: " + message.getName() + " (" + message.getEmail() + ") - Subject: " + message.getSubject());
        return true;
    }

    public List<ContactMessage> getAllMessages() {
        return new ArrayList<>(receivedMessages);
    }

    public int getMessageCount() {
        return receivedMessages.size();
    }
}
