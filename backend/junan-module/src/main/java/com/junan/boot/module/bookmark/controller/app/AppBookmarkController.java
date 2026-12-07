package com.junan.boot.module.bookmark.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkCategoryRespVO;
import com.junan.boot.module.bookmark.controller.app.vo.AppBookmarkRespVO;
import com.junan.boot.module.bookmark.service.BookmarkCategoryService;
import com.junan.boot.module.bookmark.service.BookmarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/bookmark")
@Tag(name = "App - Bookmark")
public class AppBookmarkController {

    @Resource
    private BookmarkService bookmarkService;
    @Resource
    private BookmarkCategoryService bookmarkCategoryService;

    @GetMapping("/categories")
    @Operation(summary = "public visible bookmark category list (order by sort)")
    @PermitAll
    public CommonResult<List<AppBookmarkCategoryRespVO>> getCategoryList() {
        return success(bookmarkCategoryService.getCategoryPublicList());
    }

    @GetMapping("/list")
    @Operation(summary = "public visible bookmark list by category (order by sort)")
    @Parameter(name = "categoryId", description = "category id, optional")
    @PermitAll
    public CommonResult<List<AppBookmarkRespVO>> getBookmarkList(
            @RequestParam(value = "categoryId", required = false) Long categoryId) {
        return success(bookmarkService.getBookmarkPublicList(categoryId));
    }

}
