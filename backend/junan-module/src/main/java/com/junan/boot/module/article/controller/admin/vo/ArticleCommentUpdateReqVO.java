package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "Article Comment Update Request (approve/reject)")
@Data
public class ArticleCommentUpdateReqVO {

    @Schema(description = "comment id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "id cannot be empty")
    private Long id;

    @Schema(description = "is approved: 0-pending 1-approved", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "isApproved cannot be empty")
    private Integer isApproved;

}
