package com.junan.boot.module.cv.service;

import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoRespVO;
import com.junan.boot.module.cv.controller.admin.vo.PersonalInfoSaveReqVO;

/**
 * 个人信息 Service 接口（单条记录）
 */
public interface PersonalInfoService {

    /**
     * 获得个人信息（可能为 null）
     */
    PersonalInfoRespVO getPersonalInfo();

    /**
     * 更新个人信息（不存在则插入）
     */
    void updatePersonalInfo(PersonalInfoSaveReqVO reqVO);

}
