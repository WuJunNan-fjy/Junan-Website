package com.junan.boot.module.portal.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionRespVO;
import com.junan.boot.module.portal.controller.app.vo.AppRssSubscribeReqVO;
import com.junan.boot.module.portal.dal.dataobject.RssSubscriptionDO;
import com.junan.boot.module.portal.dal.mysql.RssSubscriptionMapper;
import com.junan.boot.module.portal.service.RssSubscriptionService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.portal.enums.ErrorCodeConstants.RSS_SUBSCRIPTION_EMAIL_DUPLICATE;
import static com.junan.boot.module.portal.enums.ErrorCodeConstants.RSS_SUBSCRIPTION_NOT_EXISTS;

/**
 * RSS 订阅 Service 实现
 */
@Slf4j
@Service
@Validated
public class RssSubscriptionServiceImpl implements RssSubscriptionService {

    @Resource
    private RssSubscriptionMapper rssSubscriptionMapper;

    @Override
    public PageResult<RssSubscriptionRespVO> getSubscriptionPage(RssSubscriptionPageReqVO pageReqVO) {
        PageResult<RssSubscriptionDO> pageResult = rssSubscriptionMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, RssSubscriptionRespVO.class);
    }

    @Override
    public void deleteSubscription(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(id -> {
            if (rssSubscriptionMapper.selectById(id) == null) {
                throw exception(RSS_SUBSCRIPTION_NOT_EXISTS);
            }
        });
        rssSubscriptionMapper.deleteByIds(ids);
    }

    @Override
    public Long subscribe(AppRssSubscribeReqVO reqVO) {
        // 按邮箱去重：已存在订阅记录则拒绝重复订阅
        RssSubscriptionDO exists = rssSubscriptionMapper.selectByEmail(reqVO.getEmail());
        if (exists != null) {
            throw exception(RSS_SUBSCRIPTION_EMAIL_DUPLICATE);
        }
        RssSubscriptionDO subscription = new RssSubscriptionDO();
        subscription.setNickname(reqVO.getNickname());
        subscription.setEmail(reqVO.getEmail());
        subscription.setIsActive(1);
        rssSubscriptionMapper.insert(subscription);
        return subscription.getId();
    }

}
