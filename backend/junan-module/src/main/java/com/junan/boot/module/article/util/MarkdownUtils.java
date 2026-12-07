package com.junan.boot.module.article.util;

import cn.hutool.core.util.StrUtil;
import org.commonmark.parser.Parser;
import org.commonmark.renderer.html.HtmlRenderer;

/**
 * Markdown 工具类
 * <p>
 * 基于 CommonMark 把 Markdown 文本渲染为 HTML，供文章正文与评论使用。
 */
public class MarkdownUtils {

    private static final Parser PARSER = Parser.builder().build();

    private static final HtmlRenderer RENDERER = HtmlRenderer.builder().build();

    /**
     * Markdown 转 HTML；内容为空时原样返回
     *
     * @param markdown Markdown 文本
     * @return HTML 文本
     */
    public static String toHtml(String markdown) {
        if (StrUtil.isBlank(markdown)) {
            return markdown;
        }
        return RENDERER.render(PARSER.parse(markdown));
    }

}
