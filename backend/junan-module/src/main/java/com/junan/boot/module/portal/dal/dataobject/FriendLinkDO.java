package com.junan.boot.module.portal.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 友情链接 DO
 * 平移自旧 FriendLinks 实体
 */
@TableName("junan_friend_link")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FriendLinkDO extends BaseDO {

    @TableId
    private Long id;

    /** 网站名称 */
    private String name;
    /** 网站地址 */
    private String url;
    /** 头像 URL */
    private String avatarUrl;
    /** 网站描述 */
    private String description;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
