package com.junan.boot.module.music.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Music Create/Update Request")
@Data
public class MusicSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "音乐标题不能为空")
    @Size(max = 50)
    private String title;

    @Schema(description = "artist")
    @Size(max = 50)
    private String artist;

    @Schema(description = "duration, seconds")
    private Integer duration;

    @Schema(description = "cover image")
    @Size(max = 500)
    private String coverImage;

    @Schema(description = "music url", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "音频文件不能为空")
    @Size(max = 500)
    private String musicUrl;

    @Schema(description = "lyric url")
    @Size(max = 500)
    private String lyricUrl;

    @Schema(description = "has lyric: 0-no 1-yes")
    private Integer hasLyric;

    @Schema(description = "lyric type: lrc/json/txt")
    @Size(max = 10)
    private String lyricType;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
