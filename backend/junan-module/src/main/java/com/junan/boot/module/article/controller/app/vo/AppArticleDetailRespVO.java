package com.junan.boot.module.article.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "App Article Detail Response")
@Data
public class AppArticleDetailRespVO {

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

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "category name")
    private String categoryName;

    @Schema(description = "tag names")
    private List<String> tagNames;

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

    @Schema(description = "publish time")
    private LocalDateTime publishTime;

    @Schema(description = "previous article (earlier), null if none")
    private AppArticleNavVO prevArticle;

    @Schema(description = "next article (later), null if none")
    private AppArticleNavVO nextArticle;

    @Schema(description = "App Article Navigation")
    @Data
    public static class AppArticleNavVO {

        @Schema(description = "article id")
        private Long id;

        @Schema(description = "title")
        private String title;

        @Schema(description = "slug")
        private String slug;

    }

}
