package com.junan.boot.module.article.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagRespVO;
import com.junan.boot.module.article.service.ArticleTagService;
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
@RequestMapping("/junan/article-tag")
@Tag(name = "App - Article Tag")
public class AppArticleTagController {

    @Resource
    private ArticleTagService articleTagService;

    @GetMapping("/list")
    @Operation(summary = "public tag list (only tags with published articles)")
    @PermitAll
    public CommonResult<List<ArticleTagRespVO>> getTagList() {
        return success(articleTagService.getPublishedTagList());
    }

}
