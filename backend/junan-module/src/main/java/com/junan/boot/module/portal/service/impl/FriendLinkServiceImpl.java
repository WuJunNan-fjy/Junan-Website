package com.junan.boot.module.portal.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkPageReqVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkRespVO;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkSaveReqVO;
import com.junan.boot.module.portal.controller.app.vo.AppFriendLinkRespVO;
import com.junan.boot.module.portal.dal.dataobject.FriendLinkDO;
import com.junan.boot.module.portal.dal.mysql.FriendLinkMapper;
import com.junan.boot.module.portal.service.FriendLinkService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.portal.enums.ErrorCodeConstants.FRIEND_LINK_NOT_EXISTS;

/**
 * 友情链接 Service 实现
 */
@Slf4j
@Service
@Validated
public class FriendLinkServiceImpl implements FriendLinkService {

    @Resource
    private FriendLinkMapper friendLinkMapper;

    @Override
    public Long createFriendLink(FriendLinkSaveReqVO createReqVO) {
        FriendLinkDO friendLink = BeanUtils.toBean(createReqVO, FriendLinkDO.class);
        friendLink.setId(null);
        if (friendLink.getSort() == null) {
            friendLink.setSort(0);
        }
        if (friendLink.getIsVisible() == null) {
            friendLink.setIsVisible(1);
        }
        friendLinkMapper.insert(friendLink);
        return friendLink.getId();
    }

    @Override
    public void updateFriendLink(FriendLinkSaveReqVO updateReqVO) {
        validateFriendLinkExists(updateReqVO.getId());
        FriendLinkDO friendLink = BeanUtils.toBean(updateReqVO, FriendLinkDO.class);
        friendLinkMapper.updateById(friendLink);
    }

    @Override
    public void deleteFriendLink(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateFriendLinkExists);
        friendLinkMapper.deleteByIds(ids);
    }

    @Override
    public FriendLinkRespVO getFriendLink(Long id) {
        return BeanUtils.toBean(validateFriendLinkExists(id), FriendLinkRespVO.class);
    }

    @Override
    public PageResult<FriendLinkRespVO> getFriendLinkPage(FriendLinkPageReqVO pageReqVO) {
        PageResult<FriendLinkDO> pageResult = friendLinkMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, FriendLinkRespVO.class);
    }

    @Override
    public List<AppFriendLinkRespVO> getFriendLinkPublicList() {
        List<FriendLinkDO> list = friendLinkMapper.selectPublicList();
        return BeanUtils.toBean(list, AppFriendLinkRespVO.class);
    }

    private FriendLinkDO validateFriendLinkExists(Long id) {
        FriendLinkDO friendLink = friendLinkMapper.selectById(id);
        if (friendLink == null) {
            throw exception(FRIEND_LINK_NOT_EXISTS);
        }
        return friendLink;
    }

}
