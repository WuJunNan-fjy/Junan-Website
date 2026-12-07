-- ============================================================
-- junan 业务表：留言（message）
-- 平移自旧 Junan-Website 的 messages 表，按芋道 BaseDO 规范补充
-- creator/create_time/updater/update_time/deleted/tenant_id 字段
-- ============================================================

DROP TABLE IF EXISTS `junan_message`;
CREATE TABLE `junan_message` (
  `id`          bigint       NOT NULL AUTO_INCREMENT COMMENT '留言编号',
  `type`        varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '留言类型',
  `nickname`    varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '昵称',
  `contact`     varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '联系方式',
  `content`     varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '留言内容（纯文本）',
  `content_html` text         CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '留言渲染后 HTML（框架已 XSS 清洗）',
  `status`      tinyint      NOT NULL DEFAULT 0 COMMENT '状态：0-未读 1-已读 2-已回复 3-已删除',
  `reply`       varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '' COMMENT '回复内容（纯文本）',
  `reply_html`  text         CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '回复内容 HTML',
  `ip`          varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '提交者 IP',
  `email`       varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '邮箱',
  `os`          varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '操作系统',
  `browser`     varchar(50)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '浏览器',
  `address`     varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '地理位置',
  `creator`     varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `updater`     varchar(64)  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci  NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `deleted`     bit(1)       NOT NULL DEFAULT b'0' COMMENT '是否删除',
  `tenant_id`   bigint       NOT NULL DEFAULT 0 COMMENT '租户编号',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_create_time` (`create_time` ASC) USING BTREE,
  INDEX `idx_type_status` (`type` ASC, `status` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '留言表';

-- ============================================================
-- 菜单 / 权限初始化（留言管理）
-- type: 1-目录 2-菜单 3-按钮
-- ============================================================

-- 留言管理（目录，挂到系统管理下，parent_id=1；也可按需调整）
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9000, '留言管理', '', 2, 99, 1, 'junan/message', 'ep:chat-dot-round', 'junan/message/index', 'JunanMessageIndex', 0, b'1', b'1', b'1', 'admin', NOW(), '1', NOW(), b'0');

-- 查询按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9001, '留言查询', 'junan:message:query', 3, 1, 9000, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 回复按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9002, '留言回复', 'junan:message:reply', 3, 2, 9000, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 删除按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9003, '留言删除', 'junan:message:delete', 3, 3, 9000, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- 修改（标记已读）按钮权限
INSERT INTO `system_menu` (`id`, `name`, `permission`, `type`, `sort`, `parent_id`, `path`, `icon`, `component`, `component_name`, `status`, `visible`, `keep_alive`, `always_show`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (9004, '留言修改', 'junan:message:update', 3, 4, 9000, '', '', '', NULL, 0, b'1', b'1', b'1', 'admin', NOW(), '', NOW(), b'0');

-- ============================================================
-- 留言回复通知邮件模板（需在【系统管理-邮箱账号】中先配置好账号，
-- 并把下面的 account_id 改成实际账号编号；模板禁用时只记录日志不实际发送）
-- 模板参数：{nickname} 访客昵称、{content} 留言内容、{reply} 回复内容
-- ============================================================
INSERT INTO `system_mail_template` (`id`, `name`, `code`, `account_id`, `nickname`, `title`, `content`, `params`, `status`, `remark`, `creator`, `create_time`, `updater`, `update_time`, `deleted`)
VALUES (100, '留言回复通知', 'junan-message-reply', 1, 'Junan', '您的留言收到了回复',
        '<p>{nickname} 您好：</p><p>您在网站发表的留言：</p><p>{content}</p><p>收到了回复：</p><p>{reply}</p>',
        '["nickname","content","reply"]', 0, '留言模块回复通知模板', '1', NOW(), '1', NOW(), b'0');

