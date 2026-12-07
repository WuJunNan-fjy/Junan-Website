package com.junan.boot.module.bookmark.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkPageReqVO;
import com.junan.boot.module.bookmark.dal.dataobject.BookmarkDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 书签 Mapper
 */
@Mapper
public interface BookmarkMapper extends BaseMapperX<BookmarkDO> {

    default PageResult<BookmarkDO> selectPage(BookmarkPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BookmarkDO>()
                .likeIfPresent(BookmarkDO::getTitle, reqVO.getKeyword())
                .eqIfPresent(BookmarkDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(BookmarkDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(BookmarkDO::getSort)
                .orderByDesc(BookmarkDO::getId));
    }

    /**
     * 查询公开可见的书签列表（按 sort 升序）
     *
     * @param categoryId 分类编号，可为空
     */
    default List<BookmarkDO> selectPublicList(Long categoryId) {
        return selectList(new LambdaQueryWrapperX<BookmarkDO>()
                .eqIfPresent(BookmarkDO::getCategoryId, categoryId)
                .eq(BookmarkDO::getIsVisible, 1)
                .orderByAsc(BookmarkDO::getSort)
                .orderByDesc(BookmarkDO::getId));
    }

    /**
     * 统计某分类下的书签数量
     */
    default Long countByCategoryId(Long categoryId) {
        return selectCount(BookmarkDO::getCategoryId, categoryId);
    }

}
