package com.junan.boot.module.cv.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.SkillPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillSaveReqVO;
import com.junan.boot.module.cv.service.SkillService;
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
@RequestMapping("/junan/skill")
@Tag(name = "Admin - Skill")
public class SkillController {

    @Resource
    private SkillService skillService;

    @GetMapping("/page")
    @Operation(summary = "skill page")
    @PreAuthorize("@ss.hasPermission('junan:skill:query')")
    public CommonResult<PageResult<SkillRespVO>> getSkillPage(@Valid SkillPageReqVO pageReqVO) {
        return success(skillService.getSkillPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get skill")
    @Parameter(name = "id", description = "skill id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:skill:query')")
    public CommonResult<SkillRespVO> getSkill(@RequestParam("id") Long id) {
        return success(skillService.getSkill(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create skill")
    @PreAuthorize("@ss.hasPermission('junan:skill:create')")
    public CommonResult<Long> createSkill(@Valid @RequestBody SkillSaveReqVO createReqVO) {
        return success(skillService.createSkill(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update skill")
    @PreAuthorize("@ss.hasPermission('junan:skill:update')")
    public CommonResult<Boolean> updateSkill(@Valid @RequestBody SkillSaveReqVO updateReqVO) {
        skillService.updateSkill(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete skills")
    @Parameter(name = "ids", description = "skill id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:skill:delete')")
    public CommonResult<Boolean> deleteSkill(@RequestParam("ids") List<Long> ids) {
        skillService.deleteSkill(ids);
        return success(true);
    }

}
