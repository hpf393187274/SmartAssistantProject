package com.smart.assistant.application.accounting.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 交易记录DTO
 */
@Data
public class TransactionDTO {

    private Long id;
    private Long bookId;
    private String type;
    private BigDecimal amount;
    private Long categoryId;
    private String categoryName;
    private String remark;
    private LocalDateTime transactionTime;
    private String source;
    private LocalDateTime createTime;
}
