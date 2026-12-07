package com.junan.boot.module.article.service;

import com.junan.boot.module.article.controller.admin.vo.ArticleCategoryRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategorySaveReqVO;

import java.util.List;

public interface ArticleCategoryService {

    Long createCategory(ArticleCategorySaveReqVO createReqVO);

    void updateCategory(ArticleCategorySaveReqVO updateReqVO);

    /**
     * 批量删除分类
     */
    void deleteCategory(List<Long> ids);

    ArticleCategoryRespVO getCategory(Long id);

    /**
     * 全部分类（按 sort 升序，articleCount 实时统计）
     */
    List<ArticleCategoryRespVO> getCategoryList();

    /**
     * 访客端：仅返回含有已发布文章的分类（按 sort 升序）
     */
    List<ArticleCategoryRespVO> getPublishedCategoryList();

}
