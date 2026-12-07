package com.junan.boot.module.article.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.article.controller.admin.vo.ArticlePageReqVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleSaveReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleArchiveRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleDetailRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticlePageReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleRespVO;

import java.util.List;

public interface ArticleService {

    Long createArticle(ArticleSaveReqVO createReqVO);

    void updateArticle(ArticleSaveReqVO updateReqVO);

    /**
     * 批量删除文章（级联删除标签关系）
     */
    void deleteArticle(List<Long> ids);

    ArticleRespVO getArticle(Long id);

    PageResult<ArticleRespVO> getArticlePage(ArticlePageReqVO pageReqVO);

    /**
     * 发布/取消发布（首次发布时写入发布时间）
     */
    void publishArticle(Long id, Integer isPublished);

    /**
     * 置顶/取消置顶
     */
    void topArticle(Long id, Integer isTop);

    // ========== App 前台 ==========

    /**
     * 已发布文章分页（支持 categoryId/tagId/keyword 筛选，按置顶 + 发布时间倒序）
     */
    PageResult<AppArticleRespVO> getPublishedArticlePage(AppArticlePageReqVO pageReqVO);

    /**
     * 按 slug 获取文章详情（浏览量 +1，含上一篇/下一篇）
     */
    AppArticleDetailRespVO getArticleDetailBySlug(String slug);

    /**
     * 归档列表（已发布文章按年/月分组）
     */
    List<AppArticleArchiveRespVO> getArticleArchive();

}
