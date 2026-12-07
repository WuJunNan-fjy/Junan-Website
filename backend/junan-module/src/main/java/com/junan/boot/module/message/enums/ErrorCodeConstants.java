package com.junan.boot.module.message.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 业务模块错误码枚举类
 *
 * junan 业务，使用 1-010-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 留言 1-010-000-000 ==========
    ErrorCode MESSAGE_NOT_EXISTS = new ErrorCode(1_010_000_001, "留言不存在");

}
