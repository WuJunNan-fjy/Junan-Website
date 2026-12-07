package com.junan.boot.module.portal.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "RSS Subscription Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class RssSubscriptionPageReqVO extends PageParam {

    @Schema(description = "nickname, like match")
    private String nickname;

    @Schema(description = "email, like match")
    private String email;

    @Schema(description = "is active: 0-no 1-yes")
    private Integer isActive;

}
