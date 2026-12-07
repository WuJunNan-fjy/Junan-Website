package com.junan.boot.module.bookmark.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 书签分类 DO
 * 平移自旧 BookmarkCategories 实体（bookmarkCount 非数据库字段，实时统计）
 */
@TableName("junan_bookmark_category")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookmarkCategoryDO extends BaseDO {

    @TableId
    private Long id;

    /** 分类名称 */
    private String name;
    /** 分类描述 */
    private String description;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
