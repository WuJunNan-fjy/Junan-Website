package com.junan.boot.module.bookmark.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 书签模块错误码枚举类
 *
 * 书签模块，使用 1-010-003-000 段
 */
public interface ErrorCodeConstants {

    // ========== 书签 1-010-003-010 ==========
    ErrorCode BOOKMARK_NOT_EXISTS = new ErrorCode(1_010_003_011, "书签不存在");

    // ========== 书签分类 1-010-003-020 ==========
    ErrorCode BOOKMARK_CATEGORY_NOT_EXISTS = new ErrorCode(1_010_003_021, "书签分类不存在");
    ErrorCode BOOKMARK_CATEGORY_NAME_DUPLICATE = new ErrorCode(1_010_003_022, "书签分类名称已存在");

}
