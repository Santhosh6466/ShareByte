package com.Project.ShareByte.DTOS;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class ChatMessageResponseDTO {

    private String id;
    private String sender;
    private String receiver;
    private String content;
    private LocalDateTime sentAt;
    private String status;

    // getters & setters
}
