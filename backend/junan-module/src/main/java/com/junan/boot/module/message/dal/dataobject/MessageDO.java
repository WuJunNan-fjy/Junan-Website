package com.junan.boot.module.message.dal.dataobject;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.junan.boot.framework.mybatis.core.dataobject.BaseDO;
import lombok.*;

/**
 * 留言 DO
 * 平移自旧 Messages 实体；XSS 由 starter-web 自动清洗
 * status: 0-unread 1-read 2-replied 3-deleted
 */
@TableName("junan_message")
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDO extends BaseDO {

    @TableId
    private Long id;

    private String type;
    private String nickname;
    private String contact;
    private String content;
    private String contentHtml;
    private Integer status;
    private String reply;
    private String replyHtml;
    private String ip;
    private String email;
    private String os;
    private String browser;
    private String address;

}
