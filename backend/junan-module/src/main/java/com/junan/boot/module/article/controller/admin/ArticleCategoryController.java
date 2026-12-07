package com.junan.boot.module.article.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategoryRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCategorySaveReqVO;
import com.junan.boot.module.article.service.ArticleCategoryService;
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
@RequestMapping("/junan/article-category")
@Tag(name = "Admin - Article Category")
public class ArticleCategoryController {

    @Resource
    private ArticleCategoryService articleCategoryService;

    @GetMapping("/list")
    @Operation(summary = "article category list")
    @PreAuthorize("@ss.hasPermission('junan:article-category:query')")
    public CommonResult<List<ArticleCategoryRespVO>> getCategoryList() {
        return success(articleCategoryService.getCategoryList());
    }

    @GetMapping("/get")
    @Operation(summary = "get article category")
    @Parameter(name = "id", description = "category id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article-category:query')")
    public CommonResult<ArticleCategoryRespVO> getCategory(@RequestParam("id") Long id) {
        return success(articleCategoryService.getCategory(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create article category")
    @PreAuthorize("@ss.hasPermission('junan:article-category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody ArticleCategorySaveReqVO createReqVO) {
        return success(articleCategoryService.createCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update article category")
    @PreAuthorize("@ss.hasPermission('junan:article-category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody ArticleCategorySaveReqVO updateReqVO) {
        articleCategoryService.updateCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete article categories")
    @Parameter(name = "ids", description = "category id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article-category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("ids") List<Long> ids) {
        articleCategoryService.deleteCategory(ids);
        return success(true);
    }

}
