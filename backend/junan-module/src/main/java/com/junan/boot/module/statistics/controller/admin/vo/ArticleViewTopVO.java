package com.junan.boot.module.statistics.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Article View Top VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ArticleViewTopVO {

    @Schema(description = "article id")
    private Long id;

    @Schema(description = "article title")
    private String title;

    @Schema(description = "view count")
    private Long viewCount;

}
