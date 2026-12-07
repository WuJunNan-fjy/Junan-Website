package com.junan.boot.module.portal.service;

import com.junan.boot.module.portal.controller.admin.vo.SystemConfigRespVO;
import com.junan.boot.module.portal.controller.admin.vo.SystemConfigSaveReqVO;

import java.util.List;
import java.util.Map;

/**
 * 系统配置 Service 接口（key-value 配置）
 */
public interface SystemConfigService {

    /**
     * 获得全部配置列表（管理端）
     *
     * @param configType 配置类型，可为空
     */
    List<SystemConfigRespVO> getConfigList(String configType);

    /**
     * 批量更新配置（按配置键更新值，键不存在则插入）
     */
    void updateConfigBatch(List<SystemConfigSaveReqVO> reqVOList);

    /**
     * 获得公开配置 Map（configKey -> configValue）
     */
    Map<String, String> getConfigMap();

}
