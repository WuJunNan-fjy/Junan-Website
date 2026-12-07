package com.junan.boot.module.portal.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.portal.controller.admin.vo.SystemConfigRespVO;
import com.junan.boot.module.portal.controller.admin.vo.SystemConfigSaveReqVO;
import com.junan.boot.module.portal.service.SystemConfigService;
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
@RequestMapping("/junan/system-config")
@Tag(name = "Admin - System Config")
public class SystemConfigController {

    @Resource
    private SystemConfigService systemConfigService;

    @GetMapping("/list")
    @Operation(summary = "system config list")
    @Parameter(name = "configType", description = "config type, optional")
    @PreAuthorize("@ss.hasPermission('junan:system-config:query')")
    public CommonResult<List<SystemConfigRespVO>> getConfigList(
            @RequestParam(value = "configType", required = false) String configType) {
        return success(systemConfigService.getConfigList(configType));
    }

    @PutMapping("/update-batch")
    @Operation(summary = "batch update system configs (by key, insert when absent)")
    @PreAuthorize("@ss.hasPermission('junan:system-config:update')")
    public CommonResult<Boolean> updateConfigBatch(@Valid @RequestBody List<SystemConfigSaveReqVO> reqVOList) {
        systemConfigService.updateConfigBatch(reqVOList);
        return success(true);
    }

}
