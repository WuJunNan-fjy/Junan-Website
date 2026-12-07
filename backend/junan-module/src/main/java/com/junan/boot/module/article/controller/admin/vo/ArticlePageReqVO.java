package com.junan.boot.module.article.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Article Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class ArticlePageReqVO extends PageParam {

    @Schema(description = "title")
    private String title;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "is published: 0-draft 1-published")
    private Integer isPublished;

    @Schema(description = "is top: 0-no 1-yes")
    private Integer isTop;

    @Schema(description = "begin time")
    private String beginTime;

    @Schema(description = "end time")
    private String endTime;

}
