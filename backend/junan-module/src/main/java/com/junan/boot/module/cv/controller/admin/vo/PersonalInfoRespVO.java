package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Personal Info Response")
@Data
public class PersonalInfoRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "tag")
    private String tag;

    @Schema(description = "description")
    private String description;

    @Schema(description = "avatar")
    private String avatar;

    @Schema(description = "website")
    private String website;

    @Schema(description = "email")
    private String email;

    @Schema(description = "github")
    private String github;

    @Schema(description = "location")
    private String location;

    @Schema(description = "update time")
    private LocalDateTime updateTime;

}
