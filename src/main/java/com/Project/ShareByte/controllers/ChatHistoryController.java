package com.Project.ShareByte.controllers;

import com.Project.ShareByte.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
public class ChatHistoryController {

    @Autowired
    private ChatService chatService;

    // GET chat history with a user
    @GetMapping("/history/{otherUser}")
    public ResponseEntity<?> getChatHistory(
            @PathVariable String otherUser) {

        String me = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        return ResponseEntity.ok(
                chatService.getChatHistory(me, otherUser)
        );
    }
}
