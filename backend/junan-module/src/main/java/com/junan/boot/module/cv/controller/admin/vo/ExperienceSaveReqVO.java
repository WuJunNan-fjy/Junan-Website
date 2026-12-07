package com.junan.boot.module.cv.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;

@Schema(description = "Experience Create/Update Request")
@Data
public class ExperienceSaveReqVO {

    @Schema(description = "id, null on create")
    private Long id;

    @Schema(description = "type: 0-education 1-work 2-project", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "经历类型不能为空")
    private Integer type;

    @Schema(description = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "标题不能为空")
    @Size(max = 50)
    private String title;

    @Schema(description = "subtitle")
    @Size(max = 100)
    private String subtitle;

    @Schema(description = "logo url")
    @Size(max = 500)
    private String logoUrl;

    @Schema(description = "content", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "内容不能为空")
    private String content;

    @Schema(description = "start date", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "开始时间不能为空")
    private LocalDate startDate;

    @Schema(description = "end date")
    private LocalDate endDate;

    @Schema(description = "sort, smaller first")
    private Integer sort;

    @Schema(description = "is visible: 0-no 1-yes")
    private Integer isVisible;

}
