import { request } from './request'

/**
 * AI助手相关API
 */

export interface CreateConversationParams {
  userId: number
  scene: 'ACCOUNTING' | 'COLLECTOR' | 'GENERAL'
  bizContext?: string
}

export interface ChatParams {
  conversationId: number
  message: string
  userId: number
}

export interface AiChatResponse {
  conversationId: number
  reply: string
  messageType: 'TEXT' | 'ACTION' | 'CONFIRM'
  actionData?: string
  completed: boolean
}

export interface AiConversation {
  id: number
  title: string
  scene: string
  status: string
  createTime: string
  messages: AiMessageItem[]
}

export interface AiMessageItem {
  id: number
  role: 'USER' | 'ASSISTANT' | 'SYSTEM'
  content: string
  messageType: string
  sequence: number
  createTime: string
}

/** 创建AI会话 */
export const createConversation = (data: CreateConversationParams) =>
  request<AiConversation>({ url: '/ai/conversations', method: 'POST', data: data as unknown as Record<string, unknown> })

/** 发送AI对话消息 */
export const chat = (data: ChatParams) =>
  request<AiChatResponse>({ url: '/ai/chat', method: 'POST', data: data as unknown as Record<string, unknown> })

/** 获取会话详情 */
export const getConversation = (conversationId: number) =>
  request<AiConversation>({ url: `/ai/conversations/${conversationId}` })

/** 获取用户会话列表 */
export const listConversations = (userId: number, scene?: string) =>
  request<AiConversation[]>({ url: '/ai/conversations', params: { userId, scene } as unknown as Record<string, unknown> })

/** 结束会话 */
export const completeConversation = (conversationId: number) =>
  request<void>({ url: `/ai/conversations/${conversationId}/complete`, method: 'PUT' })
