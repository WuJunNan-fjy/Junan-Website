package com.junan.boot.module.cv.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 简历模块错误码枚举类
 *
 * 简历模块，使用 1-010-002-000 段
 */
public interface ErrorCodeConstants {

    // ========== 经历 1-010-002-010 ==========
    ErrorCode EXPERIENCE_NOT_EXISTS = new ErrorCode(1_010_002_011, "经历不存在");

    // ========== 项目 1-010-002-020 ==========
    ErrorCode PROJECT_NOT_EXISTS = new ErrorCode(1_010_002_021, "项目不存在");

    // ========== 技能 1-010-002-030 ==========
    ErrorCode SKILL_NOT_EXISTS = new ErrorCode(1_010_002_031, "技能不存在");

    // ========== 社交媒体 1-010-002-040 ==========
    ErrorCode SOCIAL_MEDIA_NOT_EXISTS = new ErrorCode(1_010_002_041, "社交媒体不存在");

}
