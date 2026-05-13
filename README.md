# 智慧助手项目 (Smart Assistant Project)

智慧助手是一个集 **智慧记账** 和 **智慧采集** 功能为一体的平台，内置 AI 多轮对话助手，支持 AI 记账和 AI 采集。

## 项目架构

采用 **DDD（领域驱动设计）** 分层架构。

```
SmartAssistantProject/
├── smart-assistant-server/          # 后端服务
│   ├── smart-common/                # 公共模块（工具类、异常、通用DTO）
│   ├── smart-domain/                # 领域层（实体、领域服务、仓储接口）
│   ├── smart-application/           # 应用层（应用服务、DTO、命令）
│   ├── smart-infrastructure/        # 基础设施层（MyBatis-Flex、Spring AI）
│   └── smart-interfaces/            # 接口层（Controller、启动类）
├── smart-assistant-app/             # 前端应用
│   ├── packages/app/                # UniApp-X 主应用
│   ├── packages/shared/             # 共享工具库（API、类型、工具函数）
│   └── packages/ui/                 # 共享UI组件库
└── README.md
```

## 技术栈

### 后端
- **Java 17**
- **Spring Boot 3.3**
- **Spring AI** - AI 多轮对话
- **MyBatis-Flex** - ORM 框架
- **MySQL 8.0** - 数据库
- **MapStruct** - 对象映射
- **Lombok** - 代码简化
- **Hutool** - 工具集

### 前端
- **UniApp-X** - 跨平台应用
- **Vue 3** - UI 框架
- **TypeScript** - 类型安全
- **pnpm workspace** - Monorepo 管理
- **Vite** - 构建工具

## 核心功能

### 1. 智慧记账
- **多账本管理** - 支持个人、家庭、商务等多种账本
- **常规记账** - 手动录入收入/支出/转账
- **AI 记账** - 通过多轮对话自动识别和创建记账记录
- **分类管理** - 系统默认 + 自定义分类

### 2. 智慧采集
- **线上采集** - 在线数据采集任务
- **线下采集** - 用户到门店现场采集数据
- **任务管理** - 创建、执行、完成采集任务
- **门店管理** - 管理线下采集目标门店

### 3. AI 助手
- **多轮对话** - 支持上下文记忆的连续对话
- **AI 记账场景** - 自然语言描述自动提取记账信息
- **AI 采集场景** - 通过对话创建采集任务
- **统一入口** - 一个对话窗口，多种能力

## 快速开始

### 后端启动
```bash
cd smart-assistant-server
mvn clean install
mvn spring-boot:run -pl smart-interfaces
```

### 前端启动
```bash
cd smart-assistant-app
pnpm install
pnpm dev
```

### 数据库初始化
```bash
mysql -u root -p < smart-assistant-server/smart-interfaces/src/main/resources/db/init.sql
```

## API 接口

| 模块 | 接口路径 | 说明 |
|------|----------|------|
| 账本管理 | `/api/accounting/books` | 账本CRUD |
| AI助手 | `/api/ai/conversations` | 会话管理 |
| AI助手 | `/api/ai/chat` | 多轮对话 |
| 采集任务 | `/api/collector/tasks` | 任务管理 |
