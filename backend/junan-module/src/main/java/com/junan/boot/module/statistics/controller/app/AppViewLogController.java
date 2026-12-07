package com.junan.boot.module.statistics.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.statistics.controller.app.vo.ViewLogTrackReqVO;
import com.junan.boot.module.statistics.service.ViewLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/view-log")
@Tag(name = "App - View Log")
public class AppViewLogController {

    @Resource
    private ViewLogService viewLogService;

    @PostMapping("/track")
    @Operation(summary = "track page view (public, no login)")
    @PermitAll
    public CommonResult<Long> trackViewLog(@Valid @RequestBody ViewLogTrackReqVO reqVO) {
        return success(viewLogService.trackViewLog(reqVO));
    }

}
