package com.example.demo.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MessageDTO {
    private String id;
    private String type;
    private String content;
    private LocalDateTime timestamp;
    private Object data;

    public MessageDTO() {
        this.timestamp = LocalDateTime.now();
    }

    public MessageDTO(String type, String content) {
        this();
        this.type = type;
        this.content = content;
        this.id = java.util.UUID.randomUUID().toString();
    }

    public static void main(String[] args) {
        System.out.println(java.util.UUID.randomUUID().toString());
    }
}
