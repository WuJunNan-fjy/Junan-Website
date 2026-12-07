package com.junan.boot.module.cv.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.cv.controller.admin.vo.SocialMediaPageReqVO;
import com.junan.boot.module.cv.dal.dataobject.SocialMediaDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 社交媒体 Mapper
 */
@Mapper
public interface SocialMediaMapper extends BaseMapperX<SocialMediaDO> {

    default PageResult<SocialMediaDO> selectPage(SocialMediaPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SocialMediaDO>()
                .likeIfPresent(SocialMediaDO::getName, reqVO.getName())
                .eqIfPresent(SocialMediaDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(SocialMediaDO::getSort)
                .orderByDesc(SocialMediaDO::getId));
    }

    /**
     * 查询公开可见的社交媒体列表（按 sort 升序）
     */
    default List<SocialMediaDO> selectPublicList() {
        return selectList(new LambdaQueryWrapperX<SocialMediaDO>()
                .eq(SocialMediaDO::getIsVisible, 1)
                .orderByAsc(SocialMediaDO::getSort)
                .orderByDesc(SocialMediaDO::getId));
    }

}
