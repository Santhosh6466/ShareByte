package com.Project.ShareByte.controllers;

import com.Project.ShareByte.DTOS.ChatMessageDTO;
import com.Project.ShareByte.DTOS.ChatMessageResponseDTO;
import com.Project.ShareByte.models.ChatMessage;
import com.Project.ShareByte.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatWebSocketController {

    @Autowired
    private ChatService chatService;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/chat.send")
    public void send(ChatMessageDTO dto, Principal principal) {

        String sender = principal.getName();

        // 1️⃣ Save message (SENT)
        ChatMessage saved = chatService.save(
                sender,
                dto.getReceiver(),
                dto.getContent()
        );

        // 2️⃣ Mark as DELIVERED (since we are pushing it now)
        chatService.markAsDelivered(saved);

        // 3️⃣ Convert to DTO before sending
        ChatMessageResponseDTO response = new ChatMessageResponseDTO();
        response.setId(saved.getId());
        response.setSender(saved.getSender());
        response.setReceiver(saved.getReceiver());
        response.setContent(saved.getContent());
        response.setSentAt(saved.getSentAt());
        response.setStatus(saved.getStatus().name());

        // 4️⃣ Send to receiver
        messagingTemplate.convertAndSendToUser(
                dto.getReceiver(),
                "/queue/messages",
                response
        );

        // 5️⃣ Echo back to sender
        messagingTemplate.convertAndSendToUser(
                sender,
                "/queue/messages",
                response
        );
    }
}