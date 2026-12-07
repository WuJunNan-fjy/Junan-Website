package com.junan.boot.module.cv.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.ExperiencePageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceSaveReqVO;
import com.junan.boot.module.cv.service.ExperienceService;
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
@RequestMapping("/junan/experience")
@Tag(name = "Admin - Experience")
public class ExperienceController {

    @Resource
    private ExperienceService experienceService;

    @GetMapping("/page")
    @Operation(summary = "experience page")
    @PreAuthorize("@ss.hasPermission('junan:experience:query')")
    public CommonResult<PageResult<ExperienceRespVO>> getExperiencePage(@Valid ExperiencePageReqVO pageReqVO) {
        return success(experienceService.getExperiencePage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get experience")
    @Parameter(name = "id", description = "experience id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:experience:query')")
    public CommonResult<ExperienceRespVO> getExperience(@RequestParam("id") Long id) {
        return success(experienceService.getExperience(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create experience")
    @PreAuthorize("@ss.hasPermission('junan:experience:create')")
    public CommonResult<Long> createExperience(@Valid @RequestBody ExperienceSaveReqVO createReqVO) {
        return success(experienceService.createExperience(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update experience")
    @PreAuthorize("@ss.hasPermission('junan:experience:update')")
    public CommonResult<Boolean> updateExperience(@Valid @RequestBody ExperienceSaveReqVO updateReqVO) {
        experienceService.updateExperience(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete experiences")
    @Parameter(name = "ids", description = "experience id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:experience:delete')")
    public CommonResult<Boolean> deleteExperience(@RequestParam("ids") List<Long> ids) {
        experienceService.deleteExperience(ids);
        return success(true);
    }

}
