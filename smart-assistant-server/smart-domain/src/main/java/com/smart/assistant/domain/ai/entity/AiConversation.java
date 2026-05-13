package com.smart.assistant.domain.ai.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * AI会话实体 - 统一的AI助手多轮对话
 * 支持AI记账和AI采集两种场景
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AiConversation extends BaseEntity {

    /** 用户ID */
    private Long userId;

    /** 会话标题 */
    private String title;

    /** 会话场景：ACCOUNTING-AI记账, COLLECTOR-AI采集, GENERAL-通用 */
    private String scene;

    /** 会话状态：ACTIVE-进行中, COMPLETED-已完成, CANCELLED-已取消 */
    private String status;

    /** 关联的业务上下文（JSON，如关联的账本ID、采集任务ID等） */
    private String bizContext;
}
