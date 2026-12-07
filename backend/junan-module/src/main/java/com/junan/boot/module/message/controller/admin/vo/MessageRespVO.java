package com.junan.boot.module.message.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Message Response")
@Data
public class MessageRespVO {

    @Schema(description = "message id")
    private Long id;

    @Schema(description = "message type")
    private String type;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "contact")
    private String contact;

    @Schema(description = "content")
    private String content;

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "status")
    private Integer status;

    @Schema(description = "reply")
    private String reply;

    @Schema(description = "reply html")
    private String replyHtml;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "email")
    private String email;

    @Schema(description = "os")
    private String os;

    @Schema(description = "browser")
    private String browser;

    @Schema(description = "address")
    private String address;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
