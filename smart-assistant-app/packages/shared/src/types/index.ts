/**
 * 通用类型定义
 */

/** AI会话场景 */
export type AiScene = 'ACCOUNTING' | 'COLLECTOR' | 'GENERAL'

/** 交易类型 */
export type TransactionType = 'INCOME' | 'EXPENSE' | 'TRANSFER'

/** 采集渠道 */
export type CollectChannel = 'ONLINE' | 'OFFLINE'

/** 分页请求参数 */
export interface PageParams {
  pageNum: number
  pageSize: number
}

/** 分页响应 */
export interface PageResult<T> {
  total: number
  pageNum: number
  pageSize: number
  records: T[]
}
