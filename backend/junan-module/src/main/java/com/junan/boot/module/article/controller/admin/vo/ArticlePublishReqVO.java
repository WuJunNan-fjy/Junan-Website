package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Article Publish Request")
@Data
public class ArticlePublishReqVO {

    @Schema(description = "article id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "id cannot be empty")
    private Long id;

    @Schema(description = "is published: 0-cancel 1-publish", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "isPublished cannot be empty")
    private Integer isPublished;

}
