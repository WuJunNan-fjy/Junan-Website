package com.junan.boot.module.cv.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 技能 DO
 * 平移自旧 Skills 实体
 */
@TableName("junan_skill")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SkillDO extends BaseDO {

    @TableId
    private Long id;

    /** 技能名称 */
    private String name;
    /** 分类：后端/前端/工具/其他 */
    private String category;
    /** 熟练度：1-入门 2-熟练 3-精通 */
    private Integer proficiency;
    /** 技能描述 */
    private String description;
    /** 图标 URL */
    private String icon;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
