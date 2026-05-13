package com.smart.assistant.domain.ai.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AI消息实体 - 多轮对话中的每一条消息
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AiMessage extends BaseEntity {

    /** 会话ID */
    private Long conversationId;

    /** 角色：USER-用户, ASSISTANT-AI助手, SYSTEM-系统提示 */
    private String role;

    /** 消息内容 */
    private String content;

    /** 消息顺序 */
    private Integer sequence;

    /** 工具调用结果（JSON，如AI创建记账/采集的结果） */
    private String toolResult;

    /** 消息类型：TEXT-纯文本, ACTION-执行动作, CONFIRM-确认 */
    private String messageType;
}
