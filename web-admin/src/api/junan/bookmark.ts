import request from '@/config/axios'

/** 分页参数 */
export interface PageParam {
  pageNo?: number
  pageSize?: number
}

// ==================== 书签 ====================

/** 书签 VO */
export interface BookmarkVO {
  id: number
  title: string
  url: string
  iconUrl: string
  description: string
  categoryId: number
  categoryName?: string
  sort: number
  isVisible: number
  createTime: Date
}

/** 书签分页查询参数 */
export interface BookmarkPageReqVO extends PageParam {
  keyword?: string
  categoryId?: number
  isVisible?: number
}

/** 书签新增/修改参数 */
export interface BookmarkSaveReqVO {
  id?: number
  title: string
  url: string
  iconUrl?: string
  description?: string
  categoryId?: number
  sort?: number
  isVisible?: number
}

// 书签分页
export const getBookmarkPage = (params: BookmarkPageReqVO) => {
  return request.get({ url: '/junan/bookmark/page', params })
}

// 书签详情
export const getBookmark = (id: number) => {
  return request.get({ url: '/junan/bookmark/get?id=' + id })
}

// 新增书签
export const createBookmark = (data: BookmarkSaveReqVO) => {
  return request.post({ url: '/junan/bookmark/create', data })
}

// 修改书签
export const updateBookmark = (data: BookmarkSaveReqVO) => {
  return request.put({ url: '/junan/bookmark/update', data })
}

// 批量删除书签
export const deleteBookmark = (ids: number[]) => {
  return request.delete({ url: '/junan/bookmark/delete?ids=' + ids.join(',') })
}

// ==================== 书签分类 ====================

/** 书签分类 VO */
export interface BookmarkCategoryVO {
  id: number
  name: string
  description: string
  sort: number
  isVisible: number
  bookmarkCount: number
  createTime: Date
}

/** 书签分类分页查询参数 */
export interface BookmarkCategoryPageReqVO extends PageParam {
  name?: string
  isVisible?: number
}

/** 书签分类新增/修改参数 */
export interface BookmarkCategorySaveReqVO {
  id?: number
  name: string
  description?: string
  sort?: number
  isVisible?: number
}

// 书签分类分页
export const getBookmarkCategoryPage = (params: BookmarkCategoryPageReqVO) => {
  return request.get({ url: '/junan/bookmark-category/page', params })
}

// 书签分类详情
export const getBookmarkCategory = (id: number) => {
  return request.get({ url: '/junan/bookmark-category/get?id=' + id })
}

// 新增书签分类
export const createBookmarkCategory = (data: BookmarkCategorySaveReqVO) => {
  return request.post({ url: '/junan/bookmark-category/create', data })
}

// 修改书签分类
export const updateBookmarkCategory = (data: BookmarkCategorySaveReqVO) => {
  return request.put({ url: '/junan/bookmark-category/update', data })
}

// 批量删除书签分类
export const deleteBookmarkCategory = (ids: number[]) => {
  return request.delete({ url: '/junan/bookmark-category/delete?ids=' + ids.join(',') })
}
