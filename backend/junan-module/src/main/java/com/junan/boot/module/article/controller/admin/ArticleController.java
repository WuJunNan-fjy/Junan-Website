package com.junan.boot.module.article.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.article.controller.admin.vo.*;
import com.junan.boot.module.article.service.ArticleService;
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
@RequestMapping("/junan/article")
@Tag(name = "Admin - Article")
public class ArticleController {

    @Resource
    private ArticleService articleService;

    @GetMapping("/page")
    @Operation(summary = "article page")
    @PreAuthorize("@ss.hasPermission('junan:article:query')")
    public CommonResult<PageResult<ArticleRespVO>> getArticlePage(@Valid ArticlePageReqVO pageReqVO) {
        return success(articleService.getArticlePage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get article detail")
    @Parameter(name = "id", description = "article id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article:query')")
    public CommonResult<ArticleRespVO> getArticle(@RequestParam("id") Long id) {
        return success(articleService.getArticle(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create article")
    @PreAuthorize("@ss.hasPermission('junan:article:create')")
    public CommonResult<Long> createArticle(@Valid @RequestBody ArticleSaveReqVO createReqVO) {
        return success(articleService.createArticle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update article")
    @PreAuthorize("@ss.hasPermission('junan:article:update')")
    public CommonResult<Boolean> updateArticle(@Valid @RequestBody ArticleSaveReqVO updateReqVO) {
        articleService.updateArticle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete articles")
    @Parameter(name = "ids", description = "article id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article:delete')")
    public CommonResult<Boolean> deleteArticle(@RequestParam("ids") List<Long> ids) {
        articleService.deleteArticle(ids);
        return success(true);
    }

    @PutMapping("/publish")
    @Operation(summary = "publish/cancel article")
    @PreAuthorize("@ss.hasPermission('junan:article:update')")
    public CommonResult<Boolean> publishArticle(@Valid @RequestBody ArticlePublishReqVO reqVO) {
        articleService.publishArticle(reqVO.getId(), reqVO.getIsPublished());
        return success(true);
    }

    @PutMapping("/top")
    @Operation(summary = "top/cancel-top article")
    @PreAuthorize("@ss.hasPermission('junan:article:update')")
    public CommonResult<Boolean> topArticle(@Valid @RequestBody ArticleTopReqVO reqVO) {
        articleService.topArticle(reqVO.getId(), reqVO.getIsTop());
        return success(true);
    }

}
