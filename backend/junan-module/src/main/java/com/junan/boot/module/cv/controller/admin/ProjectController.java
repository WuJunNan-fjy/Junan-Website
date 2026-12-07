package com.junan.boot.module.cv.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.ProjectPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ProjectSaveReqVO;
import com.junan.boot.module.cv.service.ProjectService;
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
@RequestMapping("/junan/project")
@Tag(name = "Admin - Project")
public class ProjectController {

    @Resource
    private ProjectService projectService;

    @GetMapping("/page")
    @Operation(summary = "project page")
    @PreAuthorize("@ss.hasPermission('junan:project:query')")
    public CommonResult<PageResult<ProjectRespVO>> getProjectPage(@Valid ProjectPageReqVO pageReqVO) {
        return success(projectService.getProjectPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get project")
    @Parameter(name = "id", description = "project id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:project:query')")
    public CommonResult<ProjectRespVO> getProject(@RequestParam("id") Long id) {
        return success(projectService.getProject(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create project")
    @PreAuthorize("@ss.hasPermission('junan:project:create')")
    public CommonResult<Long> createProject(@Valid @RequestBody ProjectSaveReqVO createReqVO) {
        return success(projectService.createProject(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update project")
    @PreAuthorize("@ss.hasPermission('junan:project:update')")
    public CommonResult<Boolean> updateProject(@Valid @RequestBody ProjectSaveReqVO updateReqVO) {
        projectService.updateProject(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete projects")
    @Parameter(name = "ids", description = "project id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:project:delete')")
    public CommonResult<Boolean> deleteProject(@RequestParam("ids") List<Long> ids) {
        projectService.deleteProject(ids);
        return success(true);
    }

}
