package com.junan.boot.module.cv.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaSaveReqVO;
import com.junan.boot.module.cv.service.SocialMediaService;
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
@RequestMapping("/junan/social-media")
@Tag(name = "Admin - Social Media")
public class SocialMediaController {

    @Resource
    private SocialMediaService socialMediaService;

    @GetMapping("/page")
    @Operation(summary = "social media page")
    @PreAuthorize("@ss.hasPermission('junan:social-media:query')")
    public CommonResult<PageResult<SocialMediaRespVO>> getSocialMediaPage(@Valid SocialMediaPageReqVO pageReqVO) {
        return success(socialMediaService.getSocialMediaPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get social media")
    @Parameter(name = "id", description = "social media id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:social-media:query')")
    public CommonResult<SocialMediaRespVO> getSocialMedia(@RequestParam("id") Long id) {
        return success(socialMediaService.getSocialMedia(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create social media")
    @PreAuthorize("@ss.hasPermission('junan:social-media:create')")
    public CommonResult<Long> createSocialMedia(@Valid @RequestBody SocialMediaSaveReqVO createReqVO) {
        return success(socialMediaService.createSocialMedia(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update social media")
    @PreAuthorize("@ss.hasPermission('junan:social-media:update')")
    public CommonResult<Boolean> updateSocialMedia(@Valid @RequestBody SocialMediaSaveReqVO updateReqVO) {
        socialMediaService.updateSocialMedia(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete social medias")
    @Parameter(name = "ids", description = "social media id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:social-media:delete')")
    public CommonResult<Boolean> deleteSocialMedia(@RequestParam("ids") List<Long> ids) {
        socialMediaService.deleteSocialMedia(ids);
        return success(true);
    }

}
