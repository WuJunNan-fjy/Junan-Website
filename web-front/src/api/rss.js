import request from '@/utils/request'

/** 添加 RSS 订阅（按邮箱去重） */
export const addSubscription = data =>
  request.post('/junan/rss-subscription/subscribe', data)
