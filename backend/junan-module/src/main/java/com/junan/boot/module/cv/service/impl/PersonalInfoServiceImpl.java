package com.junan.boot.module.cv.service.impl;

import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoRespVO;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoSaveReqVO;
import com.junan.boot.module.cv.dal.dataobject.PersonalInfoDO;
import com.junan.boot.module.cv.dal.mysql.PersonalInfoMapper;
import com.junan.boot.module.cv.service.PersonalInfoService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

/**
 * 个人信息 Service 实现（单条记录，更新时不存在则插入）
 */
@Slf4j
@Service
@Validated
public class PersonalInfoServiceImpl implements PersonalInfoService {

    @Resource
    private PersonalInfoMapper personalInfoMapper;

    @Override
    public PersonalInfoRespVO getPersonalInfo() {
        PersonalInfoDO personalInfo = personalInfoMapper.selectFirstOne();
        return BeanUtils.toBean(personalInfo, PersonalInfoRespVO.class);
    }

    @Override
    public void updatePersonalInfo(PersonalInfoSaveReqVO reqVO) {
        PersonalInfoDO personalInfo = BeanUtils.toBean(reqVO, PersonalInfoDO.class);
        PersonalInfoDO exists = personalInfoMapper.selectFirstOne();
        if (exists == null) {
            personalInfo.setId(null);
            personalInfoMapper.insert(personalInfo);
        } else {
            personalInfo.setId(exists.getId());
            personalInfoMapper.updateById(personalInfo);
        }
    }

}
