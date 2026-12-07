package com.junan.boot.module.article.controller.app.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "App Article Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class AppArticlePageReqVO extends PageParam {

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "tag id")
    private Long tagId;

    @Schema(description = "keyword, match title/summary")
    private String keyword;

}
