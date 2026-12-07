package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Article Top Request")
@Data
public class ArticleTopReqVO {

    @Schema(description = "article id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "id cannot be empty")
    private Long id;

    @Schema(description = "is top: 0-cancel 1-top", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "isTop cannot be empty")
    private Integer isTop;

}
