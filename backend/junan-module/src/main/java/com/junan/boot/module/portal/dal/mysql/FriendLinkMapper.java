package com.junan.boot.module.portal.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.portal.controller.admin.vo.FriendLinkPageReqVO;
import com.junan.boot.module.portal.dal.dataobject.FriendLinkDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 友情链接 Mapper
 */
@Mapper
public interface FriendLinkMapper extends BaseMapperX<FriendLinkDO> {

    default PageResult<FriendLinkDO> selectPage(FriendLinkPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<FriendLinkDO>()
                .likeIfPresent(FriendLinkDO::getName, reqVO.getName())
                .eqIfPresent(FriendLinkDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(FriendLinkDO::getSort)
                .orderByDesc(FriendLinkDO::getId));
    }

    /**
     * 查询公开可见的友链列表（按 sort 升序）
     */
    default List<FriendLinkDO> selectPublicList() {
        return selectList(new LambdaQueryWrapperX<FriendLinkDO>()
                .eq(FriendLinkDO::getIsVisible, 1)
                .orderByAsc(FriendLinkDO::getSort)
                .orderByDesc(FriendLinkDO::getId));
    }

}
