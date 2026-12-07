package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Article Response")
@Data
public class ArticleRespVO {

    @Schema(description = "article id")
    private Long id;

    @Schema(description = "title")
    private String title;

    @Schema(description = "slug")
    private String slug;

    @Schema(description = "summary")
    private String summary;

    @Schema(description = "cover image")
    private String coverImage;

    @Schema(description = "content markdown")
    private String contentMarkdown;

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "category name")
    private String categoryName;

    @Schema(description = "tag id list")
    private List<Long> tagIds;

    @Schema(description = "view count")
    private Long viewCount;

    @Schema(description = "like count")
    private Long likeCount;

    @Schema(description = "comment count")
    private Long commentCount;

    @Schema(description = "word count")
    private Long wordCount;

    @Schema(description = "reading time, minutes")
    private Integer readingTime;

    @Schema(description = "is published: 0-draft 1-published")
    private Integer isPublished;

    @Schema(description = "is top: 0-no 1-yes")
    private Integer isTop;

    @Schema(description = "publish time")
    private LocalDateTime publishTime;

    @Schema(description = "create time")
    private LocalDateTime createTime;

    @Schema(description = "update time")
    private LocalDateTime updateTime;

}
