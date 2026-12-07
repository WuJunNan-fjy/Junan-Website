import request from '@/utils/request'

/** 获取公开留言列表（仅已回复），type 可选 */
export const getMessageList = (type) =>
  request.get('/junan/message/list', { params: type ? { type } : {} })

/**
 * 提交留言
 * data: { type, nickname, contact, content, contentHtml, email }
 */
export const submitMessage = data => request.post('/junan/message/submit', data)
