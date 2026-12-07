package com.junan.boot.module.bookmark.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategorySaveReqVO;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkCategoryRespVO;
import com.junan.boot.module.bookmark.dal.dataobject.BookmarkCategoryDO;
import com.junan.boot.module.bookmark.dal.mysql.BookmarkCategoryMapper;
import com.junan.boot.module.bookmark.dal.mysql.BookmarkMapper;
import com.junan.boot.module.bookmark.service.BookmarkCategoryService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.bookmark.enums.ErrorCodeConstants.BOOKMARK_CATEGORY_NAME_DUPLICATE;
import static com.junan.boot.module.bookmark.enums.ErrorCodeConstants.BOOKMARK_CATEGORY_NOT_EXISTS;

/**
 * 书签分类 Service 实现
 */
@Slf4j
@Service
@Validated
public class BookmarkCategoryServiceImpl implements BookmarkCategoryService {

    @Resource
    private BookmarkCategoryMapper bookmarkCategoryMapper;
    @Resource
    private BookmarkMapper bookmarkMapper;

    @Override
    public Long createCategory(BookmarkCategorySaveReqVO createReqVO) {
        validateNameUnique(null, createReqVO.getName());
        BookmarkCategoryDO category = BeanUtils.toBean(createReqVO, BookmarkCategoryDO.class);
        category.setId(null);
        if (category.getSort() == null) {
            category.setSort(0);
        }
        if (category.getIsVisible() == null) {
            category.setIsVisible(1);
        }
        bookmarkCategoryMapper.insert(category);
        return category.getId();
    }

    @Override
    public void updateCategory(BookmarkCategorySaveReqVO updateReqVO) {
        validateCategoryExists(updateReqVO.getId());
        validateNameUnique(updateReqVO.getId(), updateReqVO.getName());
        BookmarkCategoryDO category = BeanUtils.toBean(updateReqVO, BookmarkCategoryDO.class);
        bookmarkCategoryMapper.updateById(category);
    }

    @Override
    public void deleteCategory(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateCategoryExists);
        bookmarkCategoryMapper.deleteByIds(ids);
    }

    @Override
    public BookmarkCategoryRespVO getCategory(Long id) {
        BookmarkCategoryDO category = validateCategoryExists(id);
        BookmarkCategoryRespVO respVO = BeanUtils.toBean(category, BookmarkCategoryRespVO.class);
        respVO.setBookmarkCount(Math.toIntExact(bookmarkMapper.countByCategoryId(id)));
        return respVO;
    }

    @Override
    public PageResult<BookmarkCategoryRespVO> getCategoryPage(BookmarkCategoryPageReqVO pageReqVO) {
        PageResult<BookmarkCategoryDO> pageResult = bookmarkCategoryMapper.selectPage(pageReqVO);
        PageResult<BookmarkCategoryRespVO> result = BeanUtils.toBean(pageResult, BookmarkCategoryRespVO.class);
        // bookmarkCount 实时统计，避免冗余列漂移
        result.getList().forEach(item ->
                item.setBookmarkCount(Math.toIntExact(bookmarkMapper.countByCategoryId(item.getId()))));
        return result;
    }

    @Override
    public List<AppBookmarkCategoryRespVO> getCategoryPublicList() {
        List<BookmarkCategoryDO> list = bookmarkCategoryMapper.selectPublicList();
        return BeanUtils.toBean(list, AppBookmarkCategoryRespVO.class);
    }

    private BookmarkCategoryDO validateCategoryExists(Long id) {
        BookmarkCategoryDO category = bookmarkCategoryMapper.selectById(id);
        if (category == null) {
            throw exception(BOOKMARK_CATEGORY_NOT_EXISTS);
        }
        return category;
    }

    /**
     * 校验分类名称唯一（更新时排除自身）
     */
    private void validateNameUnique(Long excludeId, String name) {
        BookmarkCategoryDO exists = bookmarkCategoryMapper.selectByName(name);
        if (exists != null && !Objects.equals(exists.getId(), excludeId)) {
            throw exception(BOOKMARK_CATEGORY_NAME_DUPLICATE);
        }
    }

}
