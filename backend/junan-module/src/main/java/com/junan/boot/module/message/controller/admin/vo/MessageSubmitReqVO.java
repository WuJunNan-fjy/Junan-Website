package com.junan.boot.module.message.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Submit Message Request")
@Data
public class MessageSubmitReqVO {

    @Schema(description = "message type")
    @Size(max = 50)
    private String type;

    @Schema(description = "nickname")
    @Size(max = 50)
    private String nickname;

    @Schema(description = "contact")
    @Size(max = 100)
    private String contact;

    @Schema(description = "content", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "content cannot be empty")
    @Size(max = 2000)
    private String content;

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "email")
    @Size(max = 100)
    private String email;

}
