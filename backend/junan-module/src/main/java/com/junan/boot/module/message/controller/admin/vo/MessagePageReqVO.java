package com.junan.boot.module.message.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Message Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class MessagePageReqVO extends PageParam {

    @Schema(description = "message type")
    private String type;

    @Schema(description = "nickname")
    private String nickname;

    @Schema(description = "status: 0-unread 1-read 2-replied 3-deleted")
    private Integer status;

    @Schema(description = "begin time")
    private String beginTime;

    @Schema(description = "end time")
    private String endTime;

}
