package com.junan.boot.module.article.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.article.controller.app.vo.AppArticleArchiveRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleDetailRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticlePageReqVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleRespVO;
import com.junan.boot.module.article.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/article")
@Tag(name = "App - Article")
public class AppArticleController {

    @Resource
    private ArticleService articleService;

    @GetMapping("/list")
    @Operation(summary = "published article page (order by top + publish time desc)")
    @PermitAll
    public CommonResult<PageResult<AppArticleRespVO>> getArticleList(@Valid AppArticlePageReqVO pageReqVO) {
        return success(articleService.getPublishedArticlePage(pageReqVO));
    }

    @GetMapping("/detail")
    @Operation(summary = "article detail by slug (view count +1, with prev/next)")
    @Parameter(name = "slug", description = "article slug", required = true)
    @PermitAll
    public CommonResult<AppArticleDetailRespVO> getArticleDetail(@RequestParam("slug") String slug) {
        return success(articleService.getArticleDetailBySlug(slug));
    }

    @GetMapping("/archive")
    @Operation(summary = "article archive (grouped by year/month)")
    @PermitAll
    public CommonResult<List<AppArticleArchiveRespVO>> getArticleArchive() {
        return success(articleService.getArticleArchive());
    }

    @GetMapping("/search")
    @Operation(summary = "search published articles by keyword")
    @PermitAll
    public CommonResult<PageResult<AppArticleRespVO>> searchArticle(@Valid AppArticlePageReqVO pageReqVO) {
        return success(articleService.getPublishedArticlePage(pageReqVO));
    }

}
