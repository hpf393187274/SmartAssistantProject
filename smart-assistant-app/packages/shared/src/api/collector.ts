import { request } from './request'

/**
 * 采集相关API
 */

export interface CollectTask {
  id: number
  name: string
  description: string
  channel: 'ONLINE' | 'OFFLINE'
  status: string
  storeId: number | null
  storeName: string
  plannedStartTime: string
  plannedEndTime: string
  completedTime: string | null
  createTime: string
}

export interface CreateCollectTaskParams {
  userId: number
  name: string
  description?: string
  channel: 'ONLINE' | 'OFFLINE'
  storeId?: number
  plannedStartTime?: string
  plannedEndTime?: string
}

/** 获取采集任务列表 */
export const listTasks = (userId: number, status?: string) =>
  request<CollectTask[]>({ url: '/collector/tasks', params: { userId, status } as unknown as Record<string, unknown> })

/** 创建采集任务 */
export const createTask = (data: CreateCollectTaskParams) =>
  request<CollectTask>({ url: '/collector/tasks', method: 'POST', data: data as unknown as Record<string, unknown> })

/** 获取任务详情 */
export const getTask = (taskId: number) =>
  request<CollectTask>({ url: `/collector/tasks/${taskId}` })

/** 完成任务 */
export const completeTask = (taskId: number) =>
  request<void>({ url: `/collector/tasks/${taskId}/complete`, method: 'PUT' })

/** 取消任务 */
export const cancelTask = (taskId: number) =>
  request<void>({ url: `/collector/tasks/${taskId}/cancel`, method: 'PUT' })
