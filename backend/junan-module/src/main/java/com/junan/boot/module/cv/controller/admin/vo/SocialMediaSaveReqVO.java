package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Social Media Create/Update Request")
@Data
public class SocialMediaSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "名称不能为空")
    @Size(max = 20)
    private String name;

    @Schema(description = "icon class")
    @Size(max = 50)
    private String icon;

    @Schema(description = "link")
    @Size(max = 100)
    private String link;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
