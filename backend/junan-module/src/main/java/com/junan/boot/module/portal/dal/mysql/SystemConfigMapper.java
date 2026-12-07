package com.junan.boot.module.portal.dal.mysql;

import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.portal.dal.dataobject.SystemConfigDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 系统配置 Mapper
 */
@Mapper
public interface SystemConfigMapper extends BaseMapperX<SystemConfigDO> {

    default List<SystemConfigDO> selectListByType(String configType) {
        return selectList(new LambdaQueryWrapperX<SystemConfigDO>()
                .eqIfPresent(SystemConfigDO::getConfigType, configType)
                .orderByAsc(SystemConfigDO::getId));
    }

    /**
     * 按配置键查询（用于唯一性校验与按键更新）
     */
    default SystemConfigDO selectByKey(String configKey) {
        return selectFirstOne(SystemConfigDO::getConfigKey, configKey);
    }

}
