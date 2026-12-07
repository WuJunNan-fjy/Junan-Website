import { trackView } from '@/api/viewLog'

// 同一路由不重复埋点（全站首次进入 + 每次路由切换）
let lastPath = ''

/** 上报当前页面浏览（替代旧访客指纹记录），始终返回 Promise 以兼容旧调用链 */
export const trackPageView = () => {
  const pagePath = window.location.pathname + window.location.search
  if (pagePath === lastPath) return Promise.resolve()
  lastPath = pagePath
  return trackView({
    pagePath,
    pageTitle: document.title,
    referer: document.referrer || ''
  }).catch(() => {
    // 埋点失败静默处理，不影响页面
  })
}
