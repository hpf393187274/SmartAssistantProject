package com.smart.assistant.application.accounting.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 账本DTO
 */
@Data
public class AccountBookDTO {

    private Long id;
    private String name;
    private String description;
    private String type;
    private String icon;
    private Boolean isDefault;
    private LocalDateTime createTime;
}
