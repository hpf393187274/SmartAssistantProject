package com.smart.assistant.application.ai.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 创建AI会话命令
 */
@Data
public class CreateConversationCommand {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /** 场景：ACCOUNTING-AI记账, COLLECTOR-AI采集, GENERAL-通用 */
    @NotBlank(message = "会话场景不能为空")
    private String scene;

    /** 业务上下文（如账本ID等） */
    private String bizContext;
}
