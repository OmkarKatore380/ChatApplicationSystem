package com.example.ChatApplication.Model;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ChatMessage  {
    private Long id;
    private String sender;
    private String content;
    private LocalDateTime timestamp = LocalDateTime.now();
}
