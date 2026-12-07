package com.junan.boot.module.message.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Public Message Response")
@Data
public class MessagePublicRespVO {

    @Schema(description = "message id")
    private Long id;

    @Schema(description = "message type")
    private String type;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "content")
    private String content;

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "reply")
    private String reply;

    @Schema(description = "reply html")
    private String replyHtml;

    @Schema(description = "address")
    private String address;

    @Schema(description = "os")
    private String os;

    @Schema(description = "browser")
    private String browser;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
