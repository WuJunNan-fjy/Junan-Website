package com.junan.boot.module.cv.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 社交媒体 DO
 * 平移自旧 SocialMedia 实体
 */
@TableName("junan_social_media")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SocialMediaDO extends BaseDO {

    @TableId
    private Long id;

    /** 名称 */
    private String name;
    /** 图标类名 */
    private String icon;
    /** 链接 */
    private String link;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
