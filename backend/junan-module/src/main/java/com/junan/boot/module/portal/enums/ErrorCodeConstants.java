package com.junan.boot.module.portal.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 门户杂项模块错误码枚举类（友链/系统配置/RSS订阅）
 *
 * 门户模块，使用 1-010-005-000 段
 */
public interface ErrorCodeConstants {

    // ========== 友情链接 1-010-005-010 ==========
    ErrorCode FRIEND_LINK_NOT_EXISTS = new ErrorCode(1_010_005_011, "友情链接不存在");

    // ========== 系统配置 1-010-005-020 ==========
    ErrorCode SYSTEM_CONFIG_NOT_EXISTS = new ErrorCode(1_010_005_021, "系统配置不存在");
    ErrorCode SYSTEM_CONFIG_KEY_DUPLICATE = new ErrorCode(1_010_005_022, "系统配置键已存在");

    // ========== RSS 订阅 1-010-005-030 ==========
    ErrorCode RSS_SUBSCRIPTION_NOT_EXISTS = new ErrorCode(1_010_005_031, "RSS订阅不存在");
    ErrorCode RSS_SUBSCRIPTION_EMAIL_DUPLICATE = new ErrorCode(1_010_005_032, "该邮箱已订阅，请勿重复订阅");

}
