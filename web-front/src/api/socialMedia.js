import request from '@/utils/request'

/** 获取可见社交账号列表 */
export const getSocialMediaList = () => request.get('/junan/social-media/list')

/** 兼容旧 Home 工程命名 */
export const getSocialMediaAPI = getSocialMediaList
