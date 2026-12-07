package com.junan.boot.module.article.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentPageReqVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentUpdateReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentSubmitReqVO;

import java.util.List;

public interface ArticleCommentService {

    PageResult<ArticleCommentRespVO> getCommentPage(ArticleCommentPageReqVO pageReqVO);

    /**
     * 审核评论（通过/驳回），评论数随审核状态联动维护
     */
    void updateComment(ArticleCommentUpdateReqVO reqVO);

    /**
     * 批量删除评论（根评论级联删除子评论，评论数联动维护）
     */
    void deleteComment(List<Long> ids);

    // ========== App 前台 ==========

    /**
     * 提交评论/回复（默认待审核）
     */
    Long submitComment(AppArticleCommentSubmitReqVO reqVO);

    /**
     * 某文章已审核评论树（根评论 rootId=0，子评论挂 children）
     */
    List<AppArticleCommentRespVO> getCommentTree(Long articleId);

}
