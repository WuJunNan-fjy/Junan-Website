package com.junan.boot.module.bookmark.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkPageReqVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkRespVO;
import com.junan.boot.module.bookmark.controller.admin.vo.BookmarkSaveReqVO;
import com.junan.boot.module.bookmark.service.BookmarkService;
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
@RequestMapping("/junan/bookmark")
@Tag(name = "Admin - Bookmark")
public class BookmarkController {

    @Resource
    private BookmarkService bookmarkService;

    @GetMapping("/page")
    @Operation(summary = "bookmark page")
    @PreAuthorize("@ss.hasPermission('junan:bookmark:query')")
    public CommonResult<PageResult<BookmarkRespVO>> getBookmarkPage(@Valid BookmarkPageReqVO pageReqVO) {
        return success(bookmarkService.getBookmarkPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get bookmark")
    @Parameter(name = "id", description = "bookmark id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:bookmark:query')")
    public CommonResult<BookmarkRespVO> getBookmark(@RequestParam("id") Long id) {
        return success(bookmarkService.getBookmark(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create bookmark")
    @PreAuthorize("@ss.hasPermission('junan:bookmark:create')")
    public CommonResult<Long> createBookmark(@Valid @RequestBody BookmarkSaveReqVO createReqVO) {
        return success(bookmarkService.createBookmark(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update bookmark")
    @PreAuthorize("@ss.hasPermission('junan:bookmark:update')")
    public CommonResult<Boolean> updateBookmark(@Valid @RequestBody BookmarkSaveReqVO updateReqVO) {
        bookmarkService.updateBookmark(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete bookmarks")
    @Parameter(name = "ids", description = "bookmark id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:bookmark:delete')")
    public CommonResult<Boolean> deleteBookmark(@RequestParam("ids") List<Long> ids) {
        bookmarkService.deleteBookmark(ids);
        return success(true);
    }

}
