package com.smart.assistant.domain.collector.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * 门店实体 - 线下采集的目标门店
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class Store extends BaseEntity {

    /** 门店名称 */
    private String name;

    /** 门店地址 */
    private String address;

    /** 门店类型 */
    private String type;

    /** 经度 */
    private BigDecimal longitude;

    /** 纬度 */
    private BigDecimal latitude;

    /** 联系电话 */
    private String phone;

    /** 营业时间描述 */
    private String businessHours;

    /** 状态：ACTIVE-营业中, CLOSED-已关闭 */
    private String status;
}
