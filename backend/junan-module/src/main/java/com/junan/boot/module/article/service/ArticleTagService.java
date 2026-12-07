package com.junan.boot.module.article.service;

import com.junan.boot.module.article.controller.admin.vo.ArticleTagRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagSaveReqVO;

import java.util.List;

public interface ArticleTagService {

    Long createTag(ArticleTagSaveReqVO createReqVO);

    void updateTag(ArticleTagSaveReqVO updateReqVO);

    /**
     * 批量删除标签（级联删除文章-标签关系）
     */
    void deleteTag(List<Long> ids);

    ArticleTagRespVO getTag(Long id);

    /**
     * 全部标签（articleCount 实时统计）
     */
    List<ArticleTagRespVO> getTagList();

    /**
     * 访客端：仅返回含有已发布文章的标签
     */
    List<ArticleTagRespVO> getPublishedTagList();

}
