package com.junan.boot.module.cv.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaRespVO;
import com.junan.boot.module.cv.service.SocialMediaService;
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
@RequestMapping("/junan/social-media")
@Tag(name = "App - Social Media")
public class AppSocialMediaController {

    @Resource
    private SocialMediaService socialMediaService;

    @GetMapping("/list")
    @Operation(summary = "public visible social media list (order by sort)")
    @PermitAll
    public CommonResult<List<SocialMediaRespVO>> getSocialMediaList() {
        return success(socialMediaService.getSocialMediaPublicList());
    }

}
