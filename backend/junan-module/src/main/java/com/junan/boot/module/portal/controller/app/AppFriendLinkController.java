package com.junan.boot.module.portal.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.portal.controller.app.vo.AppFriendLinkRespVO;
import com.junan.boot.module.portal.service.FriendLinkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/friend-link")
@Tag(name = "App - Friend Link")
public class AppFriendLinkController {

    @Resource
    private FriendLinkService friendLinkService;

    @GetMapping("/list")
    @Operation(summary = "public visible friend link list (order by sort)")
    @PermitAll
    public CommonResult<List<AppFriendLinkRespVO>> getFriendLinkList() {
        return success(friendLinkService.getFriendLinkPublicList());
    }

}
