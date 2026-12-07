package com.junan.boot.module.message.service;

import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.module.message.controller.admin.vo.*;
import com.junan.boot.module.message.controller.app.vo.MessagePublicRespVO;

import java.util.List;

public interface MessageService {

    Long submitMessage(MessageSubmitReqVO reqVO);

    PageResult<MessageRespVO> getMessagePage(MessagePageReqVO pageReqVO);

    void replyMessage(MessageReplyReqVO reqVO);

    /**
     * 批量删除留言
     */
    void deleteMessage(List<Long> ids);

    /**
     * 批量标记留言为已读（仅对未读的留言生效）
     */
    void updateMessageReaded(List<Long> ids);

    /**
     * 获得公开可见的留言列表（仅已回复）
     */
    List<MessagePublicRespVO> getMessagePublicList(String type);

}
