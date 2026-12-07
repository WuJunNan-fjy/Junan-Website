package com.junan.boot.module.article.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentRespVO;
import com.junan.boot.module.article.controller.app.vo.AppArticleCommentSubmitReqVO;
import com.junan.boot.module.article.service.ArticleCommentService;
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
@RequestMapping("/junan/article-comment")
@Tag(name = "App - Article Comment")
public class AppArticleCommentController {

    @Resource
    private ArticleCommentService articleCommentService;

    @GetMapping("/list")
    @Operation(summary = "approved comment tree of article")
    @Parameter(name = "articleId", description = "article id", required = true)
    @PermitAll
    public CommonResult<List<AppArticleCommentRespVO>> getCommentTree(@RequestParam("articleId") Long articleId) {
        return success(articleCommentService.getCommentTree(articleId));
    }

    @PostMapping("/submit")
    @Operation(summary = "submit comment (pending approve)")
    @PermitAll
    public CommonResult<Long> submitComment(@Valid @RequestBody AppArticleCommentSubmitReqVO reqVO) {
        return success(articleCommentService.submitComment(reqVO));
    }

}
