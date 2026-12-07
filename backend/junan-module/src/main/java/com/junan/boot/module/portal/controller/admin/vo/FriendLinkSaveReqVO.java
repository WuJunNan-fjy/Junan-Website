package com.junan.boot.module.portal.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Friend Link Create/Update Request")
@Data
public class FriendLinkSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "网站名称不能为空")
    @Size(max = 20)
    private String name;

    @Schema(description = "url", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "网站地址不能为空")
    @Size(max = 100)
    private String url;

    @Schema(description = "avatar url")
    @Size(max = 500)
    private String avatarUrl;

    @Schema(description = "description")
    @Size(max = 255)
    private String description;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
