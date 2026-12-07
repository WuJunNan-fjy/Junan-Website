package com.junan.boot.module.article.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "App Article Archive Response (grouped by year/month)")
@Data
public class AppArticleArchiveRespVO {

    @Schema(description = "year")
    private Integer year;

    @Schema(description = "month")
    private Integer month;

    @Schema(description = "articles of the month")
    private List<AppArticleRespVO> articles;

}
