package com.junan.boot.module.article.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentPageReqVO;
import com.junan.boot.module.article.dal.dataobject.ArticleCommentDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文章评论 Mapper
 */
@Mapper
public interface ArticleCommentMapper extends BaseMapperX<ArticleCommentDO> {

    /**
     * 管理端分页（含未审核）
     */
    default PageResult<ArticleCommentDO> selectPage(ArticleCommentPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ArticleCommentDO>()
                .eqIfPresent(ArticleCommentDO::getArticleId, reqVO.getArticleId())
                .likeIfPresent(ArticleCommentDO::getNickname, reqVO.getNickname())
                .eqIfPresent(ArticleCommentDO::getIsApproved, reqVO.getIsApproved())
                .betweenIfPresent(ArticleCommentDO::getCreateTime, reqVO.getBeginTime(), reqVO.getEndTime())
                .orderByDesc(ArticleCommentDO::getId));
    }

    /**
     * 某文章已审核通过的评论列表（供前台组装评论树）
     */
    default List<ArticleCommentDO> selectApprovedListByArticleId(Long articleId) {
        return selectList(new LambdaQueryWrapperX<ArticleCommentDO>()
                .eq(ArticleCommentDO::getArticleId, articleId)
                .eq(ArticleCommentDO::getIsApproved, 1)
                .orderByAsc(ArticleCommentDO::getId));
    }

    /**
     * 统计某根评论下已审核的子评论数
     */
    default Long countApprovedByRootId(Long rootId) {
        return selectCount(new LambdaQueryWrapperX<ArticleCommentDO>()
                .eq(ArticleCommentDO::getRootId, rootId)
                .eq(ArticleCommentDO::getIsApproved, 1));
    }

}
