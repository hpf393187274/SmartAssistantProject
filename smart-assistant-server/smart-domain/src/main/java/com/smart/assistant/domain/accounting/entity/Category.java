package com.smart.assistant.domain.accounting.entity;

import com.smart.assistant.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 分类实体
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class Category extends BaseEntity {

    /** 分类名称 */
    private String name;

    /** 分类图标 */
    private String icon;

    /** 父分类ID */
    private Long parentId;

    /** 类型：INCOME-收入, EXPENSE-支出 */
    private String type;

    /** 所属用户ID（null表示系统默认分类） */
    private Long userId;

    /** 排序 */
    private Integer sort;
}
