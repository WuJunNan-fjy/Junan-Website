package com.junan.boot.module.cv.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.cv.controller.admin.vo.ProjectPageReqVO;
import com.junan.boot.module.cv.dal.dataobject.ProjectDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 项目 Mapper
 */
@Mapper
public interface ProjectMapper extends BaseMapperX<ProjectDO> {

    default PageResult<ProjectDO> selectPage(ProjectPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<ProjectDO>()
                .likeIfPresent(ProjectDO::getName, reqVO.getName())
                .likeIfPresent(ProjectDO::getTags, reqVO.getTag())
                .eqIfPresent(ProjectDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(ProjectDO::getSort)
                .orderByDesc(ProjectDO::getId));
    }

    /**
     * 查询公开可见的项目列表（按 sort 升序）
     */
    default List<ProjectDO> selectPublicList() {
        return selectList(new LambdaQueryWrapperX<ProjectDO>()
                .eq(ProjectDO::getIsVisible, 1)
                .orderByAsc(ProjectDO::getSort)
                .orderByDesc(ProjectDO::getId));
    }

}
