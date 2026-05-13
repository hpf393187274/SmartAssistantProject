package com.smart.assistant.application.ai.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * AI会话DTO
 */
@Data
public class AiConversationDTO {

    private Long id;
    private String title;
    private String scene;
    private String status;
    private LocalDateTime createTime;
    private List<AiMessageDTO> messages;
}
