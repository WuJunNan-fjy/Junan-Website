import request from '@/utils/request'

/** 获取含有已发布文章的标签列表 */
export const getTags = () => request.get('/junan/article-tag/list')
