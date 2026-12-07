package com.junan.boot.module.bookmark.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkSaveReqVO;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkRespVO;

import java.util.List;

/**
 * 书签 Service 接口
 */
public interface BookmarkService {

    Long createBookmark(BookmarkSaveReqVO createReqVO);

    void updateBookmark(BookmarkSaveReqVO updateReqVO);

    void deleteBookmark(List<Long> ids);

    BookmarkRespVO getBookmark(Long id);

    PageResult<BookmarkRespVO> getBookmarkPage(BookmarkPageReqVO pageReqVO);

    /**
     * 获得公开可见的书签列表（按 sort 排序，仅可见）
     */
    List<AppBookmarkRespVO> getBookmarkPublicList(Long categoryId);

}
