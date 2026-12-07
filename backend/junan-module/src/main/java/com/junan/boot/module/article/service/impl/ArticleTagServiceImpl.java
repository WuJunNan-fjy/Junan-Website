package com.junan.boot.module.article.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagSaveReqVO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.dataobject.ArticleTagDO;
import com.junan.boot.module.article.dal.dataobject.ArticleTagRelationDO;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import com.junan.boot.module.article.dal.mysql.ArticleTagMapper;
import com.junan.boot.module.article.dal.mysql.ArticleTagRelationMapper;
import com.junan.boot.module.article.service.ArticleTagService;
import com.junan.boot.module.article.util.ArticleUtils;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.TAG_NAME_DUPLICATE;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.TAG_NOT_EXISTS;

/**
 * 文章标签 Service 实现
 */
@Slf4j
@Service
@Validated
public class ArticleTagServiceImpl implements ArticleTagService {

    @Resource
    private ArticleTagMapper articleTagMapper;
    @Resource
    private ArticleTagRelationMapper articleTagRelationMapper;
    @Resource
    private ArticleMapper articleMapper;

    @Override
    public Long createTag(ArticleTagSaveReqVO createReqVO) {
        validateNameUnique(null, createReqVO.getName());
        ArticleTagDO tag = BeanUtils.toBean(createReqVO, ArticleTagDO.class);
        tag.setId(null);
        if (StrUtil.isBlank(tag.getSlug())) {
            tag.setSlug(ArticleUtils.generateSlug(createReqVO.getName()));
        }
        tag.setArticleCount(0);
        articleTagMapper.insert(tag);
        return tag.getId();
    }

    @Override
    public void updateTag(ArticleTagSaveReqVO updateReqVO) {
        validateTagExists(updateReqVO.getId());
        validateNameUnique(updateReqVO.getId(), updateReqVO.getName());
        ArticleTagDO tag = BeanUtils.toBean(updateReqVO, ArticleTagDO.class);
        if (StrUtil.isBlank(tag.getSlug())) {
            tag.setSlug(ArticleUtils.generateSlug(updateReqVO.getName()));
        }
        // 文章数由统计维护，不允许通过更新接口篡改
        tag.setArticleCount(null);
        articleTagMapper.updateById(tag);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteTag(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateTagExists);
        // 级联删除文章-标签关系
        articleTagRelationMapper.deleteByTagIds(ids);
        articleTagMapper.deleteByIds(ids);
    }

    @Override
    public ArticleTagRespVO getTag(Long id) {
        return BeanUtils.toBean(validateTagExists(id), ArticleTagRespVO.class);
    }

    @Override
    public List<ArticleTagRespVO> getTagList() {
        List<ArticleTagDO> list = articleTagMapper.selectListAll();
        List<ArticleTagRespVO> result = BeanUtils.toBean(list, ArticleTagRespVO.class);
        // articleCount 实时统计，避免冗余列漂移
        result.forEach(item -> item.setArticleCount(
                (int) articleTagRelationMapper.selectListByTagId(item.getId()).stream()
                        .map(relation -> relation.getArticleId()).distinct().count()));
        return result;
    }

    @Override
    public List<ArticleTagRespVO> getPublishedTagList() {
        // 一次性取出全部已发布文章编号，标签计数只统计已发布文章
        Set<Long> publishedArticleIds = articleMapper.selectList(
                        new LambdaQueryWrapperX<ArticleDO>()
                                .eq(ArticleDO::getIsPublished, 1)
                                .select(ArticleDO::getId))
                .stream().map(ArticleDO::getId).collect(Collectors.toSet());
        List<ArticleTagDO> list = articleTagMapper.selectListAll();
        List<ArticleTagRespVO> result = BeanUtils.toBean(list, ArticleTagRespVO.class);
        result.forEach(item -> {
            long count = articleTagRelationMapper.selectListByTagId(item.getId()).stream()
                    .map(ArticleTagRelationDO::getArticleId).distinct()
                    .filter(publishedArticleIds::contains).count();
            item.setArticleCount((int) count);
        });
        return result.stream().filter(item -> item.getArticleCount() > 0).toList();
    }

    private ArticleTagDO validateTagExists(Long id) {
        ArticleTagDO tag = articleTagMapper.selectById(id);
        if (tag == null) {
            throw exception(TAG_NOT_EXISTS);
        }
        return tag;
    }

    /**
     * 校验标签名称唯一（更新时排除自身）
     */
    private void validateNameUnique(Long excludeId, String name) {
        ArticleTagDO exists = articleTagMapper.selectByName(name);
        if (exists != null && !Objects.equals(exists.getId(), excludeId)) {
            throw exception(TAG_NAME_DUPLICATE);
        }
    }

}
