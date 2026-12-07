package com.junan.boot.module.music.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Schema(description = "Music Response")
@Data
public class MusicRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "title")
    private String title;

    @Schema(description = "artist")
    private String artist;

    @Schema(description = "duration, seconds")
    private Integer duration;

    @Schema(description = "cover image")
    private String coverImage;

    @Schema(description = "music url")
    private String musicUrl;

    @Schema(description = "lyric url")
    private String lyricUrl;

    @Schema(description = "has lyric: 0-no 1-yes")
    private Integer hasLyric;

    @Schema(description = "lyric type: lrc/json/txt")
    private String lyricType;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
