package com.junan.boot.module.bookmark.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "App Bookmark Response")
@Data
public class AppBookmarkRespVO {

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

}
