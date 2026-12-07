package com.junan.boot.module.statistics.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "View Log Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class ViewLogPageReqVO extends PageParam {

    @Schema(description = "page path, like query")
    private String pagePath;

    @Schema(description = "begin time")
    private String beginTime;

    @Schema(description = "end time")
    private String endTime;

}
