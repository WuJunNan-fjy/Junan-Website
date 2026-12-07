package com.junan.boot.module.cv.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.cv.controller.admin.vo.ExperiencePageReqVO;
import com.junan.boot.module.cv.dal.dataobject.ExperienceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 经历 Mapper
 */
@Mapper
public interface ExperienceMapper extends BaseMapperX<ExperienceDO> {

    default PageResult<ExperienceDO> selectPage(ExperiencePageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ExperienceDO>()
                .eqIfPresent(ExperienceDO::getType, reqVO.getType())
                .likeIfPresent(ExperienceDO::getTitle, reqVO.getTitle())
                .eqIfPresent(ExperienceDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(ExperienceDO::getSort)
                .orderByDesc(ExperienceDO::getId));
    }

    /**
     * 查询公开可见的经历列表（按 sort 升序）
     *
     * @param type 经历类型，可为空
     */
    default List<ExperienceDO> selectPublicList(Integer type) {
        return selectList(new LambdaQueryWrapperX<ExperienceDO>()
                .eqIfPresent(ExperienceDO::getType, type)
                .eq(ExperienceDO::getIsVisible, 1)
                .orderByAsc(ExperienceDO::getSort)
                .orderByDesc(ExperienceDO::getId));
    }

}
