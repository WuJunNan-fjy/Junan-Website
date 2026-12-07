package com.junan.boot.module.message.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Schema(description = "Reply Message Request")
@Data
public class MessageReplyReqVO {

    @Schema(description = "message id")
    @NotNull(message = "id cannot be empty")
    private Long id;

    @Schema(description = "reply content")
    @NotBlank(message = "reply cannot be empty")
    @Size(max = 2000)
    private String reply;

    @Schema(description = "reply html")
    private String replyHtml;

}
