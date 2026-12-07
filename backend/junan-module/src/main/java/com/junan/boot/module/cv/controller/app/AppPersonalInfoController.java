package com.junan.boot.module.cv.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoRespVO;
import com.junan.boot.module.cv.service.PersonalInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/personal-info")
@Tag(name = "App - Personal Info")
public class AppPersonalInfoController {

    @Resource
    private PersonalInfoService personalInfoService;

    @GetMapping
    @Operation(summary = "public personal info (single record)")
    @PermitAll
    public CommonResult<PersonalInfoRespVO> getPersonalInfo() {
        return success(personalInfoService.getPersonalInfo());
    }

}
