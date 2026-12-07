package com.junan.boot.module.portal.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkRespVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkSaveReqVO;
import com.junan.boot.module.portal.service.FriendLinkService;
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
@RequestMapping("/junan/friend-link")
@Tag(name = "Admin - Friend Link")
public class FriendLinkController {

    @Resource
    private FriendLinkService friendLinkService;

    @GetMapping("/page")
    @Operation(summary = "friend link page")
    @PreAuthorize("@ss.hasPermission('junan:friend-link:query')")
    public CommonResult<PageResult<FriendLinkRespVO>> getFriendLinkPage(@Valid FriendLinkPageReqVO pageReqVO) {
        return success(friendLinkService.getFriendLinkPage(pageReqVO));
    }

    @GetMapping("/get")
    @Operation(summary = "get friend link")
    @Parameter(name = "id", description = "friend link id", required = true)
    @PreAuthorize("@ss.hasPermission('junan:friend-link:query')")
    public CommonResult<FriendLinkRespVO> getFriendLink(@RequestParam("id") Long id) {
        return success(friendLinkService.getFriendLink(id));
    }

    @PostMapping("/create")
    @Operation(summary = "create friend link")
    @PreAuthorize("@ss.hasPermission('junan:friend-link:create')")
    public CommonResult<Long> createFriendLink(@Valid @RequestBody FriendLinkSaveReqVO createReqVO) {
        return success(friendLinkService.createFriendLink(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "update friend link")
    @PreAuthorize("@ss.hasPermission('junan:friend-link:update')")
    public CommonResult<Boolean> updateFriendLink(@Valid @RequestBody FriendLinkSaveReqVO updateReqVO) {
        friendLinkService.updateFriendLink(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete friend links")
    @Parameter(name = "ids", description = "friend link id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:friend-link:delete')")
    public CommonResult<Boolean> deleteFriendLink(@RequestParam("ids") List<Long> ids) {
        friendLinkService.deleteFriendLink(ids);
        return success(true);
    }

}
