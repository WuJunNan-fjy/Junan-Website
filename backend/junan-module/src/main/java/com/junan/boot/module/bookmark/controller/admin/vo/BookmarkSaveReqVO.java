package com.junan.boot.module.bookmark.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Bookmark Create/Update Request")
@Data
public class BookmarkSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "书签标题不能为空")
    @Size(max = 50)
    private String title;

    @Schema(description = "url", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "书签URL不能为空")
    @Size(max = 255)
    private String url;

    @Schema(description = "icon url")
    @Size(max = 255)
    private String iconUrl;

    @Schema(description = "description")
    @Size(max = 255)
    private String description;

    @Schema(description = "category id")
    private Long categoryId;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
