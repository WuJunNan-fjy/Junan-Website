package com.junan.boot.module.portal.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionRespVO;
import com.junan.boot.module.portal.controller.app.vo.AppRssSubscribeReqVO;

import java.util.List;

/**
 * RSS 订阅 Service 接口
 */
public interface RssSubscriptionService {

    PageResult<RssSubscriptionRespVO> getSubscriptionPage(RssSubscriptionPageReqVO pageReqVO);

    void deleteSubscription(List<Long> ids);

    /**
     * 访客邮箱订阅（校验邮箱格式、按邮箱去重）
     */
    Long subscribe(AppRssSubscribeReqVO reqVO);

}
