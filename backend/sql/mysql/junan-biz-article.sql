-- ============================================================
-- junan 业务表：文章（article / category / tag / tag_relation / comment）
-- 平移自旧 Junan-Website 的 articles 等表，按芋道 BaseDO 规范补充
-- creator/create_time/updater/update_time/deleted/tenant_id 字段；
-- 简化掉旧表 publish_year/publish_month/publish_day/publish_date 冗余列
-- ============================================================

DROP TABLE IF EXISTS `junan_article`;
CREATE TABLE `junan_article` (
  `id`               bigint       NOT NULL AUTO_INCREMENT COMMENT '文章编号',
  `title`            varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '文章标题',
  `slug`             varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT 'URL 标识',
  `summary`          varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '文章摘要',
  `cover_image`      varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '封面图片 URL',
  `content_markdown` longtext     CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT 'Markdown 正文',
  `content_html`     longtext     CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '渲染后 HTML 正文（框架已 XSS 清洗）',
  `category_id`      bigint       NULL DEFAULT NULL COMMENT '分类编号',
  `view_count`       bigint       NOT NULL DEFAULT 0 COMMENT '浏览次数',
  `like_count`       bigint       NOT NULL DEFAULT 0 COMMENT '点赞次数',
  `comment_count`    bigint       NOT NULL DEFAULT 0 COMMENT '评论数',
  `word_count`       bigint       NOT NULL DEFAULT 0 COMMENT '字数统计',
  `reading_time`     int          NOT NULL DEFAULT 1 COMMENT '预计阅读时长，单位：分钟',
  `is_published`     tinyint      NOT NULL DEFAULT 0 COMMENT '是否发布：0-否 1-是',
  `is_top`           tinyint      NOT NULL DEFAULT 0 COMMENT '是否置顶：0-否 1-是',
  `publish_time`     datetime     NULL DEFAULT NULL COMMENT '发布时间',
  `creator`          varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`          varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time`      datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`          bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`        bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_slug` (`slug` ASC) USING BTREE,
  INDEX `idx_category_id` (`category_id` ASC) USING BTREE,
  INDEX `idx_published_top_time` (`is_published` ASC, `is_top` ASC, `publish_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文章表';

DROP TABLE IF EXISTS `junan_article_category`;
CREATE TABLE `junan_article_category` (
  `id`            bigint       NOT NULL AUTO_INCREMENT COMMENT '分类编号',
  `name`          varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '分类名称',
  `slug`          varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'URL 标识',
  `description`   varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '分类描述',
  `sort`          int          NOT NULL DEFAULT 0 COMMENT '排序，越小越靠前',
  `article_count` int          NOT NULL DEFAULT 0 COMMENT '文章数量',
  `creator`       varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`       varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`       bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`     bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_name` (`name` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文章分类表';

DROP TABLE IF EXISTS `junan_article_tag`;
CREATE TABLE `junan_article_tag` (
  `id`            bigint       NOT NULL AUTO_INCREMENT COMMENT '标签编号',
  `name`          varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '标签名称',
  `slug`          varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT 'URL 标识',
  `article_count` int          NOT NULL DEFAULT 0 COMMENT '文章数量',
  `creator`       varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`       varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time`   datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`       bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`     bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_name` (`name` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文章标签表';

DROP TABLE IF EXISTS `junan_article_tag_relation`;
CREATE TABLE `junan_article_tag_relation` (
  `id`          bigint   NOT NULL AUTO_INCREMENT COMMENT '关联编号',
  `article_id`  bigint   NOT NULL COMMENT '文章编号',
  `tag_id`      bigint   NOT NULL COMMENT '标签编号',
  `creator`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`     varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`     bit(1)   NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`   bigint   NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_article_id` (`article_id` ASC) USING BTREE,
  INDEX `idx_tag_id` (`tag_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文章-标签关联表';

DROP TABLE IF EXISTS `junan_article_comment`;
CREATE TABLE `junan_article_comment` (
  `id`              bigint        NOT NULL AUTO_INCREMENT COMMENT '评论编号',
  `article_id`      bigint        NOT NULL COMMENT '文章编号',
  `root_id`         bigint        NOT NULL DEFAULT 0 COMMENT '根评论编号，0-一级评论',
  `parent_id`       bigint        NOT NULL DEFAULT 0 COMMENT '父评论编号，0-一级评论',
  `parent_nickname` varchar(50)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '父评论昵称',
  `content`         varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '' COMMENT '评论内容（纯文本）',
  `content_html`    text          CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '评论渲染后 HTML（框架已 XSS 清洗）',
  `nickname`        varchar(50)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '昵称',
  `email`           varchar(100)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '邮箱',
  `contact`         varchar(100)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '联系方式',
  `location`        varchar(255)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '地理位置',
  `os`              varchar(50)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '操作系统',
  `browser`         varchar(50)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '浏览器',
  `ip`              varchar(50)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '提交者 IP',
  `is_approved`     tinyint       NOT NULL DEFAULT 0 COMMENT '是否审核通过：0-否 1-是',
  `is_markdown`     tinyint       NOT NULL DEFAULT 0 COMMENT '是否使用 Markdown：0-否 1-是',
  `is_secret`       tinyint       NOT NULL DEFAULT 0 COMMENT '是否匿名：0-否 1-是',
  `is_edited`       tinyint       NOT NULL DEFAULT 0 COMMENT '是否编辑过：0-否 1-是',
  `is_admin_reply`  tinyint       NOT NULL DEFAULT 0 COMMENT '是否管理员回复：0-否 1-是',
  `creator`         varchar(64)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time`     datetime      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`         varchar(64)   CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time`     datetime      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`         bit(1)        NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`       bigint        NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_article_approved` (`article_id` ASC, `is_approved` ASC) USING BTREE,
  INDEX `idx_root_id` (`root_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '文章评论表';

-- ============================================================
-- 菜单 / 权限初始化（博客管理）
-- type: 1-目录 2-菜单 3-按钮
-- 菜单 id 从 9100 起，避开留言模块的 9000-9004
-- ============================================================

-- 博客管理（目录，挂到系统管理下，parent_id=1）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9100, '博客管理', '', 1, 98, 1, 'junan/blog', 'ep:notebook', NULL, NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');

-- 文章管理（菜单）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9101, '文章管理', '', 2, 1, 9100, 'junan/article', 'ep:document', 'junan/article/index', 'JunanArticleIndex', 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9111, '文章查询', 'junan:article:query', 3, 1, 9101, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9112, '文章创建', 'junan:article:create', 3, 2, 9101, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9113, '文章更新', 'junan:article:update', 3, 3, 9101, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9114, '文章删除', 'junan:article:delete', 3, 4, 9101, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 分类管理（菜单）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9102, '分类管理', '', 2, 2, 9100, 'junan/article-category', 'ep:folder', 'junan/article-category/index', 'JunanArticleCategoryIndex', 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9121, '分类查询', 'junan:article-category:query', 3, 1, 9102, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9122, '分类创建', 'junan:article-category:create', 3, 2, 9102, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9123, '分类更新', 'junan:article-category:update', 3, 3, 9102, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9124, '分类删除', 'junan:article-category:delete', 3, 4, 9102, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 标签管理（菜单）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9103, '标签管理', '', 2, 3, 9100, 'junan/article-tag', 'ep:price-tag', 'junan/article-tag/index', 'JunanArticleTagIndex', 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9131, '标签查询', 'junan:article-tag:query', 3, 1, 9103, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9132, '标签创建', 'junan:article-tag:create', 3, 2, 9103, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9133, '标签更新', 'junan:article-tag:update', 3, 3, 9103, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9134, '标签删除', 'junan:article-tag:delete', 3, 4, 9103, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 评论管理（菜单）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9104, '评论管理', '', 2, 4, 9100, 'junan/article-comment', 'ep:chat-line-square', 'junan/article-comment/index', 'JunanArticleCommentIndex', 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9141, '评论查询', 'junan:article-comment:query', 3, 1, 9104, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9142, '评论创建', 'junan:article-comment:create', 3, 2, 9104, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9143, '评论更新', 'junan:article-comment:update', 3, 3, 9104, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9144, '评论删除', 'junan:article-comment:delete', 3, 4, 9104, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');
