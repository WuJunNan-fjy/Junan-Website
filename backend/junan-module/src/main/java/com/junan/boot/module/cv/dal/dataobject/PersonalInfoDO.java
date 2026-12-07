package com.junan.boot.module.cv.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 个人信息 DO（单条记录，站主个人简介）
 * 平移自旧 PersonalInfo 实体
 */
@TableName("junan_personal_info")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonalInfoDO extends BaseDO {

    @TableId
    private Long id;

    /** 昵称 */
    private String nickname;
    /** 标签 */
    private String tag;
    /** 个人简介 */
    private String description;
    /** 头像 URL */
    private String avatar;
    /** 个人网站 */
    private String website;
    /** 电子邮箱 */
    private String email;
    /** GitHub 地址 */
    private String github;
    /** 所在地 */
    private String location;

}
