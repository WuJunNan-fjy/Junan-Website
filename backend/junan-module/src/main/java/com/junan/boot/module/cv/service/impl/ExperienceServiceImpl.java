package com.junan.boot.module.cv.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.cv.controller.admin.vo.ExperiencePageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceRespVO;
import com.junan.boot.module.cv.controller.admin.vo.ExperienceSaveReqVO;
import com.junan.boot.module.cv.dal.dataobject.ExperienceDO;
import com.junan.boot.module.cv.dal.mysql.ExperienceMapper;
import com.junan.boot.module.cv.service.ExperienceService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.cv.enums.ErrorCodeConstants.EXPERIENCE_NOT_EXISTS;

/**
 * 经历 Service 实现
 */
@Slf4j
@Service
@Validated
public class ExperienceServiceImpl implements ExperienceService {

    @Resource
    private ExperienceMapper experienceMapper;

    @Override
    public Long createExperience(ExperienceSaveReqVO createReqVO) {
        ExperienceDO experience = BeanUtils.toBean(createReqVO, ExperienceDO.class);
        experience.setId(null);
        if (experience.getSort() == null) {
            experience.setSort(0);
        }
        if (experience.getIsVisible() == null) {
            experience.setIsVisible(1);
        }
        experienceMapper.insert(experience);
        return experience.getId();
    }

    @Override
    public void updateExperience(ExperienceSaveReqVO updateReqVO) {
        validateExperienceExists(updateReqVO.getId());
        ExperienceDO experience = BeanUtils.toBean(updateReqVO, ExperienceDO.class);
        experienceMapper.updateById(experience);
    }

    @Override
    public void deleteExperience(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateExperienceExists);
        experienceMapper.deleteByIds(ids);
    }

    @Override
    public ExperienceRespVO getExperience(Long id) {
        return BeanUtils.toBean(validateExperienceExists(id), ExperienceRespVO.class);
    }

    @Override
    public PageResult<ExperienceRespVO> getExperiencePage(ExperiencePageReqVO pageReqVO) {
        PageResult<ExperienceDO> pageResult = experienceMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, ExperienceRespVO.class);
    }

    @Override
    public List<ExperienceRespVO> getExperiencePublicList(Integer type) {
        List<ExperienceDO> list = experienceMapper.selectPublicList(type);
        return BeanUtils.toBean(list, ExperienceRespVO.class);
    }

    private ExperienceDO validateExperienceExists(Long id) {
        ExperienceDO experience = experienceMapper.selectById(id);
        if (experience == null) {
            throw exception(EXPERIENCE_NOT_EXISTS);
        }
        return experience;
    }

}
