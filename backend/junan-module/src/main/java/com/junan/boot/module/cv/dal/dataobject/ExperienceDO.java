package com.junan.boot.module.cv.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

import java.time.LocalDate;

/**
 * 经历 DO（教育/实习工作/项目经历）
 * 平移自旧 Experiences 实体
 * type: 0-教育经历 1-实习及工作经历 2-项目经历
 */
@TableName("junan_experience")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExperienceDO extends BaseDO {

    @TableId
    private Long id;

    /** 类型：0-教育经历 1-实习及工作经历 2-项目经历 */
    private Integer type;
    /** 标题（公司名/学校名/项目名） */
    private String title;
    /** 副标题（职位/专业/项目角色） */
    private String subtitle;
    /** logo URL */
    private String logoUrl;
    /** 内容 */
    private String content;
    /** 开始时间 */
    private LocalDate startDate;
    /** 结束时间 */
    private LocalDate endDate;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
