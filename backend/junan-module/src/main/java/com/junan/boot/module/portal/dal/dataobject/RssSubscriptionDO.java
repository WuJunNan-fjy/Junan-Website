package com.junan.boot.module.portal.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * RSS 订阅 DO
 * 平移自旧 RssSubscriptions 实体；
 * 旧 visitorId/subscribe_time/un_subscribe_time 不迁移，订阅时间由 BaseDO create_time 承担
 */
@TableName("junan_rss_subscription")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RssSubscriptionDO extends BaseDO {

    @TableId
    private Long id;

    /** 昵称 */
    private String nickname;
    /** 邮箱 */
    private String email;
    /** 是否激活：0-否 1-是 */
    private Integer isActive;

}
