package com.junan.boot.module.statistics.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "View Log Response")
@Data
public class ViewLogRespVO {

    @Schema(description = "log id")
    private Long id;

    @Schema(description = "page path")
    private String pagePath;

    @Schema(description = "page title")
    private String pageTitle;

    @Schema(description = "referer")
    private String referer;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "address")
    private String address;

    @Schema(description = "os")
    private String os;

    @Schema(description = "browser")
    private String browser;

    @Schema(description = "view time (create time)")
    private LocalDateTime createTime;

}
