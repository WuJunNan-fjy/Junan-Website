package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Schema(description = "Article Create/Update Request")
@Data
public class ArticleSaveReqVO {

    @Schema(description = "article id, null on create")
    private Long id;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "title cannot be empty")
    @Size(max = 200)
    private String title;

    @Schema(description = "slug, auto-generated from title when empty")
    @Size(max = 200)
    private String slug;

    @Schema(description = "summary")
    @Size(max = 500)
    private String summary;

    @Schema(description = "cover image")
    @Size(max = 500)
    private String coverImage;

    @Schema(description = "content markdown")
    private String contentMarkdown;

    @Schema(description = "content html, generated from markdown when empty")
    private String contentHtml;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "tag id list")
    private List<Long> tagIds;

    @Schema(description = "is published: 0-draft 1-published")
    private Integer isPublished;

    @Schema(description = "is top: 0-no 1-yes")
    private Integer isTop;

}
