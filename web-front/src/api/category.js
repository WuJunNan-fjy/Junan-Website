import request from '@/utils/request'

/** 获取含有已发布文章的分类列表 */
export const getCategories = () => request.get('/junan/article-category/list')
