package com.smart.assistant.domain.ai.repository;

import com.smart.assistant.domain.ai.entity.AiConversation;
import com.smart.assistant.domain.ai.entity.AiMessage;

import java.util.List;
import java.util.Optional;

/**
 * AI会话仓储接口
 */
public interface AiConversationRepository {

    AiConversation save(AiConversation conversation);

    Optional<AiConversation> findById(Long id);

    List<AiConversation> findByUserId(Long userId);

    List<AiConversation> findByUserIdAndScene(Long userId, String scene);

    void updateStatus(Long id, String status);

    AiMessage saveMessage(AiMessage message);

    List<AiMessage> findMessagesByConversationId(Long conversationId);

    /** 获取最近N条消息（用于构建上下文） */
    List<AiMessage> findRecentMessages(Long conversationId, int limit);
}
