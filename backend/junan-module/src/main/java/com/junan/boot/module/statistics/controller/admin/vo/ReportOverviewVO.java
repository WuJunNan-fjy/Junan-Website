package com.junan.boot.module.statistics.controller.admin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "Report Overview VO")
@Data
public class ReportOverviewVO {

    @Schema(description = "文章总数")
    private Long articleTotalCount;

    @Schema(description = "已发布文章数")
    private Long articlePublishedCount;

    @Schema(description = "评论总数")
    private Long commentTotalCount;

    @Schema(description = "留言总数")
    private Long messageTotalCount;

    @Schema(description = "文章总浏览量")
    private Long totalViewCount;

    @Schema(description = "今日 PV")
    private Long todayViewCount;

    @Schema(description = "近 7 天 PV 趋势")
    private List<DailyViewCountVO> viewTrend;

}
