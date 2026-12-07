import request from '@/config/axios'

/** 分页参数 */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

// ==================== 浏览日志 ====================

/** 浏览日志 VO */
export interface ViewLogVO {
  id: number
  pagePath: string
  pageTitle: string
  referer: string
  ip: string
  address: string
  os: string
  browser: string
  createTime: Date
}

/** 浏览日志分页查询参数 */
export interface ViewLogPageReqVO extends PageParam {
  pagePath?: string
  beginTime?: string
  endTime?: string
}

// 浏览日志分页
export const getViewLogPage = (params: ViewLogPageReqVO) => {
  return request.get({ url: '/junan/view-log/page', params })
}

// 批量删除浏览日志
export const deleteViewLog = (ids: number[]) => {
  return request.delete({ url: '/junan/view-log/delete?ids=' + ids.join(',') })
}

// ==================== 数据报表 ====================

/** 每日 PV VO */
export interface DailyViewCountVO {
  date: string
  count: number
}

/** 报表总览 VO */
export interface ReportOverviewVO {
  articleTotalCount: number
  articlePublishedCount: number
  commentTotalCount: number
  messageTotalCount: number
  totalViewCount: number
  todayViewCount: number
  viewTrend: DailyViewCountVO[]
}

/** 省份分布 VO */
export interface ProvinceCountVO {
  province: string
  count: number
}

/** 文章浏览排行 VO */
export interface ArticleViewTopVO {
  id: number
  title: string
  viewCount: number
}

// 报表总览
export const getReportOverview = () => {
  return request.get({ url: '/junan/report/overview' })
}

// 省份分布（近 30 天）
export const getProvinceDistribution = () => {
  return request.get({ url: '/junan/report/province-distribution' })
}

// 文章浏览量排行 Top10
export const getArticleViewTop10 = () => {
  return request.get({ url: '/junan/report/article-view-top10' })
}
