package com.junan.boot.module.portal.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "System Config Response")
@Data
public class SystemConfigRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "config key")
    private String configKey;

    @Schema(description = "config value")
    private String configValue;

    @Schema(description = "config type")
    private String configType;

    @Schema(description = "description")
    private String description;

    @Schema(description = "update time")
    private LocalDateTime updateTime;

}
