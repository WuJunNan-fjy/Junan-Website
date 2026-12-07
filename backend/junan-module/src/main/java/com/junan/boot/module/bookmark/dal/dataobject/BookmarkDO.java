package com.junan.boot.module.bookmark.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 书签 DO
 * 平移自旧 Bookmarks 实体
 */
@TableName("junan_bookmark")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookmarkDO extends BaseDO {

    @TableId
    private Long id;

    /** 书签标题 */
    private String title;
    /** 书签 URL */
    private String url;
    /** 图标 URL */
    private String iconUrl;
    /** 描述 */
    private String description;
    /** 分类编号 */
    private Long categoryId;
    /** 排序，越小越靠前 */
    private Integer sort;
    /** 是否可见：0-否 1-是 */
    private Integer isVisible;

}
