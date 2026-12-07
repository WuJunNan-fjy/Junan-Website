package com.junan.boot.module.cv.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.ProjectRespVO;
import com.junan.boot.module.cv.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/project")
@Tag(name = "App - Project")
public class AppProjectController {

    @Resource
    private ProjectService projectService;

    @GetMapping("/list")
    @Operation(summary = "public visible project list (order by sort)")
    @PermitAll
    public CommonResult<List<ProjectRespVO>> getProjectList() {
        return success(projectService.getProjectPublicList());
    }

}
