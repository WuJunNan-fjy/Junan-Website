package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Skill Create/Update Request")
@Data
public class SkillSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "技能名称不能为空")
    @Size(max = 50)
    private String name;

    @Schema(description = "category")
    @Size(max = 20)
    private String category;

    @Schema(description = "proficiency: 1-beginner 2-proficient 3-expert")
    private Integer proficiency;

    @Schema(description = "description")
    @Size(max = 255)
    private String description;

    @Schema(description = "icon")
    @Size(max = 500)
    private String icon;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
