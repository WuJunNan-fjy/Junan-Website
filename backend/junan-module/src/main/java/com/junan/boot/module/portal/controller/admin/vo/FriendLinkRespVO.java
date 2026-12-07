package com.junan.boot.module.portal.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Friend Link Response")
@Data
public class FriendLinkRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "name")
    private String name;

    @Schema(description = "url")
    private String url;

    @Schema(description = "avatar url")
    private String avatarUrl;

    @Schema(description = "description")
    private String description;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
