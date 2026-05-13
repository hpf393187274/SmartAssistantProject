package com.smart.assistant.application.ai.dto;

import lombok.Data;

/**
 * AI对话响应
 */
@Data
public class AiChatResponse {

    /** 会话ID */
    private Long conversationId;

    /** AI回复内容 */
    private String reply;

    /** 消息类型：TEXT-纯文本, ACTION-需要确认的动作, CONFIRM-确认结果 */
    private String messageType;

    /** 动作数据（JSON格式，如待确认的记账/采集信息） */
    private String actionData;

    /** 是否会话结束 */
    private Boolean completed;
}
