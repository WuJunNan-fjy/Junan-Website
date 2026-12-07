package com.junan.boot.module.cv.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 个人成品项目 DO
 * 平移自旧 Projects 实体
 */
@TableName("junan_project")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProjectDO extends BaseDO {

    @TableId
    private Long id;

    /** 项目名称 */
    private String name;
    /** 项目 logo */
    private String logo;
    /** 项目截图 */
    private String screenshot;
    /** 一句话简介 */
    private String summary;
    /** 详细描述 */
    private String description;
    /** 技术栈（逗号分隔） */
    private String techStack;
    /** 在线演示链接 */
    private String demoUrl;
    /** GitHub 链接 */
    private String githubUrl;
    /** 文档链接 */
    private String docUrl;
    /** 标签（逗号分隔） */
    private String tags;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
