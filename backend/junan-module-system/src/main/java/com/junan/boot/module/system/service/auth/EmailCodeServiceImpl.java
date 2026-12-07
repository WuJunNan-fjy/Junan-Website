package com.junan.boot.module.system.service.auth;

import cn.hutool.core.map.MapUtil;
import com.junan.boot.module.system.api.mail.MailSendApi;
import com.junan.boot.module.system.api.mail.dto.MailSendSingleToUserReqDTO;
import com.junan.boot.module.system.dal.redis.RedisKeyConstants;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;
import java.util.Collections;

import static cn.hutool.core.util.RandomUtil.randomInt;
import static com.junan.boot.framework.common.exception.util.ServiceExceptionUtil.exception;
import static com.junan.boot.module.system.enums.ErrorCodeConstants.EMAIL_CODE_NOT_FOUND;
import static com.junan.boot.module.system.enums.ErrorCodeConstants.EMAIL_CODE_SEND_TOO_FAST;

/**
 * 邮箱验证码 Service 实现类
 *
 * 验证码存 Redis，5 分钟有效，60 秒内不可重复发送，使用后即删除
 */
@Service
@Validated
public class EmailCodeServiceImpl implements EmailCodeService {

    /**
     * 邮箱登录验证码的邮件模板 code
     */
    private static final String TEMPLATE_CODE = "admin-email-login";

    private static final Duration EXPIRE_TIME = Duration.ofMinutes(5);
    private static final Duration SEND_FREQUENCY = Duration.ofSeconds(60);

    @Resource
    private StringRedisTemplate stringRedisTemplate;
    @Resource
    private MailSendApi mailSendApi;

    @Override
    public void sendEmailCode(String email) {
        // 1. 校验发送频率
        String frequencyKey = String.format(RedisKeyConstants.EMAIL_CODE_SEND_FREQUENCY, email);
        if (Boolean.TRUE.equals(stringRedisTemplate.hasKey(frequencyKey))) {
            throw exception(EMAIL_CODE_SEND_TOO_FAST);
        }

        // 2. 创建验证码，存入 Redis
        String code = String.format("%06d", randomInt(0, 1000000));
        stringRedisTemplate.opsForValue().set(String.format(RedisKeyConstants.EMAIL_CODE, email), code, EXPIRE_TIME);
        stringRedisTemplate.opsForValue().set(frequencyKey, "1", SEND_FREQUENCY);

        // 3. 发送邮件
        MailSendSingleToUserReqDTO reqDTO = new MailSendSingleToUserReqDTO();
        reqDTO.setToMails(Collections.singletonList(email));
        reqDTO.setTemplateCode(TEMPLATE_CODE);
        reqDTO.setTemplateParams(MapUtil.of("code", code));
        mailSendApi.sendSingleMailToAdmin(reqDTO);
    }

    @Override
    public void useEmailCode(String email, String code) {
        String key = String.format(RedisKeyConstants.EMAIL_CODE, email);
        String storedCode = stringRedisTemplate.opsForValue().get(key);
        if (storedCode == null || !storedCode.equals(code)) {
            throw exception(EMAIL_CODE_NOT_FOUND);
        }
        // 使用后即删除，保证一次性有效
        stringRedisTemplate.delete(key);
    }

}
