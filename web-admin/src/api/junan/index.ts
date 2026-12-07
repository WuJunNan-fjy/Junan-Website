import request from '@/config/axios'

/** 分页参数（芋道 PageParam，mini 版无现成类型，这里内联定义） */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

/** 留言 VO */
export interface MessageVO {
  id: number
  type: string
  nickname: string
  contact: string
  content: string
  contentHtml: string
  status: number
  reply: string
  replyHtml: string
  ip: string
  email: string
  os: string
  browser: string
  address: string
  createTime: Date
}

/** 留言分页查询参数 */
export interface MessagePageReqVO extends PageParam {
  type?: string
  nickname?: string
  status?: number
  beginTime?: string
  endTime?: string
}

/** 访客提交留言参数 */
export interface MessageSubmitReqVO {
  type?: string
  nickname?: string
  contact?: string
  content: string
  contentHtml?: string
  email?: string
}

/** 管理员回复留言参数 */
export interface MessageReplyReqVO {
  id: number
  reply: string
  replyHtml?: string
}

// 管理端：留言分页
export const getMessagePage = (params: MessagePageReqVO) => {
  return request.get({ url: '/junan/message/page', params })
}

// 管理端：回复留言
export const replyMessage = (data: MessageReplyReqVO) => {
  return request.put({ url: '/junan/message/reply', data })
}

// 管理端：批量删除留言
export const deleteMessage = (ids: number[]) => {
  return request.delete({ url: '/junan/message?ids=' + ids.join(',') })
}

// 管理端：标记已读
export const updateMessageReaded = (ids: number[]) => {
  return request.put({ url: '/junan/message/update-readed?ids=' + ids.join(',') })
}

// 访客端：提交留言（公开，无需登录）
export const submitMessage = (data: MessageSubmitReqVO) => {
  return request.post({ url: '/junan/message/submit', data })
}

// 访客端：公开留言列表（已回复）
export const getMessagePublicList = (type?: string) => {
  return request.get({ url: '/junan/message/list', params: { type } })
}
