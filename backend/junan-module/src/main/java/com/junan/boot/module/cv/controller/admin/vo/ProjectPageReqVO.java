package com.junan.boot.module.cv.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Project Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class ProjectPageReqVO extends PageParam {

    @Schema(description = "name, like match")
    private String name;

    @Schema(description = "tag, like match")
    private String tag;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
