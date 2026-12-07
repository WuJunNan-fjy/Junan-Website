package com.junan.boot.module.portal.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 系统配置 DO（key-value 配置项）
 * 平移自旧 SystemConfig 实体
 */
@TableName("junan_system_config")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SystemConfigDO extends BaseDO {

    @TableId
    private Long id;

    /** 配置键 */
    private String configKey;
    /** 配置值 */
    private String configValue;
    /** 配置类型 */
    private String configType;
    /** 配置描述 */
    private String description;

}
