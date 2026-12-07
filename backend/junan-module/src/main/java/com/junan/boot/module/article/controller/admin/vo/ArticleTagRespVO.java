package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Article Tag Response")
@Data
public class ArticleTagRespVO {

    @Schema(description = "tag id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "slug")
    private String slug;

    @Schema(description = "article count")
    private Integer articleCount;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
