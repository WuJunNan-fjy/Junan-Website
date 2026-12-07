package com.junan.boot.module.bookmark.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Bookmark Category Response")
@Data
public class BookmarkCategoryRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "description")
    private String description;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "bookmark count")
    private Integer bookmarkCount;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
