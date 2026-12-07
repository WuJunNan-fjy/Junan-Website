package com.junan.boot.module.cv.dal.mysql;

import cn.hutool.core.collection.CollUtil;
import com.junan.boot.framework.mybatis.core.mapper.BaseMapperX;
import com.junan.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import com.junan.boot.module.cv.dal.dataobject.PersonalInfoDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 个人信息 Mapper（单条记录）
 */
@Mapper
public interface PersonalInfoMapper extends BaseMapperX<PersonalInfoDO> {

    /**
     * 获取唯一一条个人信息记录（按 id 升序取第一条，理论上只有一条）
     */
    default PersonalInfoDO selectFirstOne() {
        List<PersonalInfoDO> list = selectList(new LambdaQueryWrapperX<PersonalInfoDO>()
                .orderByAsc(PersonalInfoDO::getId));
        return CollUtil.getFirst(list);
    }

}
