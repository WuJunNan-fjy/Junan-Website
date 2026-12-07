package com.junan.boot.module.cv.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoRespVO;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoSaveReqVO;
import com.junan.boot.module.cv.service.PersonalInfoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/personal-info")
@Tag(name = "Admin - Personal Info")
public class PersonalInfoController {

    @Resource
    private PersonalInfoService personalInfoService;

    @GetMapping
    @Operation(summary = "get personal info (single record)")
    @PreAuthorize("@ss.hasPermission('junan:personal-info:query')")
    public CommonResult<PersonalInfoRespVO> getPersonalInfo() {
        return success(personalInfoService.getPersonalInfo());
    }

    @PutMapping
    @Operation(summary = "update personal info (insert when absent)")
    @PreAuthorize("@ss.hasPermission('junan:personal-info:update')")
    public CommonResult<Boolean> updatePersonalInfo(@Valid @RequestBody PersonalInfoSaveReqVO reqVO) {
        personalInfoService.updatePersonalInfo(reqVO);
        return success(true);
    }

}
