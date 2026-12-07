package com.junan.boot.module.message.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.lang.Validator;
import cn.hutool.core.net.NetUtil;
import cn.hutool.core.util.StrUtil;
import com.junan.boot.framework.common.pojo.PageResult;
import com.junan.boot.framework.common.util.object.BeanUtils;
import com.junan.boot.framework.common.util.servlet.ServletUtils;
import com.junan.boot.framework.ip.core.Area;
import com.junan.boot.framework.ip.core.utils.AreaUtils;
import com.junan.boot.framework.ip.core.utils.IPUtils;
import com.junan.boot.module.message.controller.admin.vo.*;
import com.junan.boot.module.message.controller.app.vo.MessagePublicRespVO;
import com.junan.boot.module.message.convert.MessageConvert;
import com.junan.boot.module.message.dal.dataobject.MessageDO;
import com.junan.boot.module.message.dal.mysql.MessageMapper;
import com.junan.boot.module.message.enums.MessageStatusEnum;
import com.junan.boot.module.message.service.MessageMailNotifier;
import com.junan.boot.module.message.service.MessageService;
import com.junan.boot.module.message.util.UserAgentUtils;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.message.enums.ErrorCodeConstants.MESSAGE_NOT_EXISTS;

@Slf4j
@Service
@Validated
public class MessageServiceImpl implements MessageService {

    @Resource
    private MessageMapper messageMapper;

    @Resource
    private MessageMailNotifier messageMailNotifier;

    @Override
    public Long submitMessage(MessageSubmitReqVO reqVO) {
        MessageDO message = MessageConvert.INSTANCE.convert(reqVO);
        message.setStatus(MessageStatusEnum.UNREAD.getStatus());
        String ip = ServletUtils.getClientIP();
        message.setIp(ip);
        // 解析 IP 归属地（公网 IPv4 才可解析，失败不影响提交）
        message.setAddress(getAddress(ip));
        String ua = ServletUtils.getUserAgent();
        if (StrUtil.isNotBlank(ua)) {
            message.setOs(UserAgentUtils.getOs(ua));
            message.setBrowser(UserAgentUtils.getBrowser(ua));
        }
        if (StrUtil.isBlank(message.getContentHtml())) {
            message.setContentHtml(reqVO.getContent());
        }
        messageMapper.insert(message);
        return message.getId();
    }

    @Override
    public PageResult<MessageRespVO> getMessagePage(MessagePageReqVO pageReqVO) {
        PageResult<MessageDO> pageResult = messageMapper.selectPage(pageReqVO);
        return BeanUtils.toBean(pageResult, MessageRespVO.class);
    }

    @Override
    public void replyMessage(MessageReplyReqVO reqVO) {
        // 1. 校验留言存在
        MessageDO oldMessage = validateMessageExists(reqVO.getId());

        // 2. 更新回复内容
        MessageDO message = MessageConvert.INSTANCE.convert(reqVO);
        message.setStatus(MessageStatusEnum.REPLIED.getStatus());
        if (StrUtil.isBlank(message.getReplyHtml())) {
            message.setReplyHtml(reqVO.getReply());
        }
        messageMapper.updateById(message);

        // 3. 异步邮件通知访客（合并回复后的完整记录）
        oldMessage.setReply(message.getReply());
        oldMessage.setReplyHtml(message.getReplyHtml());
        messageMailNotifier.notifyReply(oldMessage);
    }

    @Override
    public void deleteMessage(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        ids.forEach(this::validateMessageExists);
        messageMapper.deleteByIds(ids);
    }

    @Override
    public void updateMessageReaded(List<Long> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        // 仅未读（0）的留言变为已读（1），不覆盖已回复状态
        List<MessageDO> messages = messageMapper.selectByIds(ids);
        for (MessageDO item : messages) {
            if (MessageStatusEnum.UNREAD.getStatus().equals(item.getStatus())) {
                MessageDO update = new MessageDO();
                update.setId(item.getId());
                update.setStatus(MessageStatusEnum.READ.getStatus());
                messageMapper.updateById(update);
            }
        }
    }

    @Override
    public List<MessagePublicRespVO> getMessagePublicList(String type) {
        List<MessageDO> list = messageMapper.selectPublicList(type);
        return BeanUtils.toBean(list, MessagePublicRespVO.class);
    }

    private MessageDO validateMessageExists(Long id) {
        MessageDO message = messageMapper.selectById(id);
        if (message == null) {
            throw exception(MESSAGE_NOT_EXISTS);
        }
        return message;
    }

    /**
     * 解析 IP 归属地；内网/非法 IP 或解析异常时返回空
     */
    private String getAddress(String ip) {
        if (StrUtil.isBlank(ip) || !Validator.isIpv4(ip) || NetUtil.isInnerIP(ip)) {
            return null;
        }
        try {
            Area area = IPUtils.getArea(ip);
            return area == null ? null : AreaUtils.format(area.getId());
        } catch (Exception e) {
            log.warn("[getAddress][IP({}) 归属地解析失败: {}]", ip, e.getMessage());
            return null;
        }
    }

}
