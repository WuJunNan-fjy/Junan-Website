package com.junan.boot.module.statistics.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "App View Log Track Request")
@Data
public class ViewLogTrackReqVO {

    @Schema(description = "page path", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "页面路径不能为空")
    @Size(max = 255)
    private String pagePath;

    @Schema(description = "page title")
    @Size(max = 255)
    private String pageTitle;

    @Schema(description = "referer")
    @Size(max = 1024)
    private String referer;

}
