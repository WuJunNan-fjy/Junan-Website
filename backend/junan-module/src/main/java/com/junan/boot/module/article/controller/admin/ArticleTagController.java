package com.junan.boot.module.article.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagRespVO;
import com.junan.boot.module.article.controller.admin.vo.ArticleTagSaveReqVO;
import com.junan.boot.module.article.service.ArticleTagService;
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
@RequestMapping("/junan/article-tag")
@Tag(name = "Admin - Article Tag")
public class ArticleTagController {

    @Resource
    private ArticleTagService articleTagService;

    @GetMapping("/list")
    @Operation(summary = "article tag list")
    @PreAuthorize("@ss.hasPermission('junan:article-tag:query')")
    public CommonResult<List<ArticleTagRespVO>> getTagList() {
        return success(articleTagService.getTagList());
    }

    @GetMapping("/get")
    @Operation(summary = "get article tag")
    @Parameter(name = "id", description = "tag id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article-tag:query')")
    public CommonResult<ArticleTagRespVO> getTag(@RequestParam("id") Long id) {
        return success(articleTagService.getTag(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create article tag")
    @PreAuthorize("@ss.hasPermission('junan:article-tag:create')")
    public CommonResult<Long> createTag(@Valid @RequestBody ArticleTagSaveReqVO createReqVO) {
        return success(articleTagService.createTag(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update article tag")
    @PreAuthorize("@ss.hasPermission('junan:article-tag:update')")
    public CommonResult<Boolean> updateTag(@Valid @RequestBody ArticleTagSaveReqVO updateReqVO) {
        articleTagService.updateTag(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete article tags")
    @Parameter(name = "ids", description = "tag id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:article-tag:delete')")
    public CommonResult<Boolean> deleteTag(@RequestParam("ids") List<Long> ids) {
        articleTagService.deleteTag(ids);
        return success(true);
    }

}
