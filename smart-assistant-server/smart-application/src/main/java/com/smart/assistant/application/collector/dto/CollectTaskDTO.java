package com.smart.assistant.application.collector.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 采集任务DTO
 */
@Data
public class CollectTaskDTO {

    private Long id;
    private String name;
    private String description;
    private String channel;
    private String status;
    private Long storeId;
    private String storeName;
    private LocalDateTime plannedStartTime;
    private LocalDateTime plannedEndTime;
    private LocalDateTime completedTime;
    private LocalDateTime createTime;
}
