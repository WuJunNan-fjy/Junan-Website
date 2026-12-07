/**
 * 统一日期格式化
 * 兼容后端返回的毫秒时间戳（number）、ISO 字符串（'2026-09-10T08:00:00'）、'yyyy-MM-dd' 与 Date 对象
 */

const pad = n => String(n).padStart(2, '0')

const toDate = d => {
  if (d === null || d === undefined || d === '') return null
  if (d instanceof Date) return d
  if (typeof d === 'number') return new Date(d)
  // Jackson 可能把 LocalDate 序列化为 [2020, 7, 1]、LocalDateTime 为 [2020, 7, 1, 10, 0]
  if (Array.isArray(d)) {
    const [y, m = 1, day = 1, h = 0, min = 0, s = 0] = d
    return new Date(y, m - 1, day, h, min, s)
  }
  // iOS 对 'yyyy-MM-dd HH:mm:ss' 不兼容，统一替换为 T
  const str = typeof d === 'string' ? d.replace(' ', 'T') : d
  const date = new Date(str)
  return Number.isNaN(date.getTime()) ? null : date
}

/** 格式化为 YYYY-MM-DD HH:mm */
export const formatDateTime = d => {
  const date = toDate(d)
  if (!date) return ''
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())} ${pad(date.getHours())}:${pad(date.getMinutes())}`
}

/** 格式化为 YYYY-MM-DD */
export const formatDate = d => {
  const date = toDate(d)
  if (!date) return ''
  return `${date.getFullYear()}-${pad(date.getMonth() + 1)}-${pad(date.getDate())}`
}

/** 取“日”（DD） */
export const formatDay = d => {
  const date = toDate(d)
  return date ? pad(date.getDate()) : ''
}
