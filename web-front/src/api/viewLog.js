import request from '@/utils/request'

/** 页面浏览埋点（公开接口，无需登录） */
export const trackView = data => request.post('/junan/view-log/track', data)
