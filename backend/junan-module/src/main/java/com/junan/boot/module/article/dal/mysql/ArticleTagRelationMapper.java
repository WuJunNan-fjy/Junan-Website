package com.junan.boot.module.article.dal.mysql;

import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.article.dal.dataobject.ArticleTagRelationDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 文章-标签关联 Mapper
 */
@Mapper
public interface ArticleTagRelationMapper extends BaseMapperX<ArticleTagRelationDO> {

    default List<ArticleTagRelationDO> selectListByArticleId(Long articleId) {
        return selectList(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .eq(ArticleTagRelationDO::getArticleId, articleId));
    }

    default List<ArticleTagRelationDO> selectListByArticleIds(Collection<Long> articleIds) {
        return selectList(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .inIfPresent(ArticleTagRelationDO::getArticleId, articleIds));
    }

    default List<ArticleTagRelationDO> selectListByTagId(Long tagId) {
        return selectList(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .eq(ArticleTagRelationDO::getTagId, tagId));
    }

    default void deleteByArticleId(Long articleId) {
        delete(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .eq(ArticleTagRelationDO::getArticleId, articleId));
    }

    default void deleteByArticleIds(Collection<Long> articleIds) {
        delete(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .inIfPresent(ArticleTagRelationDO::getArticleId, articleIds));
    }

    default void deleteByTagId(Long tagId) {
        delete(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .eq(ArticleTagRelationDO::getTagId, tagId));
    }

    default void deleteByTagIds(Collection<Long> tagIds) {
        delete(new LambdaQueryWrapperX<ArticleTagRelationDO>()
                .inIfPresent(ArticleTagRelationDO::getTagId, tagIds));
    }

}
