package com.junan.boot.module.music.controller.admin.vo;

import com.junan.boot.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Schema(description = "Music Page Request")
@Data
@EqualsAndHashCode(callSuper = true)
public class MusicPageReqVO extends PageParam {

    @Schema(description = "title, like match")
    private String title;

    @Schema(description = "artist, like match")
    private String artist;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
