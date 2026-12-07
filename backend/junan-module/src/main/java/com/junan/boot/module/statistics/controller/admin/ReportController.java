package com.junan.boot.module.statistics.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.statistics.controller.admin.vo.ArticleViewTopVO;
import com.junan.boot.module.statistics.controller.admin.vo.ProvinceCountVO;
import com.junan.boot.module.statistics.controller.admin.vo.ReportOverviewVO;
import com.junan.boot.module.statistics.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/report")
@Tag(name = "Admin - Report")
public class ReportController {

    @Resource
    private ReportService reportService;

    @GetMapping("/overview")
    @Operation(summary = "report overview")
    @PreAuthorize("@ss.hasPermission('junan:report:query')")
    public CommonResult<ReportOverviewVO> getOverview() {
        return success(reportService.getOverview());
    }

    @GetMapping("/province-distribution")
    @Operation(summary = "province distribution of recent 30 days")
    @PreAuthorize("@ss.hasPermission('junan:report:query')")
    public CommonResult<List<ProvinceCountVO>> getProvinceDistribution() {
        return success(reportService.getProvinceDistribution());
    }

    @GetMapping("/article-view-top10")
    @Operation(summary = "article view top 10")
    @PreAuthorize("@ss.hasPermission('junan:report:query')")
    public CommonResult<List<ArticleViewTopVO>> getArticleViewTop10() {
        return success(reportService.getArticleViewTop10());
    }

}
