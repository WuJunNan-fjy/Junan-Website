package com.junan.boot.module.portal.controller.admin;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionRespVO;
import com.junan.boot.module.portal.service.RssSubscriptionService;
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
@RequestMapping("/junan/rss-subscription")
@Tag(name = "Admin - RSS Subscription")
public class RssSubscriptionController {

    @Resource
    private RssSubscriptionService rssSubscriptionService;

    @GetMapping("/page")
    @Operation(summary = "rss subscription page")
    @PreAuthorize("@ss.hasPermission('junan:rss-subscription:query')")
    public CommonResult<PageResult<RssSubscriptionRespVO>> getSubscriptionPage(@Valid RssSubscriptionPageReqVO pageReqVO) {
        return success(rssSubscriptionService.getSubscriptionPage(pageReqVO));
    }

    @DeleteMapping("/delete")
    @Operation(summary = "batch delete rss subscriptions")
    @Parameter(name = "ids", description = "subscription id list", required = true)
    @PreAuthorize("@ss.hasPermission('junan:rss-subscription:delete')")
    public CommonResult<Boolean> deleteSubscription(@RequestParam("ids") List<Long> ids) {
        rssSubscriptionService.deleteSubscription(ids);
        return success(true);
    }

}
