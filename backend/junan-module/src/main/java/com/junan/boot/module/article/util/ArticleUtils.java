package com.junan.boot.module.article.util;

import cn.hutool.core.util.StrUtil;

import java.util.Locale;

/**
 * 文章工具类：slug 生成、字数统计、阅读时长估算
 */
public class ArticleUtils {

    /**
     * 阅读时长估算：每分钟按 400 字计算，最少 1 分钟
     */
    private static final int WORDS_PER_MINUTE = 400;

    /**
     * 从标题生成 slug：仅保留字母数字，其余字符（含空格）归一为连字符并转小写；
     * 中文等无法转写的字符直接丢弃，若结果为空则用时间戳兜底
     *
     * @param title 文章标题
     * @return slug
     */
    public static String generateSlug(String title) {
        if (StrUtil.isBlank(title)) {
            return "article-" + System.currentTimeMillis();
        }
        String slug = title.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-+|-+$", "");
        if (StrUtil.isBlank(slug)) {
            return "article-" + System.currentTimeMillis();
        }
        return slug;
    }

    /**
     * 统计字数：中文按字符计数，英文/数字按单词计数（简单实现，先剥离 Markdown 语法符号）
     *
     * @param text 文本内容
     * @return 字数
     */
    public static long countWords(String text) {
        if (StrUtil.isBlank(text)) {
            return 0L;
        }
        // 去除常见 Markdown 语法符号
        String cleanText = text.replaceAll("[#*`>\\-\\[\\]()!|]", "");
        // 中文字符数
        long chineseCount = cleanText.chars()
                .filter(c -> Character.UnicodeScript.of(c) == Character.UnicodeScript.HAN)
                .count();
        // 英文单词数：把中文字符替换为空格后按空白切分
        String englishText = cleanText.replaceAll("[\\u4e00-\\u9fff]", " ");
        long englishCount = 0L;
        for (String word : englishText.trim().split("\\s+")) {
            if (!word.isEmpty() && word.matches(".*[a-zA-Z0-9].*")) {
                englishCount++;
            }
        }
        return chineseCount + englishCount;
    }

    /**
     * 估算阅读时长（分钟）：每 400 字/分钟，最少 1 分钟
     *
     * @param wordCount 字数
     * @return 阅读时长
     */
    public static int calculateReadingTime(long wordCount) {
        return (int) Math.max(1, wordCount / WORDS_PER_MINUTE);
    }

}
