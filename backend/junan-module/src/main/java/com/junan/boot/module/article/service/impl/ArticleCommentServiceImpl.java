package com.junan.boot.module.article.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.framework.common.util.servlet.ServletUtils;
import com.junan.boot.framework.ip.core.Area;
import com.junan.boot.framework.ip.core.utils.AreaUtils;
import com.junan.boot.framework.ip.core.utils.IPUtils;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentPageReqVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentUpdateReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentSubmitReqVO;
import com.junan.boot.module.article.dal.dataobject.ArticleCommentDO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.mysql.ArticleCommentMapper;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import com.junan.boot.module.article.service.ArticleCommentService;
import com.junan.boot.module.article.util.MarkdownUtils;
import com.junan.boot.module.message.util.UserAgentUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.ARTICLE_NOT_EXISTS;
import static com.junan.boot.module.article.enums.ErrorCodeConstants.COMMENT_NOT_EXISTS;

/**
 * 文章评论 Service 实现
 */
@Slf4j
@Service
@Validated
public class ArticleCommentServiceImpl implements ArticleCommentService {

    /** 匿名评论展示昵称 */
    private static final String SECRET_NICKNAME = "匿名用户";

    @Resource
    private ArticleCommentMapper articleCommentMapper;
    @Resource
    private ArticleMapper articleMapper;

    @Override
    public PageResult<ArticleCommentRespVO> getCommentPage(ArticleCommentPageReqVO pageReqVO) {
        PageResult<ArticleCommentDO> pageResult = articleCommentMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, ArticleCommentRespVO.class);
    }

    @Override
    public void updateComment(ArticleCommentUpdateReqVO reqVO) {
        ArticleCommentDO comment = validateCommentExists(reqVO.getId());
        ArticleCommentDO update = new ArticleCommentDO();
        update.setId(reqVO.getId());
        update.setIsApproved(reqVO.getIsApproved());
        articleCommentMapper.updateById(update);
        // 审核状态变化时联动文章评论数
        if (!Objects.equals(comment.getIsApproved(), reqVO.getIsApproved())) {
            int delta = Integer.valueOf(1).equals(reqVO.getIsApproved()) ? 1 : -1;
            articleMapper.updateCommentCount(comment.getArticleId(), delta);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteComment(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        for (Long id : ids) {
            ArticleCommentDO comment = articleCommentMapper.selectById(id);
            if (comment == null) {
                continue;
            }
            // 根评论级联删除其下所有子评论，并按已审核数量回退文章评论数
            if (isRootComment(comment)) {
                Long approvedChildren = articleCommentMapper.countApprovedByRootId(id);
                if (approvedChildren != null && approvedChildren > 0) {
                    articleMapper.updateCommentCount(comment.getArticleId(), -Math.toIntExact(approvedChildren));
                }
                articleCommentMapper.delete(ArticleCommentDO::getRootId, id);
            }
            if (Integer.valueOf(1).equals(comment.getIsApproved())) {
                articleMapper.updateCommentCount(comment.getArticleId(), -1);
            }
            articleCommentMapper.deleteById(id);
        }
    }

    // ========== App 前台 ==========

    @Override
    public Long submitComment(AppArticleCommentSubmitReqVO reqVO) {
        // 1. 校验文章存在
        validateArticleExists(reqVO.getArticleId());

        // 2. 组装评论
        ArticleCommentDO comment = BeanUtils.toBean(reqVO, ArticleCommentDO.class);
        comment.setId(null);
        comment.setIsApproved(0); // 默认待审核
        comment.setIsAdminReply(0);
        comment.setIsEdited(0);
        if (comment.getIsMarkdown() == null) {
            comment.setIsMarkdown(0);
        }
        if (comment.getIsSecret() == null) {
            comment.setIsSecret(0);
        }
        // Markdown 内容转 HTML
        if (Integer.valueOf(1).equals(comment.getIsMarkdown())) {
            comment.setContentHtml(MarkdownUtils.toHtml(reqVO.getContent()));
        } else {
            comment.setContentHtml(reqVO.getContent());
        }
        // 3. 回复场景：解析 rootId / parentId / parentNickname
        comment.setRootId(0L);
        comment.setParentId(0L);
        if (reqVO.getParentId() != null && reqVO.getParentId() > 0) {
            ArticleCommentDO parent = validateCommentExists(reqVO.getParentId());
            comment.setParentId(parent.getId());
            comment.setParentNickname(parent.getNickname());
            // 父评论是根评论则 rootId 指向父评论，否则继承父评论的 rootId（两层树）
            comment.setRootId(isRootComment(parent) ? parent.getId() : parent.getRootId());
        }
        // 4. 记录 IP / 归属地 / UA
        String ip = ServletUtils.getClientIP();
        comment.setIp(ip);
        comment.setLocation(getLocation(ip));
        String ua = ServletUtils.getUserAgent();
        if (StrUtil.isNotBlank(ua)) {
            comment.setOs(UserAgentUtils.getOs(ua));
            comment.setBrowser(UserAgentUtils.getBrowser(ua));
        }
        articleCommentMapper.insert(comment);
        return comment.getId();
    }

    @Override
    public List<AppArticleCommentRespVO> getCommentTree(Long articleId) {
        List<ArticleCommentDO> list = articleCommentMapper.selectApprovedListByArticleId(articleId);
        List<AppArticleCommentRespVO> voList = BeanUtils.toBean(list, AppArticleCommentRespVO.class);
        // 匿名评论隐藏昵称
        for (int i = 0; i < list.size(); i++) {
            if (Integer.valueOf(1).equals(list.get(i).getIsSecret())) {
                voList.get(i).setNickname(SECRET_NICKNAME);
            }
        }
        // 组装评论树：根评论（rootId=0）为一级，其余按 rootId 挂到根评论 children 下
        Map<Long, AppArticleCommentRespVO> commentMap = voList.stream()
                .collect(Collectors.toMap(AppArticleCommentRespVO::getId, c -> c));
        List<AppArticleCommentRespVO> roots = new ArrayList<>();
        for (AppArticleCommentRespVO comment : voList) {
            if (comment.getRootId() == null || comment.getRootId() == 0L) {
                comment.setChildren(new ArrayList<>());
                roots.add(comment);
            } else {
                AppArticleCommentRespVO root = commentMap.get(comment.getRootId());
                if (root != null) {
                    if (root.getChildren() == null) {
                        root.setChildren(new ArrayList<>());
                    }
                    root.getChildren().add(comment);
                }
            }
        }
        return roots;
    }

    // ========== 私有方法 ==========

    private ArticleCommentDO validateCommentExists(Long id) {
        ArticleCommentDO comment = articleCommentMapper.selectById(id);
        if (comment == null) {
            throw exception(COMMENT_NOT_EXISTS);
        }
        return comment;
    }

    private ArticleDO validateArticleExists(Long id) {
        ArticleDO article = articleMapper.selectById(id);
        if (article == null) {
            throw exception(ARTICLE_NOT_EXISTS);
        }
        return article;
    }

    /**
     * 是否根评论（rootId 为空或 0）
     */
    private boolean isRootComment(ArticleCommentDO comment) {
        return comment.getRootId() == null || comment.getRootId() == 0L;
    }

    /**
     * 解析 IP 归属地；内网/非法 IP 或解析异常时返回空
     */
    private String getLocation(String ip) {
        if (StrUtil.isBlank(ip) || !Validator.isIpv4(ip) || NetUtil.isInnerIP(ip)) {
            return null;
        }
        try {
            Area area = IPUtils.getArea(ip);
            return area == null ? null : AreaUtils.format(area.getId());
        } catch (Exception e) {
            log.warn("[getLocation][IP({}) 归属地解析失败: {}]", ip, e.getMessage());
            return null;
        }
    }

}
