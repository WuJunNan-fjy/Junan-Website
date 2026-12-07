package com.junan.boot.module.cv.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.SkillPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillSaveReqVO;

import java.util.List;

/**
 * 技能 Service 接口
 */
public interface SkillService {

    Long createSkill(SkillSaveReqVO createReqVO);

    void updateSkill(SkillSaveReqVO updateReqVO);

    void deleteSkill(List<Long> ids);

    SkillRespVO getSkill(Long id);

    PageResult<SkillRespVO> getSkillPage(SkillPageReqVO pageReqVO);

    /**
     * 获得公开可见的技能列表（按 sort 排序）
     */
    List<SkillRespVO> getSkillPublicList(String category);

}
