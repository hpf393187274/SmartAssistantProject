package com.smart.assistant.domain.accounting.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 交易记录实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class Transaction extends BaseEntity {

    /** 账本ID */
    private Long bookId;

    /** 用户ID */
    private Long userId;

    /** 交易类型：INCOME-收入, EXPENSE-支出, TRANSFER-转账 */
    private String type;

    /** 金额 */
    private BigDecimal amount;

    /** 分类ID */
    private Long categoryId;

    /** 分类名称（冗余） */
    private String categoryName;

    /** 备注 */
    private String remark;

    /** 交易时间 */
    private LocalDateTime transactionTime;

    /** 来源：MANUAL-手动, AI-AI助手 */
    private String source;

    /** 关联的AI会话ID（如果由AI创建） */
    private Long conversationId;
}
