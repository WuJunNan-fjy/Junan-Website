import request from '@/utils/request'

/** 根据文章ID获取已审核评论树 */
export const getCommentTree = articleId =>
  request.get('/junan/article-comment/list', { params: { articleId } })

/**
 * 提交评论（提交后需管理员审核）
 * data: { articleId, parentId, nickname, email, contact, content, isMarkdown, isSecret }
 */
export const submitComment = data => request.post('/junan/article-comment/submit', data)
