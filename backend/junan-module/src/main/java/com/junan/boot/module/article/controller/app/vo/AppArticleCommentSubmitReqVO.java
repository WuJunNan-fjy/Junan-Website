package com.junan.boot.module.article.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "App Article Comment Submit Request")
@Data
public class AppArticleCommentSubmitReqVO {

    @Schema(description = "article id", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "article id cannot be empty")
    private Long articleId;

    @Schema(description = "parent comment id, 0 or null on root comment")
    private Long parentId;

    @Schema(description = "nickname", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "nickname cannot be empty")
    @Size(max = 50)
    private String nickname;

    @Schema(description = "email")
    @Size(max = 100)
    private String email;

    @Schema(description = "contact")
    @Size(max = 100)
    private String contact;

    @Schema(description = "content", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "content cannot be empty")
    @Size(max = 1000)
    private String content;

    @Schema(description = "is markdown: 0-no 1-yes")
    private Integer isMarkdown;

    @Schema(description = "is secret: 0-no 1-yes")
    private Integer isSecret;

}
