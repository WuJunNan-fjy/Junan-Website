package com.junan.boot.module.cv.dal.mysql;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.cv.controller.admin.vo.SkillPageReqVO;
import com.junan.boot.module.cv.dal.dataobject.SkillDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 技能 Mapper
 */
@Mapper
public interface SkillMapper extends BaseMapperX<SkillDO> {

    default PageResult<SkillDO> selectPage(SkillPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<SkillDO>()
                .likeIfPresent(SkillDO::getName, reqVO.getName())
                .eqIfPresent(SkillDO::getCategory, reqVO.getCategory())
                .eqIfPresent(SkillDO::getProficiency, reqVO.getProficiency())
                .eqIfPresent(SkillDO::getIsVisible, reqVO.getIsVisible())
                .orderByAsc(SkillDO::getSort)
                .orderByDesc(SkillDO::getId));
    }

    /**
     * 查询公开可见的技能列表（按 sort 升序）
     *
     * @param category 技能分类，可为空
     */
    default List<SkillDO> selectPublicList(String category) {
        return selectList(new LambdaQueryWrapperX<SkillDO>()
                .eqIfPresent(SkillDO::getCategory, category)
                .eq(SkillDO::getIsVisible, 1)
                .orderByAsc(SkillDO::getSort)
                .orderByDesc(SkillDO::getId));
    }

}
