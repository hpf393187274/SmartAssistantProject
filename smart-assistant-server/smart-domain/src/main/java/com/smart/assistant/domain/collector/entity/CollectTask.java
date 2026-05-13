package com.smart.assistant.domain.collector.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 采集任务实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectTask extends BaseEntity {

    /** 用户ID */
    private Long userId;

    /** 任务名称 */
    private String name;

    /** 任务描述 */
    private String description;

    /** 采集渠道：ONLINE-线上, OFFLINE-线下(门店) */
    private String channel;

    /** 任务状态：PENDING-待执行, IN_PROGRESS-进行中, COMPLETED-已完成, CANCELLED-已取消 */
    private String status;

    /** 门店ID（线下采集时关联） */
    private Long storeId;

    /** 计划开始时间 */
    private LocalDateTime plannedStartTime;

    /** 计划结束时间 */
    private LocalDateTime plannedEndTime;

    /** 实际完成时间 */
    private LocalDateTime completedTime;
}
