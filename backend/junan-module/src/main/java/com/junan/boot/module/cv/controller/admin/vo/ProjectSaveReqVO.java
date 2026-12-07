package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Project Create/Update Request")
@Data
public class ProjectSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "项目名称不能为空")
    @Size(max = 100)
    private String name;

    @Schema(description = "logo")
    @Size(max = 500)
    private String logo;

    @Schema(description = "screenshot")
    @Size(max = 500)
    private String screenshot;

    @Schema(description = "summary", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "一句话简介不能为空")
    @Size(max = 500)
    private String summary;

    @Schema(description = "description")
    private String description;

    @Schema(description = "tech stack, comma separated")
    @Size(max = 500)
    private String techStack;

    @Schema(description = "demo url")
    @Size(max = 255)
    private String demoUrl;

    @Schema(description = "github url")
    @Size(max = 255)
    private String githubUrl;

    @Schema(description = "doc url")
    @Size(max = 255)
    private String docUrl;

    @Schema(description = "tags, comma separated")
    @Size(max = 255)
    private String tags;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
