package com.junan.boot.module.bookmark.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategoryRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkCategorySaveReqVO;
import com.junan.boot.module.bookmark.service.BookmarkCategoryService;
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
@RequestMapping("/junan/bookmark-category")
@Tag(name = "Admin - Bookmark Category")
public class BookmarkCategoryController {

    @Resource
    private BookmarkCategoryService bookmarkCategoryService;

    @GetMapping("/page")
    @Operation(summary = "bookmark category page")
    @PreAuthorize("@ss.hasPermission('junan:bookmark-category:query')")
    public CommonResult<PageResult<BookmarkCategoryRespVO>> getCategoryPage(@Valid BookmarkCategoryPageReqVO pageReqVO) {
        return success(bookmarkCategoryService.getCategoryPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get bookmark category")
    @Parameter(name = "id", description = "category id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:bookmark-category:query')")
    public CommonResult<BookmarkCategoryRespVO> getCategory(@RequestParam("id") Long id) {
        return success(bookmarkCategoryService.getCategory(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create bookmark category")
    @PreAuthorize("@ss.hasPermission('junan:bookmark-category:create')")
    public CommonResult<Long> createCategory(@Valid @RequestBody BookmarkCategorySaveReqVO createReqVO) {
        return success(bookmarkCategoryService.createCategory(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update bookmark category")
    @PreAuthorize("@ss.hasPermission('junan:bookmark-category:update')")
    public CommonResult<Boolean> updateCategory(@Valid @RequestBody BookmarkCategorySaveReqVO updateReqVO) {
        bookmarkCategoryService.updateCategory(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete bookmark categories")
    @Parameter(name = "ids", description = "category id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:bookmark-category:delete')")
    public CommonResult<Boolean> deleteCategory(@RequestParam("ids") List<Long> ids) {
        bookmarkCategoryService.deleteCategory(ids);
        return success(true);
    }

}
