package com.junan.boot.module.article.controller.app.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "App Article Comment Response (tree node)")
@Data
public class AppArticleCommentRespVO {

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

    @Schema(description = "content html")
    private String contentHtml;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "location")
    private String location;

    @Schema(description = "os")
    private String os;

    @Schema(description = "browser")
    private String browser;

    @Schema(description = "is admin reply: 0-no 1-yes")
    private Integer isAdminReply;

    @Schema(description = "create time")
    private LocalDateTime createTime;

    @Schema(description = "children comments (replies of the root comment)")
    private List<AppArticleCommentRespVO> children;

}
