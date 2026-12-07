INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1, '系统管理', '', 1, 10, 0, '/system', 'ep:tools', NULL, NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2025-03-15 21:30:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2, '基础设施', '', 1, 20, 0, '/infra', 'ep:monitor', NULL, NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-03-01 08:28:40', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(100, '用户管理', 'system:user:list', 2, 1, 1, 'user', 'ep:avatar', 'system/user/index', 'SystemUser', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2025-03-15 21:30:41', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(101, '角色管理', '', 2, 2, 1, 'role', 'ep:user', 'system/role/index', 'SystemRole', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-05-01 18:35:29', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(102, '菜单管理', '', 2, 3, 1, 'menu', 'ep:menu', 'system/menu/index', 'SystemMenu', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:03:50', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(103, '部门管理', '', 2, 4, 1, 'dept', 'fa:address-card', 'system/dept/index', 'SystemDept', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:06:28', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(104, '岗位管理', '', 2, 5, 1, 'post', 'fa:address-book-o', 'system/post/index', 'SystemPost', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:06:39', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(105, '字典管理', '', 2, 6, 1, 'dict', 'ep:collection', 'system/dict/index', 'SystemDictType', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:07:12', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(106, '配置管理', '', 2, 8, 2, 'config', 'fa:connectdevelop', 'infra/config/index', 'InfraConfig', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:02:45', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(107, '通知公告', '', 2, 4, 2739, 'notice', 'ep:takeaway-box', 'system/notice/index', 'SystemNotice', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-22 23:56:17', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(108, '审计日志', '', 1, 9, 1, 'log', 'ep:document-copy', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:08:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(109, '令牌管理', '', 2, 2, 1261, 'token', 'fa:key', 'system/oauth2/token/index', 'SystemTokenClient', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:13:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(110, '定时任务', '', 2, 7, 2, 'job', 'fa-solid:tasks', 'infra/job/index', 'InfraJob', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:57:36', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(111, 'MySQL 监控', '', 2, 1, 2740, 'druid', 'fa-solid:box', 'infra/druid/index', 'InfraDruid', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:05:58', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(112, 'Java 监控', '', 2, 3, 2740, 'admin-server', 'ep:coffee-cup', 'infra/server/index', 'InfraAdminServer', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:06:57', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(113, 'Redis 监控', '', 2, 2, 2740, 'redis', 'fa:reddit-square', 'infra/redis/index', 'InfraRedis', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:06:09', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(114, '表单构建', 'infra:build:list', 2, 2, 2, 'build', 'fa:wpforms', 'infra/build/index', 'InfraBuild', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:51:35', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(115, '代码生成', 'infra:codegen:query', 2, 1, 2, 'codegen', 'ep:document-copy', 'infra/codegen/index', 'InfraCodegen', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 08:51:06', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(116, 'API 接口', 'infra:swagger:list', 2, 3, 2, 'swagger', 'fa:fighter-jet', 'infra/swagger/index', 'InfraSwagger', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-04-23 00:01:24', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(500, '操作日志', '', 2, 1, 108, 'operate-log', 'ep:position', 'system/operatelog/index', 'SystemOperateLog', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:09:59', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(501, '登录日志', '', 2, 2, 108, 'login-log', 'ep:promotion', 'system/loginlog/index', 'SystemLoginLog', 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2024-02-29 01:10:29', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1001, '用户查询', 'system:user:query', 3, 1, 100, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1002, '用户新增', 'system:user:create', 3, 2, 100, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1003, '用户修改', 'system:user:update', 3, 3, 100, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1004, '用户删除', 'system:user:delete', 3, 4, 100, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1005, '用户导出', 'system:user:export', 3, 5, 100, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1006, '用户导入', 'system:user:import', 3, 6, 100, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1007, '重置密码', 'system:user:update-password', 3, 7, 100, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1008, '角色查询', 'system:role:query', 3, 1, 101, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1009, '角色新增', 'system:role:create', 3, 2, 101, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1010, '角色修改', 'system:role:update', 3, 3, 101, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1011, '角色删除', 'system:role:delete', 3, 4, 101, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1012, '角色导出', 'system:role:export', 3, 5, 101, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1013, '菜单查询', 'system:menu:query', 3, 1, 102, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1014, '菜单新增', 'system:menu:create', 3, 2, 102, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1015, '菜单修改', 'system:menu:update', 3, 3, 102, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1016, '菜单删除', 'system:menu:delete', 3, 4, 102, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1017, '部门查询', 'system:dept:query', 3, 1, 103, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1018, '部门新增', 'system:dept:create', 3, 2, 103, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1019, '部门修改', 'system:dept:update', 3, 3, 103, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1020, '部门删除', 'system:dept:delete', 3, 4, 103, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1021, '岗位查询', 'system:post:query', 3, 1, 104, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1022, '岗位新增', 'system:post:create', 3, 2, 104, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1023, '岗位修改', 'system:post:update', 3, 3, 104, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1024, '岗位删除', 'system:post:delete', 3, 4, 104, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1025, '岗位导出', 'system:post:export', 3, 5, 104, '', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1026, '字典查询', 'system:dict:query', 3, 1, 105, '#', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1027, '字典新增', 'system:dict:create', 3, 2, 105, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1028, '字典修改', 'system:dict:update', 3, 3, 105, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1029, '字典删除', 'system:dict:delete', 3, 4, 105, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1030, '字典导出', 'system:dict:export', 3, 5, 105, '#', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1031, '配置查询', 'infra:config:query', 3, 1, 106, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1032, '配置新增', 'infra:config:create', 3, 2, 106, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1033, '配置修改', 'infra:config:update', 3, 3, 106, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1034, '配置删除', 'infra:config:delete', 3, 4, 106, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1035, '配置导出', 'infra:config:export', 3, 5, 106, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1036, '公告查询', 'system:notice:query', 3, 1, 107, '#', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1037, '公告新增', 'system:notice:create', 3, 2, 107, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1038, '公告修改', 'system:notice:update', 3, 3, 107, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1039, '公告删除', 'system:notice:delete', 3, 4, 107, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1040, '操作查询', 'system:operate-log:query', 3, 1, 500, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1042, '日志导出', 'system:operate-log:export', 3, 2, 500, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1043, '登录查询', 'system:login-log:query', 3, 1, 501, '#', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1045, '日志导出', 'system:login-log:export', 3, 3, 501, '#', '#', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1046, '令牌列表', 'system:oauth2-token:page', 3, 1, 109, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-05-09 23:54:42', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1048, '令牌删除', 'system:oauth2-token:delete', 3, 2, 109, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-05-09 23:54:53', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1050, '任务新增', 'infra:job:create', 3, 2, 110, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1051, '任务修改', 'infra:job:update', 3, 3, 110, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1052, '任务删除', 'infra:job:delete', 3, 4, 110, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1053, '状态修改', 'infra:job:update', 3, 5, 110, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1054, '任务导出', 'infra:job:export', 3, 7, 110, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1056, '生成修改', 'infra:codegen:update', 3, 2, 115, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1057, '生成删除', 'infra:codegen:delete', 3, 3, 115, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1058, '导入代码', 'infra:codegen:create', 3, 2, 115, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1059, '预览代码', 'infra:codegen:preview', 3, 4, 115, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1060, '生成代码', 'infra:codegen:download', 3, 5, 115, '', '', '', NULL, 0, 1, 1, 1, 'admin', '2021-01-05 17:03:48', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1063, '设置角色菜单权限', 'system:permission:assign-role-menu', 3, 6, 101, '', '', '', NULL, 0, 1, 1, 1, '', '2021-01-06 17:53:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1064, '设置角色数据权限', 'system:permission:assign-role-data-scope', 3, 7, 101, '', '', '', NULL, 0, 1, 1, 1, '', '2021-01-06 17:56:31', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1065, '设置用户角色', 'system:permission:assign-user-role', 3, 8, 101, '', '', '', NULL, 0, 1, 1, 1, '', '2021-01-07 10:23:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1066, '获得 Redis 监控信息', 'infra:redis:get-monitor-info', 3, 1, 113, '', '', '', NULL, 0, 1, 1, 1, '', '2021-01-26 01:02:31', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1067, '获得 Redis Key 列表', 'infra:redis:get-key-list', 3, 2, 113, '', '', '', NULL, 0, 1, 1, 1, '', '2021-01-26 01:02:52', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1070, '代码生成案例', '', 1, 1, 2, 'demo', 'ep:aim', 'infra/testDemo/index', NULL, 0, 1, 1, 1, '', '2021-02-06 12:42:49', '1', '2023-11-15 23:45:53', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1075, '任务触发', 'infra:job:trigger', 3, 8, 110, '', '', '', NULL, 0, 1, 1, 1, '', '2021-02-07 13:03:10', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1077, '链路追踪', '', 2, 4, 2740, 'skywalking', 'fa:eye', 'infra/skywalking/index', 'InfraSkyWalking', 0, 1, 1, 1, '', '2021-02-08 20:41:31', '1', '2024-04-23 00:07:15', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1078, '访问日志', '', 2, 1, 1083, 'api-access-log', 'ep:place', 'infra/apiAccessLog/index', 'InfraApiAccessLog', 0, 1, 1, 1, '', '2021-02-26 01:32:59', '1', '2024-02-29 08:54:57', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1082, '日志导出', 'infra:api-access-log:export', 3, 2, 1078, '', '', '', NULL, 0, 1, 1, 1, '', '2021-02-26 01:32:59', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1083, 'API 日志', '', 2, 4, 2, 'log', 'fa:tasks', NULL, NULL, 0, 1, 1, 1, '', '2021-02-26 02:18:24', '1', '2024-04-22 23:58:36', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1084, '错误日志', 'infra:api-error-log:query', 2, 2, 1083, 'api-error-log', 'ep:warning-filled', 'infra/apiErrorLog/index', 'InfraApiErrorLog', 0, 1, 1, 1, '', '2021-02-26 07:53:20', '1', '2024-02-29 08:55:17', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1085, '日志处理', 'infra:api-error-log:update-status', 3, 2, 1084, '', '', '', NULL, 0, 1, 1, 1, '', '2021-02-26 07:53:20', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1086, '日志导出', 'infra:api-error-log:export', 3, 3, 1084, '', '', '', NULL, 0, 1, 1, 1, '', '2021-02-26 07:53:20', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1087, '任务查询', 'infra:job:query', 3, 1, 110, '', '', '', NULL, 0, 1, 1, 1, '1', '2021-03-10 01:26:19', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1088, '日志查询', 'infra:api-access-log:query', 3, 1, 1078, '', '', '', NULL, 0, 1, 1, 1, '1', '2021-03-10 01:28:04', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1089, '日志查询', 'infra:api-error-log:query', 3, 1, 1084, '', '', '', NULL, 0, 1, 1, 1, '1', '2021-03-10 01:29:09', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1090, '文件列表', '', 2, 5, 1243, 'file', 'ep:upload-filled', 'infra/file/index', 'InfraFile', 0, 1, 1, 1, '', '2021-03-12 20:16:20', '1', '2024-02-29 08:53:02', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1091, '文件查询', 'infra:file:query', 3, 1, 1090, '', '', '', NULL, 0, 1, 1, 1, '', '2021-03-12 20:16:20', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1092, '文件删除', 'infra:file:delete', 3, 4, 1090, '', '', '', NULL, 0, 1, 1, 1, '', '2021-03-12 20:16:20', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1093, '短信管理', '', 1, 1, 2739, 'sms', 'ep:message', NULL, NULL, 0, 1, 1, 1, '1', '2021-04-05 01:10:16', '1', '2024-04-22 23:56:03', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1094, '短信渠道', '', 2, 0, 1093, 'sms-channel', 'fa:stack-exchange', 'system/sms/channel/index', 'SystemSmsChannel', 0, 1, 1, 1, '', '2021-04-01 11:07:15', '1', '2024-02-29 01:15:54', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1095, '短信渠道查询', 'system:sms-channel:query', 3, 1, 1094, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1096, '短信渠道创建', 'system:sms-channel:create', 3, 2, 1094, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1097, '短信渠道更新', 'system:sms-channel:update', 3, 3, 1094, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1098, '短信渠道删除', 'system:sms-channel:delete', 3, 4, 1094, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 11:07:15', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1100, '短信模板', '', 2, 1, 1093, 'sms-template', 'ep:connection', 'system/sms/template/index', 'SystemSmsTemplate', 0, 1, 1, 1, '', '2021-04-01 17:35:17', '1', '2024-02-29 01:16:18', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1101, '短信模板查询', 'system:sms-template:query', 3, 1, 1100, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1102, '短信模板创建', 'system:sms-template:create', 3, 2, 1100, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1103, '短信模板更新', 'system:sms-template:update', 3, 3, 1100, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1104, '短信模板删除', 'system:sms-template:delete', 3, 4, 1100, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1105, '短信模板导出', 'system:sms-template:export', 3, 5, 1100, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-01 17:35:17', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1106, '发送测试短信', 'system:sms-template:send-sms', 3, 6, 1100, '', '', '', NULL, 0, 1, 1, 1, '1', '2021-04-11 00:26:40', '1', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1107, '短信日志', '', 2, 2, 1093, 'sms-log', 'fa:edit', 'system/sms/log/index', 'SystemSmsLog', 0, 1, 1, 1, '', '2021-04-11 08:37:05', '1', '2024-02-29 08:49:02', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1108, '短信日志查询', 'system:sms-log:query', 3, 1, 1107, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-11 08:37:05', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1109, '短信日志导出', 'system:sms-log:export', 3, 5, 1107, '', '', '', NULL, 0, 1, 1, 1, '', '2021-04-11 08:37:05', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1138, '租户列表', '', 2, 0, 1224, 'list', 'ep:house', 'system/tenant/index', 'SystemTenant', 0, 1, 1, 1, '', '2021-12-14 12:31:43', '1', '2024-02-29 01:01:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1139, '租户查询', 'system:tenant:query', 3, 1, 1138, '', '', '', NULL, 0, 1, 1, 1, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1140, '租户创建', 'system:tenant:create', 3, 2, 1138, '', '', '', NULL, 0, 1, 1, 1, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1141, '租户更新', 'system:tenant:update', 3, 3, 1138, '', '', '', NULL, 0, 1, 1, 1, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1142, '租户删除', 'system:tenant:delete', 3, 4, 1138, '', '', '', NULL, 0, 1, 1, 1, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1143, '租户导出', 'system:tenant:export', 3, 5, 1138, '', '', '', NULL, 0, 1, 1, 1, '', '2021-12-14 12:31:44', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1185, '工作流程', '', 1, 50, 0, '/bpm', 'fa:medium', NULL, NULL, 0, 1, 1, 1, '1', '2021-12-30 20:26:36', '1', '2024-02-29 12:43:43', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1200, '审批中心', '', 2, 20, 1185, 'task', 'fa:tasks', NULL, NULL, 0, 1, 1, 1, '1', '2022-01-07 23:51:48', '1', '2024-03-21 00:33:15', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1224, '租户管理', '', 2, 0, 1, 'tenant', 'fa-solid:house-user', NULL, NULL, 0, 1, 1, 1, '1', '2022-02-20 01:41:13', '1', '2024-02-29 00:59:29', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1225, '租户套餐', '', 2, 0, 1224, 'package', 'fa:bars', 'system/tenantPackage/index', 'SystemTenantPackage', 0, 1, 1, 1, '', '2022-02-19 17:44:06', '1', '2024-02-29 01:01:43', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1226, '租户套餐查询', 'system:tenant-package:query', 3, 1, 1225, '', '', '', NULL, 0, 1, 1, 1, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1227, '租户套餐创建', 'system:tenant-package:create', 3, 2, 1225, '', '', '', NULL, 0, 1, 1, 1, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1228, '租户套餐更新', 'system:tenant-package:update', 3, 3, 1225, '', '', '', NULL, 0, 1, 1, 1, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1229, '租户套餐删除', 'system:tenant-package:delete', 3, 4, 1225, '', '', '', NULL, 0, 1, 1, 1, '', '2022-02-19 17:44:06', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1237, '文件配置', '', 2, 0, 1243, 'file-config', 'fa-solid:file-signature', 'infra/fileConfig/index', 'InfraFileConfig', 0, 1, 1, 1, '', '2022-03-15 14:35:28', '1', '2024-02-29 08:52:54', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1238, '文件配置查询', 'infra:file-config:query', 3, 1, 1237, '', '', '', NULL, 0, 1, 1, 1, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1239, '文件配置创建', 'infra:file-config:create', 3, 2, 1237, '', '', '', NULL, 0, 1, 1, 1, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1240, '文件配置更新', 'infra:file-config:update', 3, 3, 1237, '', '', '', NULL, 0, 1, 1, 1, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1241, '文件配置删除', 'infra:file-config:delete', 3, 4, 1237, '', '', '', NULL, 0, 1, 1, 1, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1242, '文件配置导出', 'infra:file-config:export', 3, 5, 1237, '', '', '', NULL, 0, 1, 1, 1, '', '2022-03-15 14:35:28', '', '2022-04-20 17:03:10', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1243, '文件管理', '', 2, 6, 2, 'file', 'ep:files', NULL, '', 0, 1, 1, 1, '1', '2022-03-16 23:47:40', '1', '2024-04-23 00:02:11', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1254, '作者动态', '', 1, 0, 0, 'https://github.com/your-org/junan', 'ep:avatar', NULL, NULL, 0, 1, 1, 1, '1', '2022-04-23 01:03:15', '1', '2025-04-29 17:45:38', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1255, '数据源配置', '', 2, 1, 2, 'data-source-config', 'ep:data-analysis', 'infra/dataSourceConfig/index', 'InfraDataSourceConfig', 0, 1, 1, 1, '', '2022-04-27 14:37:32', '1', '2024-02-29 08:51:25', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1256, '数据源配置查询', 'infra:data-source-config:query', 3, 1, 1255, '', '', '', NULL, 0, 1, 1, 1, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1257, '数据源配置创建', 'infra:data-source-config:create', 3, 2, 1255, '', '', '', NULL, 0, 1, 1, 1, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1258, '数据源配置更新', 'infra:data-source-config:update', 3, 3, 1255, '', '', '', NULL, 0, 1, 1, 1, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1259, '数据源配置删除', 'infra:data-source-config:delete', 3, 4, 1255, '', '', '', NULL, 0, 1, 1, 1, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1260, '数据源配置导出', 'infra:data-source-config:export', 3, 5, 1255, '', '', '', NULL, 0, 1, 1, 1, '', '2022-04-27 14:37:32', '', '2022-04-27 14:37:32', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1261, 'OAuth 2.0', '', 2, 10, 1, 'oauth2', 'fa:dashcube', NULL, NULL, 0, 1, 1, 1, '1', '2022-05-09 23:38:17', '1', '2024-02-29 01:12:08', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1263, '应用管理', '', 2, 0, 1261, 'oauth2/application', 'fa:hdd-o', 'system/oauth2/client/index', 'SystemOAuth2Client', 0, 1, 1, 1, '', '2022-05-10 16:26:33', '1', '2024-02-29 01:13:14', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1264, '客户端查询', 'system:oauth2-client:query', 3, 1, 1263, '', '', '', NULL, 0, 1, 1, 1, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:06', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1265, '客户端创建', 'system:oauth2-client:create', 3, 2, 1263, '', '', '', NULL, 0, 1, 1, 1, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:23', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1266, '客户端更新', 'system:oauth2-client:update', 3, 3, 1263, '', '', '', NULL, 0, 1, 1, 1, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:28', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1267, '客户端删除', 'system:oauth2-client:delete', 3, 4, 1263, '', '', '', NULL, 0, 1, 1, 1, '', '2022-05-10 16:26:33', '1', '2022-05-11 00:31:33', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1281, '报表管理', '', 2, 40, 0, '/report', 'ep:pie-chart', NULL, NULL, 0, 1, 1, 1, '1', '2022-07-10 20:22:15', '1', '2024-02-29 12:33:03', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(1282, '报表设计器', '', 2, 1, 1281, 'jimu-report', 'ep:trend-charts', 'report/jmreport/index', 'JimuReport', 0, 1, 1, 1, '1', '2022-07-10 20:26:36', '1', '2025-05-03 09:57:07', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2030, '营销中心', '', 1, 70, 2362, 'promotion', 'ep:present', NULL, NULL, 0, 1, 1, 1, '1', '2022-10-31 21:25:09', '1', '2023-09-30 11:54:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2083, '地区管理', '', 2, 14, 1, 'area', 'fa:map-marker', 'system/area/index', 'SystemArea', 0, 1, 1, 1, '1', '2022-12-23 17:35:05', '1', '2024-02-29 08:50:28', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2130, '邮箱管理', '', 2, 2, 2739, 'mail', 'fa-solid:mail-bulk', NULL, NULL, 0, 1, 1, 1, '1', '2023-01-25 17:27:44', '1', '2024-04-22 23:56:08', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2131, '邮箱账号', '', 2, 0, 2130, 'mail-account', 'fa:universal-access', 'system/mail/account/index', 'SystemMailAccount', 0, 1, 1, 1, '', '2023-01-25 09:33:48', '1', '2024-02-29 08:48:16', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2132, '账号查询', 'system:mail-account:query', 3, 1, 2131, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 09:33:48', '', '2023-01-25 09:33:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2133, '账号创建', 'system:mail-account:create', 3, 2, 2131, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 09:33:48', '', '2023-01-25 09:33:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2134, '账号更新', 'system:mail-account:update', 3, 3, 2131, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 09:33:48', '', '2023-01-25 09:33:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2135, '账号删除', 'system:mail-account:delete', 3, 4, 2131, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 09:33:48', '', '2023-01-25 09:33:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2136, '邮件模版', '', 2, 0, 2130, 'mail-template', 'fa:tag', 'system/mail/template/index', 'SystemMailTemplate', 0, 1, 1, 1, '', '2023-01-25 12:05:31', '1', '2024-02-29 08:48:41', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2137, '模版查询', 'system:mail-template:query', 3, 1, 2136, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 12:05:31', '', '2023-01-25 12:05:31', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2138, '模版创建', 'system:mail-template:create', 3, 2, 2136, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 12:05:31', '', '2023-01-25 12:05:31', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2139, '模版更新', 'system:mail-template:update', 3, 3, 2136, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 12:05:31', '', '2023-01-25 12:05:31', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2140, '模版删除', 'system:mail-template:delete', 3, 4, 2136, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-25 12:05:31', '', '2023-01-25 12:05:31', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2141, '邮件记录', '', 2, 0, 2130, 'mail-log', 'fa:edit', 'system/mail/log/index', 'SystemMailLog', 0, 1, 1, 1, '', '2023-01-26 02:16:50', '1', '2024-02-29 08:48:51', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2142, '日志查询', 'system:mail-log:query', 3, 1, 2141, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-26 02:16:50', '', '2023-01-26 02:16:50', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2143, '发送测试邮件', 'system:mail-template:send-mail', 3, 5, 2136, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-01-26 23:29:15', '1', '2023-01-26 23:29:15', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2144, '站内信管理', '', 1, 3, 2739, 'notify', 'ep:message-box', NULL, NULL, 0, 1, 1, 1, '1', '2023-01-28 10:25:18', '1', '2024-04-22 23:56:12', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2145, '模板管理', '', 2, 0, 2144, 'notify-template', 'fa:archive', 'system/notify/template/index', 'SystemNotifyTemplate', 0, 1, 1, 1, '', '2023-01-28 02:26:42', '1', '2024-02-29 08:49:14', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2146, '站内信模板查询', 'system:notify-template:query', 3, 1, 2145, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-28 02:26:42', '', '2023-01-28 02:26:42', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2147, '站内信模板创建', 'system:notify-template:create', 3, 2, 2145, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-28 02:26:42', '', '2023-01-28 02:26:42', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2148, '站内信模板更新', 'system:notify-template:update', 3, 3, 2145, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-28 02:26:42', '', '2023-01-28 02:26:42', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2149, '站内信模板删除', 'system:notify-template:delete', 3, 4, 2145, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-28 02:26:42', '', '2023-01-28 02:26:42', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2150, '发送测试站内信', 'system:notify-template:send-notify', 3, 5, 2145, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-01-28 10:54:43', '1', '2023-01-28 10:54:43', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2151, '消息记录', '', 2, 0, 2144, 'notify-message', 'fa:edit', 'system/notify/message/index', 'SystemNotifyMessage', 0, 1, 1, 1, '', '2023-01-28 04:28:22', '1', '2024-02-29 08:49:22', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2152, '站内信消息查询', 'system:notify-message:query', 3, 1, 2151, '', '', '', NULL, 0, 1, 1, 1, '', '2023-01-28 04:28:22', '', '2023-01-28 04:28:22', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2153, '大屏设计器', '', 2, 2, 1281, 'go-view', 'fa:area-chart', 'report/goview/index', 'GoView', 0, 1, 1, 1, '1', '2023-02-07 00:03:19', '1', '2025-05-03 09:57:03', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2154, '创建项目', 'report:go-view-project:create', 3, 1, 2153, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-02-07 19:25:14', '1', '2023-02-07 19:25:14', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2155, '更新项目', 'report:go-view-project:update', 3, 2, 2153, '', '', '', '', 0, 1, 1, 1, '1', '2023-02-07 19:25:34', '1', '2024-04-24 20:01:18', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2156, '查询项目', 'report:go-view-project:query', 3, 0, 2153, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-02-07 19:25:53', '1', '2023-02-07 19:25:53', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2157, '使用 SQL 查询数据', 'report:go-view-data:get-by-sql', 3, 3, 2153, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-02-07 19:26:15', '1', '2023-02-07 19:26:15', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2158, '使用 HTTP 查询数据', 'report:go-view-data:get-by-http', 3, 4, 2153, '', '', '', NULL, 0, 1, 1, 1, '1', '2023-02-07 19:26:35', '1', '2023-02-07 19:26:35', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2159, 'Boot 开发文档', '', 1, 1, 0, 'https://github.com/your-org/junan', 'ep:document', NULL, NULL, 0, 1, 1, 1, '1', '2023-02-10 22:46:28', '1', '2024-07-28 11:36:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2160, 'Cloud 开发文档', '', 1, 2, 0, 'https://github.com/your-org/junan', 'ep:document-copy', NULL, NULL, 0, 1, 1, 1, '1', '2023-02-10 22:47:07', '1', '2023-12-02 21:32:29', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2209, '秒杀活动', '', 2, 3, 2030, 'seckill', 'ep:place', '', '', 0, 1, 1, 1, '1', '2023-06-24 17:39:13', '1', '2023-06-24 18:55:15', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2262, '会员中心', '', 1, 55, 0, '/member', 'ep:bicycle', NULL, NULL, 0, 1, 1, 1, '1', '2023-06-10 00:42:03', '1', '2023-08-20 09:23:56', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2300, '会员签到', '', 1, 11, 2262, 'signin', 'ep:alarm-clock', '', '', 0, 1, 1, 1, '1', '2023-06-27 22:49:53', '1', '2023-08-20 09:23:48', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2303, '拼团活动', '', 2, 3, 2030, 'combination', 'fa:group', '', '', 0, 1, 1, 1, '1', '2023-08-12 17:19:54', '1', '2023-08-12 17:20:05', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2310, '砍价活动', '', 2, 4, 2030, 'bargain', 'ep:box', '', '', 0, 1, 1, 1, '1', '2023-08-13 00:27:25', '1', '2023-08-13 00:27:25', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2365, '优惠劵', '', 1, 2, 2030, 'coupon', 'fa-solid:disease', '', '', 0, 1, 1, 1, '1', '2023-10-03 12:39:15', '1', '2023-10-05 00:16:07', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2387, '内容管理', '', 1, 1, 2030, 'content', 'ep:collection', '', '', 0, 1, 1, 1, '1', '2023-10-16 09:37:31', '1', '2023-10-16 09:37:31', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2390, '优惠活动', '', 1, 99, 2030, 'youhui', 'ep:aim', '', '', 0, 1, 1, 1, '1', '2023-10-21 19:23:49', '1', '2023-10-21 19:23:49', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2472, '主子表（内嵌）', '', 2, 12, 1070, 'demo03-inner', 'fa:power-off', 'infra/demo/demo03/inner/index', 'Demo03StudentInner', 0, 1, 1, 1, '', '2023-11-13 04:39:51', '1', '2023-11-16 23:53:46', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2478, '单表（增删改查）', '', 2, 1, 1070, 'demo01-contact', 'ep:bicycle', 'infra/demo/demo01/index', 'Demo01Contact', 0, 1, 1, 1, '', '2023-11-15 14:42:30', '1', '2023-11-16 20:34:40', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2479, '示例联系人查询', 'infra:demo01-contact:query', 3, 1, 2478, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-15 14:42:30', '', '2023-11-15 14:42:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2480, '示例联系人创建', 'infra:demo01-contact:create', 3, 2, 2478, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-15 14:42:30', '', '2023-11-15 14:42:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2481, '示例联系人更新', 'infra:demo01-contact:update', 3, 3, 2478, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-15 14:42:30', '', '2023-11-15 14:42:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2482, '示例联系人删除', 'infra:demo01-contact:delete', 3, 4, 2478, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-15 14:42:30', '', '2023-11-15 14:42:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2483, '示例联系人导出', 'infra:demo01-contact:export', 3, 5, 2478, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-15 14:42:30', '', '2023-11-15 14:42:30', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2484, '树表（增删改查）', '', 2, 2, 1070, 'demo02-category', 'fa:tree', 'infra/demo/demo02/index', 'Demo02Category', 0, 1, 1, 1, '', '2023-11-16 12:18:27', '1', '2023-11-16 20:35:01', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2485, '示例分类查询', 'infra:demo02-category:query', 3, 1, 2484, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:18:27', '', '2023-11-16 12:18:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2486, '示例分类创建', 'infra:demo02-category:create', 3, 2, 2484, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:18:27', '', '2023-11-16 12:18:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2487, '示例分类更新', 'infra:demo02-category:update', 3, 3, 2484, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:18:27', '', '2023-11-16 12:18:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2488, '示例分类删除', 'infra:demo02-category:delete', 3, 4, 2484, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:18:27', '', '2023-11-16 12:18:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2489, '示例分类导出', 'infra:demo02-category:export', 3, 5, 2484, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:18:27', '', '2023-11-16 12:18:27', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2490, '主子表（标准）', '', 2, 10, 1070, 'demo03-normal', 'fa:battery-3', 'infra/demo/demo03/normal/index', 'Demo03StudentNormal', 0, 1, 1, 1, '', '2023-11-16 12:53:37', '1', '2023-11-16 23:10:03', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2491, '学生查询', 'infra:demo03-student:query', 3, 1, 2490, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:53:37', '', '2023-11-16 12:53:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2492, '学生创建', 'infra:demo03-student:create', 3, 2, 2490, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:53:37', '', '2023-11-16 12:53:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2493, '学生更新', 'infra:demo03-student:update', 3, 3, 2490, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:53:37', '', '2023-11-16 12:53:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2494, '学生删除', 'infra:demo03-student:delete', 3, 4, 2490, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:53:37', '', '2023-11-16 12:53:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2495, '学生导出', 'infra:demo03-student:export', 3, 5, 2490, '', '', '', NULL, 0, 1, 1, 1, '', '2023-11-16 12:53:37', '', '2023-11-16 12:53:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2497, '主子表（ERP）', '', 2, 11, 1070, 'demo03-erp', 'ep:calendar', 'infra/demo/demo03/erp/index', 'Demo03StudentERP', 0, 1, 1, 1, '', '2023-11-16 15:50:59', '1', '2023-11-17 13:19:56', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2525, 'WebSocket', '', 2, 5, 2, 'websocket', 'ep:connection', 'infra/webSocket/index', 'InfraWebSocket', 0, 1, 1, 1, '1', '2023-11-23 19:41:55', '1', '2024-04-23 00:02:00', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2739, '消息中心', '', 1, 7, 1, 'messages', 'ep:chat-dot-round', '', '', 0, 1, 1, 1, '1', '2024-04-22 23:54:30', '1', '2024-04-23 09:36:35', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2740, '监控中心', '', 1, 10, 2, 'monitors', 'ep:monitor', '', '', 0, 1, 1, 1, '1', '2024-04-23 00:04:44', '1', '2024-04-23 00:04:44', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(2755, '删除项目', 'report:go-view-project:delete', 3, 2, 2153, '', '', '', '', 0, 1, 1, 1, '1', '2024-04-24 20:01:37', '1', '2024-04-24 20:01:37', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(5009, '仪表盘设计器', '', 2, 1, 1281, 'jimu-bi', 'fa:y-combinator', 'report/jmreport/bi', 'JimuBI', 0, 1, 1, 1, '1', '2025-05-03 09:57:15', '1', '2025-05-03 10:02:05', 0);

INSERT INTO `junan`.system_menu
(id, name, permission, `type`, sort, parent_id, `path`, icon, component, component_name, status, visible, keep_alive, always_show, creator, create_time, updater, update_time, deleted)
VALUES(5010, '租户切换', 'system:tenant:visit', 3, 999, 1138, '', '', '', '', 0, 1, 1, 1, '1', '2025-05-05 15:25:32', '1', '2025-05-05 15:25:32', 0);

