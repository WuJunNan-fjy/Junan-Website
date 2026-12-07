package com.junan.boot.module.music.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 音乐模块错误码枚举类
 *
 * 音乐模块，使用 1-010-004-000 段
 */
public interface ErrorCodeConstants {

    // ========== 音乐 1-010-004-010 ==========
    ErrorCode MUSIC_NOT_EXISTS = new ErrorCode(1_010_004_011, "音乐不存在");

}
