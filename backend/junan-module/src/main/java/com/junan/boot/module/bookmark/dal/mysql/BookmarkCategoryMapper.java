package com.junan.boot.module.bookmark.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryPageReqVO;
import com.junan.boot.module.bookmark.dal.dataobject.BookmarkCategoryDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 书签分类 Mapper
 */
@Mapper
public interface BookmarkCategoryMapper extends BaseMapperX<BookmarkCategoryDO> {

    default PageResult<BookmarkCategoryDO> selectPage(BookmarkCategoryPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BookmarkCategoryDO>()
                .likeIfPresent(BookmarkCategoryDO::getName, reqVO.getName())
                .eqIfPresent(BookmarkCategoryDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(BookmarkCategoryDO::getSort)
                .orderByDesc(BookmarkCategoryDO::getId));
    }

    /**
     * 查询公开可见的分类列表（按 sort 升序）
     */
    default List<BookmarkCategoryDO> selectPublicList() {
        return selectList(new LambdaQueryWrapperX<BookmarkCategoryDO>()
                .eq(BookmarkCategoryDO::getIsVisible, 1)
                .orderByAsc(BookmarkCategoryDO::getSort)
                .orderByDesc(BookmarkCategoryDO::getId));
    }

    /**
     * 按名称查询分类（用于唯一性校验）
     */
    default BookmarkCategoryDO selectByName(String name) {
        return selectFirstOne(BookmarkCategoryDO::getName, name);
    }

}
