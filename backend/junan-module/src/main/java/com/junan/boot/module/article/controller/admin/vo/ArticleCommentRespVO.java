package com.junan.boot.module.article.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Article Comment Response")
@Data
public class ArticleCommentRespVO {

    @Schema(description = "comment id")
    private Long id;

    @Schema(description = "article id")
    private Long articleId;

    @Schema(description = "root comment id, 0 on root comment")
    private Long rootId;

    @Schema(description = "parent comment id, 0 on root comment")
    private Long parentId;

    @Schema(description = "parent comment nickname")
    private String parentNickname;

    @Schema(description = "content")
    private String content;

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "email")
    private String email;

    @Schema(description = "contact")
    private String contact;

    @Schema(description = "location")
    private String location;

    @Schema(description = "os")
    private String os;

    @Schema(description = "browser")
    private String browser;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "is approved: 0-pending 1-approved")
    private Integer isApproved;

    @Schema(description = "is markdown: 0-no 1-yes")
    private Integer isMarkdown;

    @Schema(description = "is secret: 0-no 1-yes")
    private Integer isSecret;

    @Schema(description = "is edited: 0-no 1-yes")
    private Integer isEdited;

    @Schema(description = "is admin reply: 0-no 1-yes")
    private Integer isAdminReply;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
