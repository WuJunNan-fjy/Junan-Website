package com.junan.boot.module.bookmark.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkSaveReqVO;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkRespVO;
import com.junan.boot.module.bookmark.dal.dataobject.BookmarkDO;
import com.junan.boot.module.bookmark.dal.mysql.BookmarkMapper;
import com.junan.boot.module.bookmark.service.BookmarkService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.bookmark.enums.ErrorCodeConstants.BOOKMARK_NOT_EXISTS;

/**
 * 书签 Service 实现
 */
@Slf4j
@Service
@Validated
public class BookmarkServiceImpl implements BookmarkService {

    @Resource
    private BookmarkMapper bookmarkMapper;

    @Override
    public Long createBookmark(BookmarkSaveReqVO createReqVO) {
        BookmarkDO bookmark = BeanUtils.toBean(createReqVO, BookmarkDO.class);
        bookmark.setId(null);
        if (bookmark.getSort() == null) {
            bookmark.setSort(0);
        }
        if (bookmark.getIsVisible() == null) {
            bookmark.setIsVisible(1);
        }
        bookmarkMapper.insert(bookmark);
        return bookmark.getId();
    }

    @Override
    public void updateBookmark(BookmarkSaveReqVO updateReqVO) {
        validateBookmarkExists(updateReqVO.getId());
        BookmarkDO bookmark = BeanUtils.toBean(updateReqVO, BookmarkDO.class);
        bookmarkMapper.updateById(bookmark);
    }

    @Override
    public void deleteBookmark(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateBookmarkExists);
        bookmarkMapper.deleteByIds(ids);
    }

    @Override
    public BookmarkRespVO getBookmark(Long id) {
        return BeanUtils.toBean(validateBookmarkExists(id), BookmarkRespVO.class);
    }

    @Override
    public PageResult<BookmarkRespVO> getBookmarkPage(BookmarkPageReqVO pageReqVO) {
        PageResult<BookmarkDO> pageResult = bookmarkMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, BookmarkRespVO.class);
    }

    @Override
    public List<AppBookmarkRespVO> getBookmarkPublicList(Long categoryId) {
        List<BookmarkDO> list = bookmarkMapper.selectPublicList(categoryId);
        return BeanUtils.toBean(list, AppBookmarkRespVO.class);
    }

    private BookmarkDO validateBookmarkExists(Long id) {
        BookmarkDO bookmark = bookmarkMapper.selectById(id);
        if (bookmark == null) {
            throw exception(BOOKMARK_NOT_EXISTS);
        }
        return bookmark;
    }

}
