package com.junan.boot.module.article.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentPageReqVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleCommentUpdateReqVO;
import com.junan.boot.module.article.service.ArticleCommentService;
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
@RequestMapping("/junan/article-comment")
@Tag(name = "Admin - Article Comment")
public class ArticleCommentController {

    @Resource
    private ArticleCommentService articleCommentService;

    @GetMapping("/page")
    @Operation(summary = "article comment page")
    @PreAuthorize("@ss.hasPermission('junan:article-comment:query')")
    public CommonResult<PageResult<ArticleCommentRespVO>> getCommentPage(@Valid ArticleCommentPageReqVO pageReqVO) {
        return success(articleCommentService.getCommentPage(pageReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "approve/reject comment")
    @PreAuthorize("@ss.hasPermission('junan:article-comment:update')")
    public CommonResult<Boolean> updateComment(@Valid @RequestBody ArticleCommentUpdateReqVO reqVO) {
        articleCommentService.updateComment(reqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete comments")
    @Parameter(name = "ids", description = "comment id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article-comment:delete')")
    public CommonResult<Boolean> deleteComment(@RequestParam("ids") List<Long> ids) {
        articleCommentService.deleteComment(ids);
        return success(true);
    }

}
