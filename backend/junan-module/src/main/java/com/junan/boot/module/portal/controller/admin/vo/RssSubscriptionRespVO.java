package com.junan.boot.module.portal.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "RSS Subscription Response")
@Data
public class RssSubscriptionRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "email")
    private String email;

    @Schema(description = "is active: 0-no 1-yes")
    private Integer isActive;

    @Schema(description = "subscribe time (create time)")
    private LocalDateTime createTime;

}
