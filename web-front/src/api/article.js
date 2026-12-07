import request from '@/utils/request'

/**
 * 文章相关（新后端 /junan/article）
 * 分页参数为 pageNo/pageSize，返回 PageResult { list, total }
 */

/** 已发布文章分页（支持 categoryId / tagId / keyword） */
export const getArticlePage = params =>
  request.get('/junan/article/list', {
    params: { pageNo: 1, pageSize: 10, ...params }
  })

/** 根据分类获取文章分页 */
export const getArticlesByCategory = (categoryId, pageNo = 1, pageSize = 10) =>
  getArticlePage({ categoryId, pageNo, pageSize })

/** 根据标签获取文章分页 */
export const getArticlesByTag = (tagId, pageNo = 1, pageSize = 10) =>
  getArticlePage({ tagId, pageNo, pageSize })

/** 根据 slug 获取文章详情（含上/下篇，浏览量 +1） */
export const getArticleBySlug = slug =>
  request.get('/junan/article/detail', { params: { slug } })

/** 文章归档（按年月分组） */
export const getArticleArchive = () => request.get('/junan/article/archive')

/** 文章搜索 */
export const searchArticles = (keyword, pageNo = 1, pageSize = 10) =>
  request.get('/junan/article/search', { params: { keyword, pageNo, pageSize } })
