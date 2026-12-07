package com.junan.boot.module.bookmark.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategorySaveReqVO;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkCategoryRespVO;

import java.util.List;

/**
 * 书签分类 Service 接口
 */
public interface BookmarkCategoryService {

    Long createCategory(BookmarkCategorySaveReqVO createReqVO);

    void updateCategory(BookmarkCategorySaveReqVO updateReqVO);

    void deleteCategory(List<Long> ids);

    BookmarkCategoryRespVO getCategory(Long id);

    PageResult<BookmarkCategoryRespVO> getCategoryPage(BookmarkCategoryPageReqVO pageReqVO);

    /**
     * 获得公开可见的分类列表（按 sort 排序）
     */
    List<AppBookmarkCategoryRespVO> getCategoryPublicList();

}
