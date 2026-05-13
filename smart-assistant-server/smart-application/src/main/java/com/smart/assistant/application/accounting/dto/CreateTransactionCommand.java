package com.smart.assistant.application.accounting.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 创建交易记录命令
 */
@Data
public class CreateTransactionCommand {

    private Long userId;

    @NotNull(message = "账本ID不能为空")
    private Long bookId;

    @NotNull(message = "交易类型不能为空")
    private String type;

    @NotNull(message = "金额不能为空")
    private BigDecimal amount;

    private Long categoryId;

    private String categoryName;

    private String remark;

    private LocalDateTime transactionTime;

    /** 来源：MANUAL/AI */
    private String source = "MANUAL";

    /** AI会话ID */
    private Long conversationId;
}
