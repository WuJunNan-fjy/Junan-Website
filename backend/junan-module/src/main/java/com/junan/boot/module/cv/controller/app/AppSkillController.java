package com.junan.boot.module.cv.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.SkillRespVO;
import com.junan.boot.module.cv.service.SkillService;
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
@RequestMapping("/junan/skill")
@Tag(name = "App - Skill")
public class AppSkillController {

    @Resource
    private SkillService skillService;

    @GetMapping("/list")
    @Operation(summary = "public visible skill list (order by sort)")
    @PermitAll
    public CommonResult<List<SkillRespVO>> getSkillList(
            @RequestParam(value = "category", required = false) String category) {
        return success(skillService.getSkillPublicList(category));
    }

}
