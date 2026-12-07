import request from '@/config/axios'

/** 分页参数 */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

// ==================== 音乐 ====================

/** 音乐 VO */
export interface MusicVO {
  id: number
  title: string
  artist: string
  duration: number
  coverImage: string
  musicUrl: string
  lyricUrl: string
  hasLyric: number
  lyricType: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 音乐分页查询参数 */
export interface MusicPageReqVO extends PageParam {
  title?: string
  artist?: string
  isVisible?: number
}

/** 音乐新增/修改参数 */
export interface MusicSaveReqVO {
  id?: number
  title: string
  artist?: string
  duration?: number
  coverImage?: string
  musicUrl: string
  lyricUrl?: string
  hasLyric?: number
  lyricType?: string
  sort?: number
  isVisible?: number
}

// 音乐分页
export const getMusicPage = (params: MusicPageReqVO) => {
  return request.get({ url: '/junan/music/page', params })
}

// 音乐详情
export const getMusic = (id: number) => {
  return request.get({ url: '/junan/music/get?id=' + id })
}

// 新增音乐
export const createMusic = (data: MusicSaveReqVO) => {
  return request.post({ url: '/junan/music/create', data })
}

// 修改音乐
export const updateMusic = (data: MusicSaveReqVO) => {
  return request.put({ url: '/junan/music/update', data })
}

// 批量删除音乐
export const deleteMusic = (ids: number[]) => {
  return request.delete({ url: '/junan/music/delete?ids=' + ids.join(',') })
}

// ==================== 友情链接 ====================

/** 友链 VO */
export interface FriendLinkVO {
  id: number
  name: string
  url: string
  avatarUrl: string
  description: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 友链分页查询参数 */
export interface FriendLinkPageReqVO extends PageParam {
  name?: string
  isVisible?: number
}

/** 友链新增/修改参数 */
export interface FriendLinkSaveReqVO {
  id?: number
  name: string
  url: string
  avatarUrl?: string
  description?: string
  sort?: number
  isVisible?: number
}

// 友链分页
export const getFriendLinkPage = (params: FriendLinkPageReqVO) => {
  return request.get({ url: '/junan/friend-link/page', params })
}

// 友链详情
export const getFriendLink = (id: number) => {
  return request.get({ url: '/junan/friend-link/get?id=' + id })
}

// 新增友链
export const createFriendLink = (data: FriendLinkSaveReqVO) => {
  return request.post({ url: '/junan/friend-link/create', data })
}

// 修改友链
export const updateFriendLink = (data: FriendLinkSaveReqVO) => {
  return request.put({ url: '/junan/friend-link/update', data })
}

// 批量删除友链
export const deleteFriendLink = (ids: number[]) => {
  return request.delete({ url: '/junan/friend-link/delete?ids=' + ids.join(',') })
}

// ==================== 系统配置 ====================

/** 系统配置 VO */
export interface SystemConfigVO {
  id: number
  configKey: string
  configValue: string
  configType: string
  description: string
  updateTime: Date
}

/** 系统配置保存参数 */
export interface SystemConfigSaveReqVO {
  id?: number
  configKey: string
  configValue?: string
  configType?: string
  description?: string
}

// 系统配置列表（可按类型过滤）
export const getSystemConfigList = (configType?: string) => {
  return request.get({ url: '/junan/system-config/list', params: { configType } })
}

// 批量保存系统配置（按 key，不存在则新增）
export const updateSystemConfigBatch = (data: SystemConfigSaveReqVO[]) => {
  return request.put({ url: '/junan/system-config/update-batch', data })
}

// ==================== RSS 订阅 ====================

/** RSS 订阅 VO */
export interface RssSubscriptionVO {
  id: number
  nickname: string
  email: string
  isActive: number
  createTime: Date
}

/** RSS 订阅分页查询参数 */
export interface RssSubscriptionPageReqVO extends PageParam {
  nickname?: string
  email?: string
  isActive?: number
}

// RSS 订阅分页
export const getRssSubscriptionPage = (params: RssSubscriptionPageReqVO) => {
  return request.get({ url: '/junan/rss-subscription/page', params })
}

// 批量删除 RSS 订阅
export const deleteRssSubscription = (ids: number[]) => {
  return request.delete({ url: '/junan/rss-subscription/delete?ids=' + ids.join(',') })
}
