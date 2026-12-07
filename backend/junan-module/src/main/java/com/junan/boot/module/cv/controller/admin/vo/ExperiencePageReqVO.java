package com.junan.boot.module.cv.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Experience Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class ExperiencePageReqVO extends PageParam {

    @Schema(description = "type: 0-education 1-work 2-project")
    private Integer type;

    @Schema(description = "title, like match")
    private String title;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
