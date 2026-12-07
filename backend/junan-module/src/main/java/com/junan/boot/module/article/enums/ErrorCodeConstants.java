package com.junan.boot.module.article.enums;

import com.junan.boot.framework.common.exception.ErrorCode;

/**
 * junan 文章模块错误码枚举类
 *
 * 文章模块，使用 1-010-001-000 段
 */
public interface ErrorCodeConstants {

    // ========== 文章 1-010-001-000 ==========
    ErrorCode ARTICLE_NOT_EXISTS = new ErrorCode(1_010_001_001, "文章不存在");
    ErrorCode ARTICLE_SLUG_DUPLICATE = new ErrorCode(1_010_001_002, "文章 URL 标识已存在");

    // ========== 文章分类 1-010-001-010 ==========
    ErrorCode CATEGORY_NOT_EXISTS = new ErrorCode(1_010_001_011, "文章分类不存在");
    ErrorCode CATEGORY_NAME_DUPLICATE = new ErrorCode(1_010_001_012, "文章分类名称已存在");

    // ========== 文章标签 1-010-001-020 ==========
    ErrorCode TAG_NOT_EXISTS = new ErrorCode(1_010_001_021, "文章标签不存在");
    ErrorCode TAG_NAME_DUPLICATE = new ErrorCode(1_010_001_022, "文章标签名称已存在");

    // ========== 文章评论 1-010-001-030 ==========
    ErrorCode COMMENT_NOT_EXISTS = new ErrorCode(1_010_001_031, "文章评论不存在");

}
