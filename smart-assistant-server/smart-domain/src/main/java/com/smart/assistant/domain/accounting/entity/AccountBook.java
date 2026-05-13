package com.smart.assistant.domain.accounting.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 账本实体 - 支持多账本管理
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class AccountBook extends BaseEntity {

    /** 账本名称 */
    private String name;

    /** 账本描述 */
    private String description;

    /** 账本类型：PERSONAL-个人, FAMILY-家庭, BUSINESS-商务 */
    private String type;

    /** 账本图标 */
    private String icon;

    /** 所属用户ID */
    private Long userId;

    /** 是否为默认账本 */
    private Boolean isDefault;
}
