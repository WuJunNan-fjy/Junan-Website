package com.junan.boot.module.message.service;

import cn.hutool.core.util.StrUtil;
import com.junan.boot.module.message.dal.dataobject.MessageDO;
import com.junan.boot.module.system.api.mail.MailSendApi;
import com.junan.boot.module.system.api.mail.dto.MailSendSingleToUserReqDTO;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 留言回复邮件通知器
 * <p>
 * 平移旧 Junan-Website 的"回复留言后邮件通知访客"能力：
 * 访客留言时填写的邮箱（或 QQ 号，自动补全 @qq.com）收到回复通知。
 * 邮件发送失败只记录日志，不影响回复主流程。
 */
@Slf4j
@Component
public class MessageMailNotifier {

    /**
     * 邮件模板编号，需在【系统管理-邮件模板】中配置，模板参数：{nickname} {content} {reply}
     */
    public static final String MAIL_TEMPLATE_REPLY = "junan-message-reply";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$");
    /** QQ 号（5-11 位数字） */
    private static final Pattern QQ_PATTERN = Pattern.compile("^[1-9][0-9]{4,10}$");

    @Resource
    private MailSendApi mailSendApi;

    /**
     * 异步发送回复通知邮件
     *
     * @param message 已被回复的留言
     */
    @Async
    public void notifyReply(MessageDO message) {
        String mail = resolveMail(message);
        if (mail == null) {
            return;
        }
        try {
            MailSendSingleToUserReqDTO reqDTO = new MailSendSingleToUserReqDTO();
            reqDTO.setToMails(List.of(mail));
            reqDTO.setTemplateCode(MAIL_TEMPLATE_REPLY);
            reqDTO.setTemplateParams(Map.of(
                    "nickname", StrUtil.nullToEmpty(message.getNickname()),
                    "content", StrUtil.maxLength(StrUtil.nullToEmpty(message.getContent()), 200),
                    "reply", StrUtil.maxLength(StrUtil.nullToEmpty(message.getReply()), 500)));
            mailSendApi.sendSingleMailToAdmin(reqDTO);
            log.info("[notifyReply][留言({}) 回复通知邮件已投递: {}]", message.getId(), mail);
        } catch (Exception e) {
            log.error("[notifyReply][留言({}) 回复通知邮件发送失败: {}]", message.getId(), e.getMessage(), e);
        }
    }

    /**
     * 从留言的 email / contact 字段解析出可通知的邮箱地址
     *
     * @return 邮箱地址，解析不到返回 null
     */
    private String resolveMail(MessageDO message) {
        String candidate = StrUtil.isNotBlank(message.getEmail()) ? message.getEmail() : message.getContact();
        if (StrUtil.isBlank(candidate)) {
            return null;
        }
        candidate = candidate.trim();
        if (EMAIL_PATTERN.matcher(candidate).matches()) {
            return candidate;
        }
        if (QQ_PATTERN.matcher(candidate).matches()) {
            return candidate + "@qq.com";
        }
        return null;
    }

}
