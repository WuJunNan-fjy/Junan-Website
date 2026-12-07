package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Project Response")
@Data
public class ProjectRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "logo")
    private String logo;

    @Schema(description = "screenshot")
    private String screenshot;

    @Schema(description = "summary")
    private String summary;

    @Schema(description = "description")
    private String description;

    @Schema(description = "tech stack")
    private String techStack;

    @Schema(description = "demo url")
    private String demoUrl;

    @Schema(description = "github url")
    private String githubUrl;

    @Schema(description = "doc url")
    private String docUrl;

    @Schema(description = "tags")
    private String tags;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
