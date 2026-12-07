package com.junan.boot.module.portal.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "App RSS Subscribe Request")
@Data
public class AppRssSubscribeReqVO {

    @Schema(description = "nickname")
    @Size(max = 15)
    private String nickname;

    @Schema(description = "email", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Size(max = 100)
    private String email;

}
