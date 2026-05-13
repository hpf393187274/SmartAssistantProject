package com.smart.assistant.application.ai.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * AI消息DTO
 */
@Data
public class AiMessageDTO {

    private Long id;
    private String role;
    private String content;
    private String messageType;
    private String toolResult;
    private Integer sequence;
    private LocalDateTime createTime;
}
