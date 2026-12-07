import request from '@/config/axios'

/** 分页参数 */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

/** 文章 VO */
export interface ArticleVO {
  id: number
  title: string
  slug: string
  summary: string
  coverImage: string
  contentMarkdown: string
  contentHtml: string
  categoryId: number
  categoryName: string
  tagIds: number[]
  viewCount: number
  likeCount: number
  commentCount: number
  wordCount: number
  readingTime: number
  isPublished: number
  isTop: number
  publishTime: Date
  createTime: Date
}

/** 文章分页查询参数 */
export interface ArticlePageReqVO extends PageParam {
  title?: string
  categoryId?: number
  isPublished?: number
  isTop?: number
  beginTime?: string
  endTime?: string
}

/** 文章新增/修改参数 */
export interface ArticleSaveReqVO {
  id?: number
  title: string
  slug?: string
  summary?: string
  coverImage?: string
  contentMarkdown?: string
  contentHtml?: string
  categoryId?: number
  tagIds?: number[]
  isPublished?: number
  isTop?: number
}

/** 文章发布/取消发布参数 */
export interface ArticlePublishReqVO {
  id: number
  isPublished: number
}

/** 文章置顶/取消置顶参数 */
export interface ArticleTopReqVO {
  id: number
  isTop: number
}

// 文章分页
export const getArticlePage = (params: ArticlePageReqVO) => {
  return request.get({ url: '/junan/article/page', params })
}

// 文章详情
export const getArticle = (id: number) => {
  return request.get({ url: '/junan/article/get?id=' + id })
}

// 新增文章
export const createArticle = (data: ArticleSaveReqVO) => {
  return request.post({ url: '/junan/article/create', data })
}

// 修改文章
export const updateArticle = (data: ArticleSaveReqVO) => {
  return request.put({ url: '/junan/article/update', data })
}

// 批量删除文章
export const deleteArticle = (ids: number[]) => {
  return request.delete({ url: '/junan/article/delete?ids=' + ids.join(',') })
}

// 发布/取消发布文章
export const publishArticle = (data: ArticlePublishReqVO) => {
  return request.put({ url: '/junan/article/publish', data })
}

// 置顶/取消置顶文章
export const topArticle = (data: ArticleTopReqVO) => {
  return request.put({ url: '/junan/article/top', data })
}

/** 文章分类 VO */
export interface ArticleCategoryVO {
  id: number
  name: string
  slug: string
  description: string
  sort: number
  articleCount: number
  createTime: Date
}

/** 文章分类新增/修改参数 */
export interface ArticleCategorySaveReqVO {
  id?: number
  name: string
  slug?: string
  description?: string
  sort?: number
}

// 全部分类列表（下拉用，按 sort 升序）
export const getArticleCategoryList = () => {
  return request.get({ url: '/junan/article-category/list' })
}

// 分类详情
export const getArticleCategory = (id: number) => {
  return request.get({ url: '/junan/article-category/get?id=' + id })
}

// 新增分类
export const createArticleCategory = (data: ArticleCategorySaveReqVO) => {
  return request.post({ url: '/junan/article-category/create', data })
}

// 修改分类
export const updateArticleCategory = (data: ArticleCategorySaveReqVO) => {
  return request.put({ url: '/junan/article-category/update', data })
}

// 批量删除分类
export const deleteArticleCategory = (ids: number[]) => {
  return request.delete({ url: '/junan/article-category/delete?ids=' + ids.join(',') })
}

/** 文章标签 VO */
export interface ArticleTagVO {
  id: number
  name: string
  slug: string
  articleCount: number
  createTime: Date
}

/** 文章标签新增/修改参数 */
export interface ArticleTagSaveReqVO {
  id?: number
  name: string
  slug?: string
}

// 全部标签列表（下拉用）
export const getArticleTagList = () => {
  return request.get({ url: '/junan/article-tag/list' })
}

// 标签详情
export const getArticleTag = (id: number) => {
  return request.get({ url: '/junan/article-tag/get?id=' + id })
}

// 新增标签
export const createArticleTag = (data: ArticleTagSaveReqVO) => {
  return request.post({ url: '/junan/article-tag/create', data })
}

// 修改标签
export const updateArticleTag = (data: ArticleTagSaveReqVO) => {
  return request.put({ url: '/junan/article-tag/update', data })
}

// 批量删除标签
export const deleteArticleTag = (ids: number[]) => {
  return request.delete({ url: '/junan/article-tag/delete?ids=' + ids.join(',') })
}

/** 文章评论 VO */
export interface ArticleCommentVO {
  id: number
  articleId: number
  rootId: number
  parentId: number
  parentNickname: string
  content: string
  contentHtml: string
  nickname: string
  email: string
  contact: string
  location: string
  os: string
  browser: string
  isApproved: number
  isSecret: number
  isAdminReply: number
  createTime: Date
}

/** 文章评论分页查询参数 */
export interface ArticleCommentPageReqVO extends PageParam {
  articleId?: number
  nickname?: string
  isApproved?: number
  beginTime?: string
  endTime?: string
}

/** 文章评论审核参数 */
export interface ArticleCommentUpdateReqVO {
  id: number
  isApproved: number
}

// 评论分页
export const getArticleCommentPage = (params: ArticleCommentPageReqVO) => {
  return request.get({ url: '/junan/article-comment/page', params })
}

// 审核评论（通过/拒绝）
export const updateArticleComment = (data: ArticleCommentUpdateReqVO) => {
  return request.put({ url: '/junan/article-comment/update', data })
}

// 批量删除评论
export const deleteArticleComment = (ids: number[]) => {
  return request.delete({ url: '/junan/article-comment/delete?ids=' + ids.join(',') })
}
