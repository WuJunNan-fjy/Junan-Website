package com.junan.boot.module.statistics.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Schema(description = "Daily View Count VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DailyViewCountVO {

    @Schema(description = "date")
    private LocalDate date;

    @Schema(description = "view count")
    private Long count;

}
