import { trackPageView } from '@/utils/tracker'

/**
 * 新后端已无访客指纹体系，统一改为页面浏览埋点。
 * 保留旧工程的函数名，Home / CV 页面可原样调用。
 */
export const recordVisitor = () => trackPageView()

export const recordVisitorAPI = recordVisitor
