package com.junan.boot.module.infra.dal.mysql.db;

import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
