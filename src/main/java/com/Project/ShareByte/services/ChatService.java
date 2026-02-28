package com.Project.ShareByte.services;

import com.Project.ShareByte.DTOS.ChatMessageResponseDTO;
import com.Project.ShareByte.Repo.ChatRepository;
import com.Project.ShareByte.enums.MessageStatus;
import com.Project.ShareByte.exceptions.ResourceNotFoundException;
import com.Project.ShareByte.models.ChatMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    public ChatMessage save(String sender, String receiver, String content) {

        ChatMessage msg = new ChatMessage();
        msg.setSender(sender);
        msg.setReceiver(receiver);
        msg.setContent(content);
        msg.setSentAt(LocalDateTime.now());
        msg.setStatus(MessageStatus.SENT);

        return chatRepository.save(msg);
    }

    public List<ChatMessageResponseDTO> getChatHistory(String user1, String user2) {

        return chatRepository
                .findChatBetweenUsers(user1, user2,
                        Sort.by(Sort.Direction.ASC, "sentAt"))
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public void markAsDelivered(ChatMessage message) {
        message.setStatus(MessageStatus.DELIVERED);
        chatRepository.save(message);
    }

    public void markAsRead(String messageId) {

        ChatMessage message = chatRepository.findById(messageId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Message not found"));

        message.setStatus(MessageStatus.READ);
        chatRepository.save(message);
    }

    private ChatMessageResponseDTO mapToDTO(ChatMessage msg) {

        ChatMessageResponseDTO dto = new ChatMessageResponseDTO();
        dto.setId(msg.getId());
        dto.setSender(msg.getSender());
        dto.setReceiver(msg.getReceiver());
        dto.setContent(msg.getContent());
        dto.setSentAt(msg.getSentAt());
        dto.setStatus(msg.getStatus().name());

        return dto;
    }
}