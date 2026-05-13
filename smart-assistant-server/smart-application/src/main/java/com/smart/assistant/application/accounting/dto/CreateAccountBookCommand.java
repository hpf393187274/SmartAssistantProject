package com.smart.assistant.application.accounting.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 创建账本命令
 */
@Data
public class CreateAccountBookCommand {

    private Long userId;

    @NotBlank(message = "账本名称不能为空")
    private String name;

    private String description;

    private String type;

    private String icon;

    private Boolean isDefault = false;
}
