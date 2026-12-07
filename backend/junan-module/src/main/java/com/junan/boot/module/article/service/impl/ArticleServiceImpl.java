package com.junan.boot.module.article.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.article.controller.admin.vo.ArticlePageReqVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleSaveReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleArchiveRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleDetailRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticlePageReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleRespVO;
import com.junan.boot.module.article.convert.ArticleConvert;
import com.junan.boot.module.article.dal.dataobject.ArticleCategoryDO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.dataobject.ArticleTagDO;
import com.junan.boot.module.article.dal.dataobject.ArticleTagRelationDO;
import com.junan.boot.module.article.dal.mysql.ArticleCategoryMapper;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import com.junan.boot.module.article.dal.mysql.ArticleTagMapper;
import com.junan.boot.module.article.dal.mysql.ArticleTagRelationMapper;
import com.junan.boot.module.article.service.ArticleService;
import com.junan.boot.module.article.util.ArticleUtils;
import com.junan.boot.module.article.util.MarkdownUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.ARTICLE_NOT_EXISTS;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.ARTICLE_SLUG_DUPLICATE;

/**
 * 文章 Service 实现
 */
@Slf4j
@Service
@Validated
public class ArticleServiceImpl implements ArticleService {

    @Resource
    private ArticleMapper articleMapper;
    @Resource
    private ArticleCategoryMapper articleCategoryMapper;
    @Resource
    private ArticleTagMapper articleTagMapper;
    @Resource
    private ArticleTagRelationMapper articleTagRelationMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createArticle(ArticleSaveReqVO createReqVO) {
        ArticleDO article = ArticleConvert.INSTANCE.convert(createReqVO);
        // 1. slug：为空时从标题生成（冲突自动追加 -1/-2）；显式指定时校验唯一
        article.setSlug(resolveSlug(null, createReqVO.getSlug(), createReqVO.getTitle()));
        // 2. Markdown 非空且 HTML 为空时，后端转 HTML
        if (StrUtil.isNotBlank(article.getContentMarkdown()) && StrUtil.isBlank(article.getContentHtml())) {
            article.setContentHtml(MarkdownUtils.toHtml(article.getContentMarkdown()));
        }
        // 3. 字数与阅读时长
        fillWordStats(article);
        // 4. 初始化统计字段与默认状态
        article.setId(null);
        article.setViewCount(0L);
        article.setLikeCount(0L);
        article.setCommentCount(0L);
        if (article.getIsPublished() == null) {
            article.setIsPublished(0);
        }
        if (article.getIsTop() == null) {
            article.setIsTop(0);
        }
        // 5. 创建即发布时写入发布时间
        if (Integer.valueOf(1).equals(article.getIsPublished())) {
            article.setPublishTime(LocalDateTime.now());
        }
        articleMapper.insert(article);
        // 6. 保存标签关系 + 刷新分类/标签计数
        saveTagRelations(article.getId(), createReqVO.getTagIds());
        refreshCategoryCount(article.getCategoryId());
        refreshTagCounts(createReqVO.getTagIds());
        return article.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateArticle(ArticleSaveReqVO updateReqVO) {
        // 1. 校验存在
        ArticleDO oldArticle = validateArticleExists(updateReqVO.getId());

        ArticleDO article = ArticleConvert.INSTANCE.convert(updateReqVO);
        // 2. slug 处理
        article.setSlug(resolveSlug(oldArticle.getId(), updateReqVO.getSlug(), updateReqVO.getTitle()));
        // 3. Markdown 非空且 HTML 为空时，重新生成 HTML 与字数统计
        if (StrUtil.isNotBlank(article.getContentMarkdown()) && StrUtil.isBlank(article.getContentHtml())) {
            article.setContentHtml(MarkdownUtils.toHtml(article.getContentMarkdown()));
        }
        fillWordStats(article);
        // 4. 不允许通过更新接口篡改统计字段
        article.setViewCount(null);
        article.setLikeCount(null);
        article.setCommentCount(null);
        // 5. 首次发布（原状态为草稿且本次为发布）时写入发布时间
        if (Integer.valueOf(1).equals(article.getIsPublished()) && oldArticle.getPublishTime() == null) {
            article.setPublishTime(LocalDateTime.now());
        }
        articleMapper.updateById(article);
        // 6. 标签关系全删全插 + 刷新新旧分类/标签计数
        List<Long> oldTagIds = getTagIdsByArticleId(article.getId());
        saveTagRelations(article.getId(), updateReqVO.getTagIds());
        refreshCategoryCount(oldArticle.getCategoryId());
        refreshCategoryCount(article.getCategoryId());
        Set<Long> affectedTagIds = new HashSet<>(oldTagIds);
        if (CollUtil.isNotEmpty(updateReqVO.getTagIds())) {
            affectedTagIds.addAll(updateReqVO.getTagIds());
        }
        refreshTagCounts(new ArrayList<>(affectedTagIds));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteArticle(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        List<ArticleDO> articles = articleMapper.selectByIds(ids);
        articleTagRelationMapper.deleteByArticleIds(ids);
        articleMapper.deleteByIds(ids);
        // 刷新受影响分类的文章数
        articles.stream().map(ArticleDO::getCategoryId).filter(Objects::nonNull)
                .distinct().forEach(this::refreshCategoryCount);
    }

    @Override
    public ArticleRespVO getArticle(Long id) {
        ArticleDO article = validateArticleExists(id);
        ArticleRespVO respVO = ArticleConvert.INSTANCE.convert(article);
        // 填充分类名与标签 ID 列表，供管理端编辑回显
        fillCategoryName(respVO, article.getCategoryId());
        respVO.setTagIds(getTagIdsByArticleId(id));
        return respVO;
    }

    @Override
    public PageResult<ArticleRespVO> getArticlePage(ArticlePageReqVO pageReqVO) {
        PageResult<ArticleDO> pageResult = articleMapper.selectPage(pageReqVO);
        PageResult<ArticleRespVO> result = BeanUtils.toBean(pageResult, ArticleRespVO.class);
        if (CollUtil.isNotEmpty(result.getList())) {
            // 批量填充分类名与标签 ID
            fillCategoryNames(result.getList());
            fillTagIds(result.getList());
        }
        return result;
    }

    @Override
    public void publishArticle(Long id, Integer isPublished) {
        ArticleDO article = validateArticleExists(id);
        ArticleDO update = new ArticleDO();
        update.setId(id);
        update.setIsPublished(isPublished);
        // 发布且尚无发布时间时写入
        if (Integer.valueOf(1).equals(isPublished) && article.getPublishTime() == null) {
            update.setPublishTime(LocalDateTime.now());
        }
        articleMapper.updateById(update);
    }

    @Override
    public void topArticle(Long id, Integer isTop) {
        validateArticleExists(id);
        ArticleDO update = new ArticleDO();
        update.setId(id);
        update.setIsTop(isTop);
        articleMapper.updateById(update);
    }

    // ========== App 前台 ==========

    @Override
    public PageResult<AppArticleRespVO> getPublishedArticlePage(AppArticlePageReqVO pageReqVO) {
        // 标签筛选：先取标签命中的文章编号集合；空集合直接返回空页
        Collection<Long> articleIds = null;
        if (pageReqVO.getTagId() != null) {
            articleIds = articleTagRelationMapper.selectListByTagId(pageReqVO.getTagId()).stream()
                    .map(ArticleTagRelationDO::getArticleId).distinct().collect(Collectors.toList());
            if (CollUtil.isEmpty(articleIds)) {
                return PageResult.empty();
            }
        }
        PageResult<ArticleDO> pageResult = articleMapper.selectPublishedPage(pageReqVO, articleIds);
        PageResult<AppArticleRespVO> result = BeanUtils.toBean(pageResult, AppArticleRespVO.class);
        if (CollUtil.isNotEmpty(result.getList())) {
            fillAppCategoryNames(result.getList());
            fillAppTagNames(result.getList());
        }
        return result;
    }

    @Override
    public AppArticleDetailRespVO getArticleDetailBySlug(String slug) {
        ArticleDO article = articleMapper.selectBySlug(slug);
        if (article == null || !Integer.valueOf(1).equals(article.getIsPublished())) {
            throw exception(ARTICLE_NOT_EXISTS);
        }
        // 浏览量 +1（SQL 自增），返回值同步 +1
        articleMapper.increaseViewCount(article.getId());
        AppArticleDetailRespVO detail = ArticleConvert.INSTANCE.convertDetail(article);
        detail.setViewCount((article.getViewCount() == null ? 0L : article.getViewCount()) + 1);
        // 分类名与标签名
        ArticleCategoryDO category = article.getCategoryId() == null ? null
                : articleCategoryMapper.selectById(article.getCategoryId());
        detail.setCategoryName(category == null ? null : category.getName());
        detail.setTagNames(getTagNamesByArticleId(article.getId()));
        // 上一篇/下一篇导航
        detail.setPrevArticle(convertNav(articleMapper.selectPrevArticle(article)));
        detail.setNextArticle(convertNav(articleMapper.selectNextArticle(article)));
        return detail;
    }

    @Override
    public List<AppArticleArchiveRespVO> getArticleArchive() {
        List<ArticleDO> articles = articleMapper.selectArchiveList();
        // 按 年-月 分组（LinkedHashMap 保持发布时间倒序）
        Map<String, AppArticleArchiveRespVO> archiveMap = new LinkedHashMap<>();
        for (ArticleDO article : articles) {
            if (article.getPublishTime() == null) {
                continue;
            }
            int year = article.getPublishTime().getYear();
            int month = article.getPublishTime().getMonthValue();
            String key = year + "-" + month;
            AppArticleArchiveRespVO archive = archiveMap.computeIfAbsent(key, k -> {
                AppArticleArchiveRespVO vo = new AppArticleArchiveRespVO();
                vo.setYear(year);
                vo.setMonth(month);
                vo.setArticles(new ArrayList<>());
                return vo;
            });
            archive.getArticles().add(ArticleConvert.INSTANCE.convertApp(article));
        }
        return new ArrayList<>(archiveMap.values());
    }

    // ========== 私有方法 ==========

    private ArticleDO validateArticleExists(Long id) {
        ArticleDO article = articleMapper.selectById(id);
        if (article == null) {
            throw exception(ARTICLE_NOT_EXISTS);
        }
        return article;
    }

    /**
     * 解析 slug：显式指定时校验唯一（更新排除自身）；为空时从标题生成，冲突自动追加 -1/-2
     *
     * @param excludeId 更新时排除的文章编号，创建时传 null
     */
    private String resolveSlug(Long excludeId, String slug, String title) {
        if (StrUtil.isNotBlank(slug)) {
            ArticleDO exists = articleMapper.selectBySlug(slug);
            if (exists != null && !Objects.equals(exists.getId(), excludeId)) {
                throw exception(ARTICLE_SLUG_DUPLICATE);
            }
            return slug;
        }
        String base = ArticleUtils.generateSlug(title);
        String candidate = base;
        for (int i = 1; true; i++) {
            ArticleDO exists = articleMapper.selectBySlug(candidate);
            if (exists == null || Objects.equals(exists.getId(), excludeId)) {
                return candidate;
            }
            candidate = base + "-" + i;
        }
    }

    /**
     * 根据 Markdown 内容计算字数与阅读时长（内容为空时不覆盖）
     */
    private void fillWordStats(ArticleDO article) {
        if (StrUtil.isBlank(article.getContentMarkdown())) {
            return;
        }
        long wordCount = ArticleUtils.countWords(article.getContentMarkdown());
        article.setWordCount(wordCount);
        article.setReadingTime(ArticleUtils.calculateReadingTime(wordCount));
    }

    /**
     * 标签关系全删全插
     */
    private void saveTagRelations(Long articleId, List<Long> tagIds) {
        articleTagRelationMapper.deleteByArticleId(articleId);
        if (CollUtil.isEmpty(tagIds)) {
            return;
        }
        List<ArticleTagRelationDO> relations = tagIds.stream().distinct()
                .map(tagId -> ArticleTagRelationDO.builder().articleId(articleId).tagId(tagId).build())
                .collect(Collectors.toList());
        articleTagRelationMapper.insertBatch(relations);
    }

    private List<Long> getTagIdsByArticleId(Long articleId) {
        return articleTagRelationMapper.selectListByArticleId(articleId).stream()
                .map(ArticleTagRelationDO::getTagId).collect(Collectors.toList());
    }

    private List<String> getTagNamesByArticleId(Long articleId) {
        List<Long> tagIds = getTagIdsByArticleId(articleId);
        if (CollUtil.isEmpty(tagIds)) {
            return Collections.emptyList();
        }
        return articleTagMapper.selectByIds(tagIds).stream()
                .map(ArticleTagDO::getName).collect(Collectors.toList());
    }

    /**
     * 重算分类下的文章数并落库
     */
    private void refreshCategoryCount(Long categoryId) {
        if (categoryId == null) {
            return;
        }
        ArticleCategoryDO update = new ArticleCategoryDO();
        update.setId(categoryId);
        update.setArticleCount(Math.toIntExact(articleMapper.countByCategoryId(categoryId)));
        articleCategoryMapper.updateById(update);
    }

    /**
     * 重算标签下的文章数并落库
     */
    private void refreshTagCounts(List<Long> tagIds) {
        if (CollUtil.isEmpty(tagIds)) {
            return;
        }
        for (Long tagId : tagIds.stream().distinct().collect(Collectors.toList())) {
            long count = articleTagRelationMapper.selectListByTagId(tagId).stream()
                    .map(ArticleTagRelationDO::getArticleId).distinct().count();
            ArticleTagDO update = new ArticleTagDO();
            update.setId(tagId);
            update.setArticleCount((int) count);
            articleTagMapper.updateById(update);
        }
    }

    private void fillCategoryName(ArticleRespVO respVO, Long categoryId) {
        if (categoryId == null) {
            return;
        }
        ArticleCategoryDO category = articleCategoryMapper.selectById(categoryId);
        respVO.setCategoryName(category == null ? null : category.getName());
    }

    private void fillCategoryNames(List<ArticleRespVO> list) {
        Set<Long> categoryIds = list.stream().map(ArticleRespVO::getCategoryId)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        if (CollUtil.isEmpty(categoryIds)) {
            return;
        }
        Map<Long, ArticleCategoryDO> categoryMap = articleCategoryMapper.selectByIds(categoryIds).stream()
                .collect(Collectors.toMap(ArticleCategoryDO::getId, c -> c));
        list.forEach(item -> {
            ArticleCategoryDO category = categoryMap.get(item.getCategoryId());
            if (category != null) {
                item.setCategoryName(category.getName());
            }
        });
    }

    private void fillTagIds(List<ArticleRespVO> list) {
        List<Long> articleIds = list.stream().map(ArticleRespVO::getId).collect(Collectors.toList());
        List<ArticleTagRelationDO> relations = articleTagRelationMapper.selectListByArticleIds(articleIds);
        Map<Long, List<Long>> tagIdMap = relations.stream().collect(
                Collectors.groupingBy(ArticleTagRelationDO::getArticleId,
                        Collectors.mapping(ArticleTagRelationDO::getTagId, Collectors.toList())));
        list.forEach(item -> item.setTagIds(tagIdMap.getOrDefault(item.getId(), Collections.emptyList())));
    }

    private void fillAppCategoryNames(List<AppArticleRespVO> list) {
        Set<Long> categoryIds = list.stream().map(AppArticleRespVO::getCategoryId)
                .filter(Objects::nonNull).collect(Collectors.toSet());
        if (CollUtil.isEmpty(categoryIds)) {
            return;
        }
        Map<Long, ArticleCategoryDO> categoryMap = articleCategoryMapper.selectByIds(categoryIds).stream()
                .collect(Collectors.toMap(ArticleCategoryDO::getId, c -> c));
        list.forEach(item -> {
            ArticleCategoryDO category = categoryMap.get(item.getCategoryId());
            if (category != null) {
                item.setCategoryName(category.getName());
            }
        });
    }

    private void fillAppTagNames(List<AppArticleRespVO> list) {
        List<Long> articleIds = list.stream().map(AppArticleRespVO::getId).collect(Collectors.toList());
        List<ArticleTagRelationDO> relations = articleTagRelationMapper.selectListByArticleIds(articleIds);
        if (CollUtil.isEmpty(relations)) {
            list.forEach(item -> item.setTagNames(Collections.emptyList()));
            return;
        }
        Map<Long, ArticleTagDO> tagMap = articleTagMapper.selectByIds(relations.stream()
                        .map(ArticleTagRelationDO::getTagId).collect(Collectors.toSet())).stream()
                .collect(Collectors.toMap(ArticleTagDO::getId, t -> t));
        Map<Long, List<String>> tagNameMap = relations.stream()
                .filter(r -> tagMap.containsKey(r.getTagId()))
                .collect(Collectors.groupingBy(ArticleTagRelationDO::getArticleId,
                        Collectors.mapping(r -> tagMap.get(r.getTagId()).getName(), Collectors.toList())));
        list.forEach(item -> item.setTagNames(tagNameMap.getOrDefault(item.getId(), Collections.emptyList())));
    }

    private AppArticleDetailRespVO.AppArticleNavVO convertNav(ArticleDO article) {
        if (article == null) {
            return null;
        }
        AppArticleDetailRespVO.AppArticleNavVO nav = new AppArticleDetailRespVO.AppArticleNavVO();
        nav.setId(article.getId());
        nav.setTitle(article.getTitle());
        nav.setSlug(article.getSlug());
        return nav;
    }

}
