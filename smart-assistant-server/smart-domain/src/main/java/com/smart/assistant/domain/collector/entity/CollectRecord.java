package com.smart.assistant.domain.collector.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 采集记录实体 - 单条采集数据
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CollectRecord extends BaseEntity {

    /** 关联采集任务ID */
    private Long taskId;

    /** 用户ID */
    private Long userId;

    /** 采集渠道：ONLINE-线上, OFFLINE-线下(门店) */
    private String channel;

    /** 数据类型：PRICE-价格, PRODUCT-商品, PROMOTION-促销, OTHER-其他 */
    private String dataType;

    /** 采集内容（JSON格式存储） */
    private String content;

    /** 门店ID（线下采集时关联） */
    private Long storeId;

    /** 门店名称 */
    private String storeName;

    /** 采集时的地理位置-经度 */
    private BigDecimal longitude;

    /** 采集时的地理位置-纬度 */
    private BigDecimal latitude;

    /** 图片URL列表（JSON数组） */
    private String images;

    /** 采集时间 */
    private LocalDateTime collectTime;

    /** 审核状态：PENDING-待审核, APPROVED-通过, REJECTED-驳回 */
    private String auditStatus;
}
