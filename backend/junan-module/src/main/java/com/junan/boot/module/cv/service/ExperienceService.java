package com.junan.boot.module.cv.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.cv.controller.admin.vo.ExperiencePageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceSaveReqVO;

import java.util.List;

/**
 * 经历 Service 接口
 */
public interface ExperienceService {

    Long createExperience(ExperienceSaveReqVO createReqVO);

    void updateExperience(ExperienceSaveReqVO updateReqVO);

    void deleteExperience(List<Long> ids);

    ExperienceRespVO getExperience(Long id);

    PageResult<ExperienceRespVO> getExperiencePage(ExperiencePageReqVO pageReqVO);

    /**
     * 获得公开可见的经历列表（按 sort 排序）
     */
    List<ExperienceRespVO> getExperiencePublicList(Integer type);

}
