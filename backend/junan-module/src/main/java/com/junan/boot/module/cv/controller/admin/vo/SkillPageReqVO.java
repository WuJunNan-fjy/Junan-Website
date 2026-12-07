package com.junan.boot.module.cv.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Skill Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class SkillPageReqVO extends PageParam {

    @Schema(description = "name, like match")
    private String name;

    @Schema(description = "category")
    private String category;

    @Schema(description = "proficiency: 1-beginner 2-proficient 3-expert")
    private Integer proficiency;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
