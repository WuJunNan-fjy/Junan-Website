import request from '@/utils/request'

/** 获取可见书签分类 */
export const getBookmarkCategories = () => request.get('/junan/bookmark/categories')

/** 获取可见书签列表（可按分类过滤） */
export const getBookmarkList = (categoryId) =>
  request.get('/junan/bookmark/list', {
    params: categoryId ? { categoryId } : {}
  })
