package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Skill Response")
@Data
public class SkillRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "category")
    private String category;

    @Schema(description = "proficiency: 1-beginner 2-proficient 3-expert")
    private Integer proficiency;

    @Schema(description = "description")
    private String description;

    @Schema(description = "icon")
    private String icon;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
