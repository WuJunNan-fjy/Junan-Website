package com.junan.boot.module.portal.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.portal.controller.admin.vo.RssSubscriptionPageReqVO;
import com.junan.boot.module.portal.dal.dataobject.RssSubscriptionDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * RSS 订阅 Mapper
 */
@Mapper
public interface RssSubscriptionMapper extends BaseMapperX<RssSubscriptionDO> {

    default PageResult<RssSubscriptionDO> selectPage(RssSubscriptionPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<RssSubscriptionDO>()
                .likeIfPresent(RssSubscriptionDO::getNickname, reqVO.getNickname())
                .likeIfPresent(RssSubscriptionDO::getEmail, reqVO.getEmail())
                .eqIfPresent(RssSubscriptionDO::getIsActive, reqVO.getIsActive())
                .orderByDesc(RssSubscriptionDO::getId));
    }

    /**
     * 按邮箱查询订阅记录（用于去重）
     */
    default RssSubscriptionDO selectByEmail(String email) {
        return selectFirstOne(RssSubscriptionDO::getEmail, email);
    }

}
