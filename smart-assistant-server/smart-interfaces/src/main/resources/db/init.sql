-- ====================================
-- 智慧助手数据库初始化脚本
-- ====================================

CREATE DATABASE IF NOT EXISTS smart_assistant DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE smart_assistant;

-- ==================== 记账模块 ====================

-- 账本表
CREATE TABLE IF NOT EXISTS t_account_book (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    name VARCHAR(100) NOT NULL COMMENT '账本名称',
    description VARCHAR(500) COMMENT '账本描述',
    type VARCHAR(20) DEFAULT 'PERSONAL' COMMENT '类型：PERSONAL/FAMILY/BUSINESS',
    icon VARCHAR(100) COMMENT '图标',
    is_default TINYINT(1) DEFAULT 0 COMMENT '是否默认账本',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id)
) COMMENT '账本表';

-- 分类表
CREATE TABLE IF NOT EXISTS t_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL COMMENT '分类名称',
    icon VARCHAR(100) COMMENT '图标',
    parent_id BIGINT DEFAULT NULL COMMENT '父分类ID',
    type VARCHAR(20) NOT NULL COMMENT '类型：INCOME/EXPENSE',
    user_id BIGINT DEFAULT NULL COMMENT '用户ID（null为系统分类）',
    sort INT DEFAULT 0 COMMENT '排序',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_type (type),
    INDEX idx_user_id (user_id)
) COMMENT '分类表';

-- 交易记录表
CREATE TABLE IF NOT EXISTS t_transaction (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    book_id BIGINT NOT NULL COMMENT '账本ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    type VARCHAR(20) NOT NULL COMMENT '类型：INCOME/EXPENSE/TRANSFER',
    amount DECIMAL(12,2) NOT NULL COMMENT '金额',
    category_id BIGINT COMMENT '分类ID',
    category_name VARCHAR(50) COMMENT '分类名称',
    remark VARCHAR(500) COMMENT '备注',
    transaction_time DATETIME NOT NULL COMMENT '交易时间',
    source VARCHAR(20) DEFAULT 'MANUAL' COMMENT '来源：MANUAL/AI',
    conversation_id BIGINT COMMENT '关联AI会话ID',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_book_id (book_id),
    INDEX idx_user_id (user_id),
    INDEX idx_transaction_time (transaction_time)
) COMMENT '交易记录表';

-- ==================== AI助手模块 ====================

-- AI会话表
CREATE TABLE IF NOT EXISTS t_ai_conversation (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    title VARCHAR(200) COMMENT '会话标题',
    scene VARCHAR(20) NOT NULL COMMENT '场景：ACCOUNTING/COLLECTOR/GENERAL',
    status VARCHAR(20) DEFAULT 'ACTIVE' COMMENT '状态：ACTIVE/COMPLETED/CANCELLED',
    biz_context TEXT COMMENT '业务上下文JSON',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_scene (scene)
) COMMENT 'AI会话表';

-- AI消息表
CREATE TABLE IF NOT EXISTS t_ai_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    conversation_id BIGINT NOT NULL COMMENT '会话ID',
    role VARCHAR(20) NOT NULL COMMENT '角色：USER/ASSISTANT/SYSTEM',
    content TEXT NOT NULL COMMENT '消息内容',
    sequence INT NOT NULL COMMENT '消息顺序',
    tool_result TEXT COMMENT '工具调用结果JSON',
    message_type VARCHAR(20) DEFAULT 'TEXT' COMMENT '消息类型：TEXT/ACTION/CONFIRM',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_conversation_id (conversation_id)
) COMMENT 'AI消息表';

-- ==================== 采集模块 ====================

-- 门店表
CREATE TABLE IF NOT EXISTS t_store (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(200) NOT NULL COMMENT '门店名称',
    address VARCHAR(500) COMMENT '地址',
    type VARCHAR(50) COMMENT '门店类型',
    longitude DECIMAL(10,7) COMMENT '经度',
    latitude DECIMAL(10,7) COMMENT '纬度',
    phone VARCHAR(20) COMMENT '联系电话',
    business_hours VARCHAR(200) COMMENT '营业时间',
    status VARCHAR(20) DEFAULT 'ACTIVE' COMMENT '状态：ACTIVE/CLOSED',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '门店表';

-- 采集任务表
CREATE TABLE IF NOT EXISTS t_collect_task (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT NOT NULL COMMENT '用户ID',
    name VARCHAR(200) NOT NULL COMMENT '任务名称',
    description VARCHAR(1000) COMMENT '任务描述',
    channel VARCHAR(20) NOT NULL COMMENT '渠道：ONLINE/OFFLINE',
    status VARCHAR(20) DEFAULT 'PENDING' COMMENT '状态：PENDING/IN_PROGRESS/COMPLETED/CANCELLED',
    store_id BIGINT COMMENT '门店ID（线下采集）',
    planned_start_time DATETIME COMMENT '计划开始时间',
    planned_end_time DATETIME COMMENT '计划结束时间',
    completed_time DATETIME COMMENT '实际完成时间',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_user_id (user_id),
    INDEX idx_channel (channel),
    INDEX idx_status (status)
) COMMENT '采集任务表';

-- 采集记录表
CREATE TABLE IF NOT EXISTS t_collect_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    task_id BIGINT NOT NULL COMMENT '任务ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    channel VARCHAR(20) NOT NULL COMMENT '渠道：ONLINE/OFFLINE',
    data_type VARCHAR(50) NOT NULL COMMENT '数据类型：PRICE/PRODUCT/PROMOTION/OTHER',
    content TEXT COMMENT '采集内容JSON',
    store_id BIGINT COMMENT '门店ID',
    store_name VARCHAR(200) COMMENT '门店名称',
    longitude DECIMAL(10,7) COMMENT '经度',
    latitude DECIMAL(10,7) COMMENT '纬度',
    images TEXT COMMENT '图片URL列表JSON',
    collect_time DATETIME NOT NULL COMMENT '采集时间',
    audit_status VARCHAR(20) DEFAULT 'PENDING' COMMENT '审核状态：PENDING/APPROVED/REJECTED',
    deleted TINYINT(1) DEFAULT 0,
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_task_id (task_id),
    INDEX idx_user_id (user_id),
    INDEX idx_store_id (store_id)
) COMMENT '采集记录表';

-- ==================== 初始化数据 ====================

-- 插入默认支出分类
INSERT INTO t_category (name, icon, type, sort) VALUES
('餐饮', 'food', 'EXPENSE', 1),
('交通', 'transport', 'EXPENSE', 2),
('购物', 'shopping', 'EXPENSE', 3),
('住房', 'house', 'EXPENSE', 4),
('娱乐', 'entertainment', 'EXPENSE', 5),
('医疗', 'medical', 'EXPENSE', 6),
('教育', 'education', 'EXPENSE', 7),
('其他', 'other', 'EXPENSE', 8);

-- 插入默认收入分类
INSERT INTO t_category (name, icon, type, sort) VALUES
('工资', 'salary', 'INCOME', 1),
('奖金', 'bonus', 'INCOME', 2),
('投资', 'invest', 'INCOME', 3),
('兼职', 'parttime', 'INCOME', 4),
('其他', 'other', 'INCOME', 5);
