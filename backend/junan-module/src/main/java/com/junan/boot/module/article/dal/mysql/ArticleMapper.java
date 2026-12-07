package com.junan.boot.module.article.dal.mysql;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.article.controller.admin.vo.ArticlePageReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticlePageReqVO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 文章 Mapper
 */
@Mapper
public interface ArticleMapper extends BaseMapperX<ArticleDO> {

    /**
     * 管理端分页（含草稿）
     */
    default PageResult<ArticleDO> selectPage(ArticlePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ArticleDO>()
                .likeIfPresent(ArticleDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ArticleDO::getCategoryId, reqVO.getCategoryId())
                .eqIfPresent(ArticleDO::getIsPublished, reqVO.getIsPublished())
                .eqIfPresent(ArticleDO::getIsTop, reqVO.getIsTop())
                .betweenIfPresent(ArticleDO::getCreateTime, reqVO.getBeginTime(), reqVO.getEndTime())
                .orderByDesc(ArticleDO::getId));
    }

    /**
     * 前台已发布文章分页：按置顶 + 发布时间倒序
     *
     * @param reqVO     分页与筛选参数（categoryId/keyword 在此处理，tagId 由 service 转成 articleIds 传入）
     * @param articleIds 标签筛选命中的文章编号集合，null 表示不按标签过滤
     */
    default PageResult<ArticleDO> selectPublishedPage(AppArticlePageReqVO reqVO, Collection<Long> articleIds) {
        LambdaQueryWrapperX<ArticleDO> wrapper = new LambdaQueryWrapperX<ArticleDO>()
                .eq(ArticleDO::getIsPublished, 1)
                .eqIfPresent(ArticleDO::getCategoryId, reqVO.getCategoryId());
        if (articleIds != null) {
            wrapper.in(ArticleDO::getId, articleIds);
        }
        if (reqVO.getKeyword() != null && !reqVO.getKeyword().isEmpty()) {
            wrapper.and(w -> w.like(ArticleDO::getTitle, reqVO.getKeyword())
                    .or().like(ArticleDO::getSummary, reqVO.getKeyword()));
        }
        wrapper.orderByDesc(ArticleDO::getIsTop).orderByDesc(ArticleDO::getPublishTime);
        return selectPage(reqVO, wrapper);
    }

    default ArticleDO selectBySlug(String slug) {
        return selectOne(new LambdaQueryWrapperX<ArticleDO>()
                .eq(ArticleDO::getSlug, slug)
                .last("LIMIT 1"));
    }

    /**
     * 上一篇（发布时间更早的一篇已发布文章）
     */
    default ArticleDO selectPrevArticle(ArticleDO current) {
        return selectOne(new LambdaQueryWrapperX<ArticleDO>()
                .eq(ArticleDO::getIsPublished, 1)
                .lt(ArticleDO::getPublishTime, current.getPublishTime())
                .orderByDesc(ArticleDO::getPublishTime)
                .last("LIMIT 1"));
    }

    /**
     * 下一篇（发布时间更晚的一篇已发布文章）
     */
    default ArticleDO selectNextArticle(ArticleDO current) {
        return selectOne(new LambdaQueryWrapperX<ArticleDO>()
                .eq(ArticleDO::getIsPublished, 1)
                .gt(ArticleDO::getPublishTime, current.getPublishTime())
                .orderByAsc(ArticleDO::getPublishTime)
                .last("LIMIT 1"));
    }

    /**
     * 归档列表：全部已发布文章，按发布时间倒序
     */
    default List<ArticleDO> selectArchiveList() {
        return selectList(new LambdaQueryWrapperX<ArticleDO>()
                .eq(ArticleDO::getIsPublished, 1)
                .orderByDesc(ArticleDO::getPublishTime));
    }

    default Long countByCategoryId(Long categoryId) {
        return selectCount(ArticleDO::getCategoryId, categoryId);
    }

    /**
     * 浏览量 +1（SQL 自增，避免并发覆盖）
     */
    default void increaseViewCount(Long id) {
        update(null, new LambdaUpdateWrapper<ArticleDO>()
                .setSql("view_count = view_count + 1")
                .eq(ArticleDO::getId, id));
    }

    /**
     * 评论数增减（delta 可为负）
     */
    default void updateCommentCount(Long id, int delta) {
        update(null, new LambdaUpdateWrapper<ArticleDO>()
                .setSql("comment_count = GREATEST(comment_count + (" + delta + "), 0)")
                .eq(ArticleDO::getId, id));
    }

}
