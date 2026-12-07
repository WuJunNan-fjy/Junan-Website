package com.junan.boot.module.article.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 文章-标签关联 DO
 * 平移自旧 ArticleTagRelations 实体
 */
@TableName("junan_article_tag_relation")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ArticleTagRelationDO extends BaseDO {

    @TableId
    private Long id;

    private Long articleId;
    private Long tagId;

}
