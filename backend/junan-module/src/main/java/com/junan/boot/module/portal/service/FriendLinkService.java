package com.junan.boot.module.portal.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkRespVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkSaveReqVO;
import com.junan.boot.module.portal.controller.app.vo.AppFriendLinkRespVO;

import java.util.List;

/**
 * 友情链接 Service 接口
 */
public interface FriendLinkService {

    Long createFriendLink(FriendLinkSaveReqVO createReqVO);

    void updateFriendLink(FriendLinkSaveReqVO updateReqVO);

    void deleteFriendLink(List<Long> ids);

    FriendLinkRespVO getFriendLink(Long id);

    PageResult<FriendLinkRespVO> getFriendLinkPage(FriendLinkPageReqVO pageReqVO);

    /**
     * 获得公开可见的友链列表（按 sort 排序）
     */
    List<AppFriendLinkRespVO> getFriendLinkPublicList();

}
