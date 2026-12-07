package com.junan.boot.module.statistics.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogPageReqVO;
import com.junan.boot.module.statistics.controller.admin.vo.ViewLogRespVO;
import com.junan.boot.module.statistics.service.ViewLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/view-log")
@Tag(name = "Admin - View Log")
public class AdminViewLogController {

    @Resource
    private ViewLogService viewLogService;

    @GetMapping("/page")
    @Operation(summary = "view log page")
    @PreAuthorize("@ss.hasPermission('junan:view-log:query')")
    public CommonResult<PageResult<ViewLogRespVO>> getViewLogPage(@Valid ViewLogPageReqVO pageReqVO) {
        return success(viewLogService.getViewLogPage(pageReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete view logs")
    @Parameter(name = "ids", description = "view log id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:view-log:delete')")
    public CommonResult<Boolean> deleteViewLog(@RequestParam("ids") List<Long> ids) {
        viewLogService.deleteViewLog(ids);
        return success(true);
    }

}
