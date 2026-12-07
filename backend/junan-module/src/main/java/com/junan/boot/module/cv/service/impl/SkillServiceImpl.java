package com.junan.boot.module.cv.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.cv.controller.admin.vo.SkillPageReqVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillRespVO;
import com.junan.boot.module.cv.controller.admin.vo.SkillSaveReqVO;
import com.junan.boot.module.cv.dal.dataobject.SkillDO;
import com.junan.boot.module.cv.dal.mysql.SkillMapper;
import com.junan.boot.module.cv.service.SkillService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.cv.enums.ErrorCodeConstants.SKILL_NOT_EXISTS;

/**
 * 技能 Service 实现
 */
@Slf4j
@Service
@Validated
public class SkillServiceImpl implements SkillService {

    @Resource
    private SkillMapper skillMapper;

    @Override
    public Long createSkill(SkillSaveReqVO createReqVO) {
        SkillDO skill = BeanUtils.toBean(createReqVO, SkillDO.class);
        skill.setId(null);
        if (skill.getSort() == null) {
            skill.setSort(0);
        }
        if (skill.getIsVisible() == null) {
            skill.setIsVisible(1);
        }
        skillMapper.insert(skill);
        return skill.getId();
    }

    @Override
    public void updateSkill(SkillSaveReqVO updateReqVO) {
        validateSkillExists(updateReqVO.getId());
        SkillDO skill = BeanUtils.toBean(updateReqVO, SkillDO.class);
        skillMapper.updateById(skill);
    }

    @Override
    public void deleteSkill(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateSkillExists);
        skillMapper.deleteByIds(ids);
    }

    @Override
    public SkillRespVO getSkill(Long id) {
        return BeanUtils.toBean(validateSkillExists(id), SkillRespVO.class);
    }

    @Override
    public PageResult<SkillRespVO> getSkillPage(SkillPageReqVO pageReqVO) {
        PageResult<SkillDO> pageResult = skillMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, SkillRespVO.class);
    }

    @Override
    public List<SkillRespVO> getSkillPublicList(String category) {
        List<SkillDO> list = skillMapper.selectPublicList(category);
        return BeanUtils.toBean(list, SkillRespVO.class);
    }

    private SkillDO validateSkillExists(Long id) {
        SkillDO skill = skillMapper.selectById(id);
        if (skill == null) {
            throw exception(SKILL_NOT_EXISTS);
        }
        return skill;
    }

}
