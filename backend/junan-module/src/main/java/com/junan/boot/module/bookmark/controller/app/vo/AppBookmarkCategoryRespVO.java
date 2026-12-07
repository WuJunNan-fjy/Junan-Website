package com.junan.boot.module.bookmark.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "App Bookmark Category Response")
@Data
public class AppBookmarkCategoryRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "description")
    private String description;

    @Schema(description = "sort")
    private Integer sort;

}
