package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Schema(description = "Experience Response")
@Data
public class ExperienceRespVO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "type: 0-education 1-work 2-project")
    private Integer type;

    @Schema(description = "title")
    private String title;

    @Schema(description = "subtitle")
    private String subtitle;

    @Schema(description = "logo url")
    private String logoUrl;

    @Schema(description = "content")
    private String content;

    @Schema(description = "start date")
    private LocalDate startDate;

    @Schema(description = "end date")
    private LocalDate endDate;

    @Schema(description = "sort")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

    @Schema(description = "create time")
    private LocalDateTime createTime;

}
