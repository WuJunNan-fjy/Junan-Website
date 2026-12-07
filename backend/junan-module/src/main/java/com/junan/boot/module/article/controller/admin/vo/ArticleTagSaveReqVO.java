package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Article Tag Create/Update Request")
@Data
public class ArticleTagSaveReqVO {

    @Schema(description = "tag id, null on create")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "name cannot be empty")
    @Size(max = 50)
    private String name;

    @Schema(description = "slug, auto-generated from name when empty")
    @Size(max = 100)
    private String slug;

}
