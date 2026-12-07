package com.junan.boot.module.article.dal.mysql;

import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.article.dal.dataobject.ArticleTagDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文章标签 Mapper
 */
@Mapper
public interface ArticleTagMapper extends BaseMapperX<ArticleTagDO> {

    default List<ArticleTagDO> selectListAll() {
        return selectList(new LambdaQueryWrapperX<ArticleTagDO>()
                .orderByAsc(ArticleTagDO::getId));
    }

    default ArticleTagDO selectByName(String name) {
        return selectOne(new LambdaQueryWrapperX<ArticleTagDO>()
                .eq(ArticleTagDO::getName, name)
                .last("LIMIT 1"));
    }

}
