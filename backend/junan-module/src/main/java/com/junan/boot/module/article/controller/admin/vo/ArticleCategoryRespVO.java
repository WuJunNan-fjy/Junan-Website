package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Article Category Response")
@Data
public class ArticleCategoryRespVO {

    @Schema(description = "category id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "slug")
    private String slug;

    @Schema(description = "description")
    private String description;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "article count")
    private Integer articleCount;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
