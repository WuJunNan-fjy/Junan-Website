package com.junan.boot.module.portal.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "App Friend Link Response")
@Data
public class AppFriendLinkRespVO {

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

}
