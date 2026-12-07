package com.junan.boot.module.statistics.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 浏览日志 DO
 * 平移自旧 Views 实体；浏览时间直接复用 BaseDO 的 createTime，不单独建 viewTime 字段
 */
@TableName("junan_view_log")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ViewLogDO extends BaseDO {

    @TableId
    private Long id;

    private String pagePath;
    private String pageTitle;
    private String referer;
    private String ip;
    private String address;
    private String os;
    private String browser;

}
