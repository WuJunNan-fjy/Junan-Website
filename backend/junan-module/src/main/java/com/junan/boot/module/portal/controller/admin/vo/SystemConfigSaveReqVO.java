package com.junan.boot.module.portal.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "System Config Create/Update Request")
@Data
public class SystemConfigSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "config key", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "配置键不能为空")
    @Size(max = 50)
    private String configKey;

    @Schema(description = "config value")
    @Size(max = 2000)
    private String configValue;

    @Schema(description = "config type")
    @Size(max = 20)
    private String configType;

    @Schema(description = "description")
    @Size(max = 255)
    private String description;

}
