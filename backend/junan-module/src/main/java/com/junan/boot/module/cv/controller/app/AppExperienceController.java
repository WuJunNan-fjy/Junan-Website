package com.junan.boot.module.cv.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceRespVO;
import com.junan.boot.module.cv.service.ExperienceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/experience")
@Tag(name = "App - Experience")
public class AppExperienceController {

    @Resource
    private ExperienceService experienceService;

    @GetMapping("/list")
    @Operation(summary = "public visible experience list (order by sort)")
    @PermitAll
    public CommonResult<List<ExperienceRespVO>> getExperienceList(
            @RequestParam(value = "type", required = false) Integer type) {
        return success(experienceService.getExperiencePublicList(type));
    }

}
