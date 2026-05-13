/**
 * 通用工具函数
 */

/** 格式化金额 */
export const formatAmount = (amount: number, prefix = ''): string => {
  return `${prefix}${amount.toFixed(2)}`
}

/** 格式化日期 */
export const formatDate = (dateStr: string, format = 'YYYY-MM-DD'): string => {
  const date = new Date(dateStr)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  const day = String(date.getDate()).padStart(2, '0')
  const hour = String(date.getHours()).padStart(2, '0')
  const minute = String(date.getMinutes()).padStart(2, '0')

  return format
    .replace('YYYY', String(year))
    .replace('MM', month)
    .replace('DD', day)
    .replace('HH', hour)
    .replace('mm', minute)
}

/** 防抖 */
export const debounce = <T extends (...args: unknown[]) => unknown>(fn: T, delay = 300) => {
  let timer: ReturnType<typeof setTimeout>
  return (...args: Parameters<T>) => {
    clearTimeout(timer)
    timer = setTimeout(() => fn(...args), delay)
  }
}
