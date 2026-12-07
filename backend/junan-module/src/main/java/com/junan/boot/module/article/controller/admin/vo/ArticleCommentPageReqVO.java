package com.junan.boot.module.article.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Article Comment Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class ArticleCommentPageReqVO extends PageParam {

    @Schema(description = "article id")
    private Long articleId;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "is approved: 0-pending 1-approved")
    private Integer isApproved;

    @Schema(description = "begin time")
    private String beginTime;

    @Schema(description = "end time")
    private String endTime;

}
