package com.junan.boot.module.bookmark.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Bookmark Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class BookmarkPageReqVO extends PageParam {

    @Schema(description = "keyword, match title like")
    private String keyword;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
