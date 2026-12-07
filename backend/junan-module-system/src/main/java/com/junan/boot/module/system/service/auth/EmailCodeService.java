package com.junan.boot.module.system.service.auth;

/**
 * 邮箱验证码 Service 接口
 *
 * 基于 Redis 存储验证码，用于邮箱登录等场景
 */
public interface EmailCodeService {

    /**
     * 发送邮箱验证码
     *
     * @param email 邮箱
     */
    void sendEmailCode(String email);

    /**
     * 使用邮箱验证码（校验通过后删除，一次性有效）
     *
     * @param email 邮箱
     * @param code 验证码
     */
    void useEmailCode(String email, String code);

}
