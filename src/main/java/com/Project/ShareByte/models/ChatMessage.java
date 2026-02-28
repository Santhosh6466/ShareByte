package com.Project.ShareByte.models;

import com.Project.ShareByte.enums.MessageStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "chat_messages")
@Data
public class ChatMessage {

    @Id
    private String id;
    private String sender;
    private String receiver;
    private String content;
    private MessageStatus status = MessageStatus.SENT;
    private LocalDateTime sentAt;
    private String foodRequestId;
}
