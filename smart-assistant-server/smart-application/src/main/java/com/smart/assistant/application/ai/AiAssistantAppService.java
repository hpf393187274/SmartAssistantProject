package com.smart.assistant.application.ai;

import com.smart.assistant.application.ai.dto.AiChatRequest;
import com.smart.assistant.application.ai.dto.AiChatResponse;
import com.smart.assistant.application.ai.dto.AiConversationDTO;
import com.smart.assistant.application.ai.dto.CreateConversationCommand;

import java.util.List;

/**
 * AI助手应用服务 - 统一多轮对话入口，支持AI记账和AI采集
 */
public interface AiAssistantAppService {

    /**
     * 创建AI会话
     */
    AiConversationDTO createConversation(CreateConversationCommand command);

    /**
     * 发送消息（多轮对话）
     */
    AiChatResponse chat(AiChatRequest request);

    /**
     * 获取会话历史
     */
    AiConversationDTO getConversation(Long conversationId);

    /**
     * 获取用户的会话列表
     */
    List<AiConversationDTO> listConversations(Long userId, String scene);

    /**
     * 结束会话
     */
    void completeConversation(Long conversationId);
}
