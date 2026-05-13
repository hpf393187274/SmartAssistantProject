package com.smart.assistant.domain.ai.service;

import com.smart.assistant.domain.ai.entity.AiConversation;
import com.smart.assistant.domain.ai.entity.AiMessage;

/**
 * AI助手领域服务 - 支持多轮对话，统一AI记账和AI采集入口
 */
public interface AiAssistantService {

    /**
     * 创建新会话
     * @param userId 用户ID
     * @param scene 场景：ACCOUNTING/COLLECTOR/GENERAL
     * @param bizContext 业务上下文JSON
     * @return 会话实体
     */
    AiConversation createConversation(Long userId, String scene, String bizContext);

    /**
     * 发送消息并获取AI回复（多轮对话核心）
     * @param conversationId 会话ID
     * @param userMessage 用户消息
     * @return AI回复消息
     */
    AiMessage chat(Long conversationId, String userMessage);

    /**
     * 结束会话
     * @param conversationId 会话ID
     */
    void completeConversation(Long conversationId);
}
