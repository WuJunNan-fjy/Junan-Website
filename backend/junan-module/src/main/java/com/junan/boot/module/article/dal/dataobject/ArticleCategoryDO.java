package com.junan.boot.module.article.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 文章分类 DO
 * 平移自旧 ArticleCategories 实体
 */
@TableName("junan_article_category")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleCategoryDO extends BaseDO {

    @TableId
    private Long id;

    private String name;
    private String slug;
    private String description;
    private Integer sort;
    private Integer articleCount;

}
