package com.junan.boot.module.article.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategoryRespVO;
import com.junan.boot.module.article.service.ArticleCategoryService;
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
@RequestMapping("/junan/article-category")
@Tag(name = "App - Article Category")
public class AppArticleCategoryController {

    @Resource
    private ArticleCategoryService articleCategoryService;

    @GetMapping("/list")
    @Operation(summary = "public category list (only categories with published articles)")
    @PermitAll
    public CommonResult<List<ArticleCategoryRespVO>> getCategoryList() {
        return success(articleCategoryService.getPublishedCategoryList());
    }

}
