package com.junan.boot.module.portal.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.module.portal.controller.admin.vo.SystemConfigRespVO;
import com.junan.boot.module.portal.controller.admin.vo.SystemConfigSaveReqVO;
import com.junan.boot.module.portal.dal.dataobject.SystemConfigDO;
import com.junan.boot.module.portal.dal.mysql.SystemConfigMapper;
import com.junan.boot.module.portal.service.SystemConfigService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 系统配置 Service 实现
 */
@Slf4j
@Service
@Validated
public class SystemConfigServiceImpl implements SystemConfigService {

    @Resource
    private SystemConfigMapper systemConfigMapper;

    @Override
    public List<SystemConfigRespVO> getConfigList(String configType) {
        List<SystemConfigDO> list = systemConfigMapper.selectListByType(configType);
        return BeanUtils.toBean(list, SystemConfigRespVO.class);
    }

    @Override
    public void updateConfigBatch(List<SystemConfigSaveReqVO> reqVOList) {
        if (CollUtil.isEmpty(reqVOList)) {
            return;
        }
        for (SystemConfigSaveReqVO reqVO : reqVOList) {
            if (StrUtil.isBlank(reqVO.getConfigKey())) {
                continue;
            }
            SystemConfigDO exists = systemConfigMapper.selectByKey(reqVO.getConfigKey());
            SystemConfigDO config = BeanUtils.toBean(reqVO, SystemConfigDO.class);
            if (exists == null) {
                config.setId(null);
                systemConfigMapper.insert(config);
            } else {
                config.setId(exists.getId());
                systemConfigMapper.updateById(config);
            }
        }
    }

    @Override
    public Map<String, String> getConfigMap() {
        List<SystemConfigDO> list = systemConfigMapper.selectListByType(null);
        Map<String, String> result = new LinkedHashMap<>();
        list.forEach(item -> result.put(item.getConfigKey(), item.getConfigValue()));
        return result;
    }

}
