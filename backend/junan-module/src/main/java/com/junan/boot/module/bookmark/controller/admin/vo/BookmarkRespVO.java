package com.junan.boot.module.bookmark.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Bookmark Response")
@Data
public class BookmarkRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "title")
    private String title;

    @Schema(description = "url")
    private String url;

    @Schema(description = "icon url")
    private String iconUrl;

    @Schema(description = "description")
    private String description;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
