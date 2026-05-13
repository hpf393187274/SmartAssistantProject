package com.smart.assistant.application.collector.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 创建采集任务命令
 */
@Data
public class CreateCollectTaskCommand {

    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotBlank(message = "任务名称不能为空")
    private String name;

    private String description;

    /** 采集渠道：ONLINE-线上, OFFLINE-线下(门店) */
    @NotBlank(message = "采集渠道不能为空")
    private String channel;

    /** 门店ID（线下采集必填） */
    private Long storeId;

    private LocalDateTime plannedStartTime;
    private LocalDateTime plannedEndTime;
}
