package com.junan.boot.module.portal.controller.app;

import com.junan.boot.framework.common.pojo.CommonResult;
import com.junan.boot.module.portal.controller.app.vo.AppRssSubscribeReqVO;
import com.junan.boot.module.portal.service.RssSubscriptionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.junan.boot.framework.common.pojo.CommonResult.success;

@RestController
@RequestMapping("/junan/rss-subscription")
@Tag(name = "App - RSS Subscription")
public class AppRssSubscriptionController {

    @Resource
    private RssSubscriptionService rssSubscriptionService;

    @PostMapping("/subscribe")
    @Operation(summary = "subscribe rss by email (dedup by email)")
    @PermitAll
    public CommonResult<Long> subscribe(@Valid @RequestBody AppRssSubscribeReqVO reqVO) {
        return success(rssSubscriptionService.subscribe(reqVO));
    }

}
