package com.junan.boot.module.statistics.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 统计模块错误码枚举类
 *
 * 统计模块，使用 1-010-006-000 段
 */
public interface ErrorCodeConstants {

    // ========== 浏览日志 1-010-006-000 ==========
    ErrorCode VIEW_LOG_NOT_EXISTS = new ErrorCode(1_010_006_001, "浏览日志不存在");

}
