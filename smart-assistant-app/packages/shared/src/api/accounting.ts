import { request } from './request'

/**
 * 记账相关API
 */

export interface AccountBook {
  id: number
  name: string
  description: string
  type: string
  icon: string
  isDefault: boolean
  createTime: string
}

export interface CreateAccountBookParams {
  userId: number
  name: string
  description?: string
  type?: string
  icon?: string
  isDefault?: boolean
}

export interface Transaction {
  id: number
  bookId: number
  type: 'INCOME' | 'EXPENSE' | 'TRANSFER'
  amount: number
  categoryId: number
  categoryName: string
  remark: string
  transactionTime: string
  source: string
  createTime: string
}

export interface CreateTransactionParams {
  userId: number
  bookId: number
  type: 'INCOME' | 'EXPENSE' | 'TRANSFER'
  amount: number
  categoryId?: number
  categoryName?: string
  remark?: string
  transactionTime?: string
  source?: string
}

/** 获取用户账本列表 */
export const listBooks = (userId: number) =>
  request<AccountBook[]>({ url: '/accounting/books', params: { userId } as unknown as Record<string, unknown> })

/** 创建账本 */
export const createBook = (data: CreateAccountBookParams) =>
  request<AccountBook>({ url: '/accounting/books', method: 'POST', data: data as unknown as Record<string, unknown> })

/** 获取账本详情 */
export const getBook = (bookId: number) =>
  request<AccountBook>({ url: `/accounting/books/${bookId}` })

/** 删除账本 */
export const deleteBook = (bookId: number) =>
  request<void>({ url: `/accounting/books/${bookId}`, method: 'DELETE' })
