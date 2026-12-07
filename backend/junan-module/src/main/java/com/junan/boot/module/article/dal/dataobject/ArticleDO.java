package com.junan.boot.module.article.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDateTime;

/**
 * 文章 DO
 * 平移自旧 Articles 实体，简化掉 publish_year/month/day/date 冗余列；XSS 由 starter-web 自动清洗
 * isPublished/isTop: 0-否 1-是
 */
@TableName("junan_article")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleDO extends BaseDO {

    @TableId
    private Long id;

    private String title;
    private String slug;
    private String summary;
    private String coverImage;
    private String contentMarkdown;
    private String contentHtml;
    private Long categoryId;
    private Long viewCount;
    private Long likeCount;
    private Long commentCount;
    private Long wordCount;
    private Integer readingTime;
    private Integer isPublished;
    private Integer isTop;
    private LocalDateTime publishTime;

}
