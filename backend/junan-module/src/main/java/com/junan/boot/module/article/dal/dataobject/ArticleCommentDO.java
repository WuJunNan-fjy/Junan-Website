package com.junan.boot.module.article.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 文章评论 DO
 * 平移自旧 ArticleComments 实体：emailOrQq 拆分为 email + contact；
 * 旧 visitorId 体系暂不迁移，访客身份字段省略；XSS 由 starter-web 自动清洗
 * rootId/parentId: 0 表示一级评论；isXxx 均为 0-否 1-是
 */
@TableName("junan_article_comment")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleCommentDO extends BaseDO {

    @TableId
    private Long id;

    private Long articleId;
    private Long rootId;
    private Long parentId;
    private String parentNickname;
    private String content;
    private String contentHtml;
    private String nickname;
    private String email;
    private String contact;
    private String location;
    private String os;
    private String browser;
    private String ip;
    private Integer isApproved;
    private Integer isMarkdown;
    private Integer isSecret;
    private Integer isEdited;
    private Integer isAdminReply;

}
