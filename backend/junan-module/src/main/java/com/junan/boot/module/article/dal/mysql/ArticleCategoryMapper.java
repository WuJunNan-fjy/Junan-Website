package com.junan.boot.module.article.dal.mysql;

import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.article.dal.dataobject.ArticleCategoryDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文章分类 Mapper
 */
@Mapper
public interface ArticleCategoryMapper extends BaseMapperX<ArticleCategoryDO> {

    /**
     * 全部分类，按 sort 升序
     */
    default List<ArticleCategoryDO> selectListBySort() {
        return selectList(new LambdaQueryWrapperX<ArticleCategoryDO>()
                .orderByAsc(ArticleCategoryDO::getSort)
                .orderByAsc(ArticleCategoryDO::getId));
    }

    default ArticleCategoryDO selectByName(String name) {
        return selectOne(new LambdaQueryWrapperX<ArticleCategoryDO>()
                .eq(ArticleCategoryDO::getName, name)
                .last("LIMIT 1"));
    }

}
