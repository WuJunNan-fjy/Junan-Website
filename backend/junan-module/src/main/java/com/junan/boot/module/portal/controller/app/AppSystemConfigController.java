package com.junan.boot.module.portal.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.portal.service.SystemConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/system-config")
@Tag(name = "App - System Config")
public class AppSystemConfigController {

    @Resource
    private SystemConfigService systemConfigService;

    @GetMapping("/map")
    @Operation(summary = "public config map (configKey -> configValue)")
    @PermitAll
    public CommonResult<Map<String, String>> getConfigMap() {
        return success(systemConfigService.getConfigMap());
    }

}
