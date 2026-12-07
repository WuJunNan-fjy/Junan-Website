package com.junan.boot.module.feed.controller.app;

import cn.hutool.core.util.StrUtil;
import com.junan.boot.module.article.dal.dataobject.ArticleCategoryDO;
import com.junan.boot.module.article.dal.dataobject.ArticleDO;
import com.junan.boot.module.article.dal.mysql.ArticleCategoryMapper;
import com.junan.boot.module.article.dal.mysql.ArticleMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

/**
 * RSS / 站点地图（平移自旧 SitemapController、RssFeedController，简化为 StringBuilder 直接拼 XML）
 */
@RestController
@RequestMapping("/junan/feed")
@Tag(name = "App - Feed")
public class AppFeedController {

    private static final DateTimeFormatter W3C_DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter RSS_DATE_FMT =
            DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss '+0800'", Locale.ENGLISH);

    @Resource
    private ArticleMapper articleMapper;
    @Resource
    private ArticleCategoryMapper articleCategoryMapper;

    @Value("${junan.website.url:http://localhost:8080}")
    private String websiteUrl;

    @GetMapping(value = "/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE + "; charset=UTF-8")
    @Operation(summary = "sitemap xml")
    @PermitAll
    public String sitemap() {
        List<ArticleDO> articles = articleMapper.selectArchiveList(); // 全部已发布文章，按发布时间倒序
        List<ArticleCategoryDO> categories = articleCategoryMapper.selectListBySort();

        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n");
        // 首页
        appendUrl(xml, websiteUrl, null, "daily", "1.0");
        // 文章页
        for (ArticleDO article : articles) {
            appendUrl(xml, websiteUrl + "/blog/article/" + article.getSlug(),
                    article.getPublishTime(), "weekly", "0.8");
        }
        // 分类页
        for (ArticleCategoryDO category : categories) {
            if (StrUtil.isNotBlank(category.getSlug())) {
                appendUrl(xml, websiteUrl + "/blog/category/" + category.getSlug(), null, "weekly", "0.6");
            }
        }
        xml.append("</urlset>\n");
        return xml.toString();
    }

    @GetMapping(value = "/rss.xml", produces = MediaType.APPLICATION_XML_VALUE + "; charset=UTF-8")
    @Operation(summary = "rss 2.0 feed xml")
    @PermitAll
    public String rss() {
        List<ArticleDO> articles = articleMapper.selectArchiveList();
        int limit = Math.min(articles.size(), 20); // 最新 20 篇已发布文章

        StringBuilder xml = new StringBuilder();
        xml.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
        xml.append("<rss version=\"2.0\">\n");
        xml.append("  <channel>\n");
        xml.append("    <title>Junan Blog</title>\n");
        xml.append("    <link>").append(escapeXml(websiteUrl)).append("</link>\n");
        xml.append("    <description>Junan 个人博客</description>\n");
        xml.append("    <language>zh-CN</language>\n");
        xml.append("    <lastBuildDate>").append(LocalDateTime.now().format(RSS_DATE_FMT)).append("</lastBuildDate>\n");
        for (int i = 0; i < limit; i++) {
            ArticleDO article = articles.get(i);
            String link = websiteUrl + "/blog/article/" + article.getSlug();
            xml.append("    <item>\n");
            xml.append("      <title>").append(escapeXml(article.getTitle())).append("</title>\n");
            xml.append("      <link>").append(escapeXml(link)).append("</link>\n");
            xml.append("      <description>").append(escapeXml(article.getSummary())).append("</description>\n");
            if (article.getPublishTime() != null) {
                xml.append("      <pubDate>").append(article.getPublishTime().format(RSS_DATE_FMT)).append("</pubDate>\n");
            }
            xml.append("      <guid isPermaLink=\"true\">").append(escapeXml(link)).append("</guid>\n");
            xml.append("    </item>\n");
        }
        xml.append("  </channel>\n");
        xml.append("</rss>\n");
        return xml.toString();
    }

    private void appendUrl(StringBuilder xml, String loc, LocalDateTime lastmod, String changefreq, String priority) {
        xml.append("  <url>\n");
        xml.append("    <loc>").append(escapeXml(loc)).append("</loc>\n");
        if (lastmod != null) {
            xml.append("    <lastmod>").append(lastmod.format(W3C_DATE_FMT)).append("</lastmod>\n");
        }
        xml.append("    <changefreq>").append(changefreq).append("</changefreq>\n");
        xml.append("    <priority>").append(priority).append("</priority>\n");
        xml.append("  </url>\n");
    }

    /**
     * XML 特殊字符转义
     */
    private String escapeXml(String text) {
        if (text == null) {
            return "";
        }
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }

}
