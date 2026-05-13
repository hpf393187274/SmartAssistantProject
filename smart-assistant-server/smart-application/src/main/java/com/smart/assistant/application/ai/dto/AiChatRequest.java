package com.smart.assistant.application.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * AI对话请求
 */
@Data
public class AiChatRequest {

    @NotNull(message = "会话ID不能为空")
    private Long conversationId;

    @NotBlank(message = "消息内容不能为空")
    private String message;

    /** 用户ID */
    private Long userId;
}
