package com.junan.boot.module.article.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategoryRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategorySaveReqVO;
import com.junan.boot.module.article.dal.dataobject.ArticleCategoryDO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.mysql.ArticleCategoryMapper;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import com.junan.boot.module.article.service.ArticleCategoryService;
import com.junan.boot.module.article.util.ArticleUtils;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;
import java.util.Objects;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.CATEGORY_NAME_DUPLICATE;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.CATEGORY_NOT_EXISTS;

/**
 * 文章分类 Service 实现
 */
@Slf4j
@Service
@Validated
public class ArticleCategoryServiceImpl implements ArticleCategoryService {

    @Resource
    private ArticleCategoryMapper articleCategoryMapper;
    @Resource
    private ArticleMapper articleMapper;

    @Override
    public Long createCategory(ArticleCategorySaveReqVO createReqVO) {
        validateNameUnique(null, createReqVO.getName());
        ArticleCategoryDO category = BeanUtils.toBean(createReqVO, ArticleCategoryDO.class);
        category.setId(null);
        if (StrUtil.isBlank(category.getSlug())) {
            category.setSlug(ArticleUtils.generateSlug(createReqVO.getName()));
        }
        if (category.getSort() == null) {
            category.setSort(0);
        }
        category.setArticleCount(0);
        articleCategoryMapper.insert(category);
        return category.getId();
    }

    @Override
    public void updateCategory(ArticleCategorySaveReqVO updateReqVO) {
        validateCategoryExists(updateReqVO.getId());
        validateNameUnique(updateReqVO.getId(), updateReqVO.getName());
        ArticleCategoryDO category = BeanUtils.toBean(updateReqVO, ArticleCategoryDO.class);
        if (StrUtil.isBlank(category.getSlug())) {
            category.setSlug(ArticleUtils.generateSlug(updateReqVO.getName()));
        }
        // 文章数由统计维护，不允许通过更新接口篡改
        category.setArticleCount(null);
        articleCategoryMapper.updateById(category);
    }

    @Override
    public void deleteCategory(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateCategoryExists);
        articleCategoryMapper.deleteByIds(ids);
    }

    @Override
    public ArticleCategoryRespVO getCategory(Long id) {
        return BeanUtils.toBean(validateCategoryExists(id), ArticleCategoryRespVO.class);
    }

    @Override
    public List<ArticleCategoryRespVO> getCategoryList() {
        List<ArticleCategoryDO> list = articleCategoryMapper.selectListBySort();
        List<ArticleCategoryRespVO> result = BeanUtils.toBean(list, ArticleCategoryRespVO.class);
        // articleCount 实时统计，避免冗余列漂移
        result.forEach(item ->
                item.setArticleCount(Math.toIntExact(articleMapper.countByCategoryId(item.getId()))));
        return result;
    }

    @Override
    public List<ArticleCategoryRespVO> getPublishedCategoryList() {
        List<ArticleCategoryDO> list = articleCategoryMapper.selectListBySort();
        List<ArticleCategoryRespVO> result = BeanUtils.toBean(list, ArticleCategoryRespVO.class);
        // 访客端只统计已发布文章，过滤掉计数为 0 的分类
        result.forEach(item -> item.setArticleCount(Math.toIntExact(articleMapper.selectCount(
                new LambdaQueryWrapperX<ArticleDO>()
                        .eq(ArticleDO::getIsPublished, 1)
                        .eq(ArticleDO::getCategoryId, item.getId())))));
        return result.stream().filter(item -> item.getArticleCount() > 0).toList();
    }

    private ArticleCategoryDO validateCategoryExists(Long id) {
        ArticleCategoryDO category = articleCategoryMapper.selectById(id);
        if (category == null) {
            throw exception(CATEGORY_NOT_EXISTS);
        }
        return category;
    }

    /**
     * 校验分类名称唯一（更新时排除自身）
     */
    private void validateNameUnique(Long excludeId, String name) {
        ArticleCategoryDO exists = articleCategoryMapper.selectByName(name);
        if (exists != null && !Objects.equals(exists.getId(), excludeId)) {
            throw exception(CATEGORY_NAME_DUPLICATE);
        }
    }

}
