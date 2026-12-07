package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Personal Info Create/Update Request")
@Data
public class PersonalInfoSaveReqVO {

    @Schema(description = "id, ignored (single record)")
    private Long id;

    @Schema(description = "nickname", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "昵称不能为空")
    @Size(max = 20)
    private String nickname;

    @Schema(description = "tag")
    @Size(max = 30)
    private String tag;

    @Schema(description = "description")
    @Size(max = 500)
    private String description;

    @Schema(description = "avatar")
    @Size(max = 500)
    private String avatar;

    @Schema(description = "website")
    @Size(max = 100)
    private String website;

    @Schema(description = "email")
    @Size(max = 50)
    private String email;

    @Schema(description = "github")
    @Size(max = 100)
    private String github;

    @Schema(description = "location")
    @Size(max = 50)
    private String location;

}
