/*
 Navicat Premium Data Transfer

 Source Server         : new_loongsec
 Source Server Type    : MySQL
 Source Server Version : 80300
 Source Host           : localhost:3306
 Source Schema         : ry-vue

 Target Server Type    : MySQL
 Target Server Version : 80300
 File Encoding         : 65001

 Date: 14/05/2024 14:02:22
*/

# SET NAMES utf8;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for base_crosses
-- ----------------------------
DROP TABLE IF EXISTS `base_crosses`;
CREATE TABLE `base_crosses`  (
  `ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '路口ID全局唯一区域ID码+5-sn',
  `REGION_ID` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区域ID码[6+3]+3',
  `TS_CONTROLER_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机ID码 TCC12+5',
  `CROSS_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路口名称',
  `FEATURE` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路口特征',
  `IS_KEY` tinyint(1) NULL DEFAULT NULL COMMENT '是否关键路口：1，是；0，不是',
  `LAT` double(10, 6) NULL DEFAULT NULL COMMENT '纬度',
  `LON` double(10, 6) NULL DEFAULT NULL COMMENT '经度',
  `IMAGE` mediumblob NULL COMMENT '路口渠化图片',
  `VECTOGRAM` varbinary(255) NULL DEFAULT NULL COMMENT '矢量图二进制存储',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_crosses
-- ----------------------------

-- ----------------------------
-- Table structure for base_lampgroup_types
-- ----------------------------
DROP TABLE IF EXISTS `base_lampgroup_types`;
CREATE TABLE `base_lampgroup_types`  (
  `ID` int(0) NOT NULL,
  `CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '灯组类型编码',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '灯组类型名称',
  `COMMENT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '灯组类型描述',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_lampgroup_types
-- ----------------------------

-- ----------------------------
-- Table structure for base_lanes
-- ----------------------------
DROP TABLE IF EXISTS `base_lanes`;
CREATE TABLE `base_lanes`  (
  `ID` int(0) NOT NULL,
  `CROSS_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '路口ID编码12+5',
  `LANE_NO` smallint(0) NOT NULL COMMENT '车道序号',
  `DIRECTION` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '进口车道所在的方向 取系统代码表',
  `ATTRIBUTE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '车道属性 取系统代码表',
  `MOVEMENT` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '车道交通流向 取系统代码表',
  `FEATURE` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '车道特性 取系统代码表',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_lanes
-- ----------------------------

-- ----------------------------
-- Table structure for base_pedestrians
-- ----------------------------
DROP TABLE IF EXISTS `base_pedestrians`;
CREATE TABLE `base_pedestrians`  (
  `ID` int(0) NOT NULL COMMENT '人行道id',
  `PHASE_ID` int(0) NOT NULL COMMENT '相位id',
  `PEDESTRIAN_NO` smallint(0) NOT NULL COMMENT '人行道序号',
  `DIRECTION` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '人行道放行方向 取系统代码表',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_pedestrians
-- ----------------------------

-- ----------------------------
-- Table structure for base_regions
-- ----------------------------
DROP TABLE IF EXISTS `base_regions`;
CREATE TABLE `base_regions`  (
  `ID` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '6位行政区划区域码+3位子区编号+3位序号',
  `PARENT_ID` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '所属区域ID',
  `REGION_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区域名称',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '最后更新时间',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of base_regions
-- ----------------------------
INSERT INTO `base_regions` VALUES ('1', '-1', '合肥市', '2024-05-07 15:08:14');
INSERT INTO `base_regions` VALUES ('10', '3', '海恒中队', '2024-05-07 15:10:08');
INSERT INTO `base_regions` VALUES ('11', '2', '井岗大队', '2024-05-07 15:10:21');
INSERT INTO `base_regions` VALUES ('2', '1', '蜀山区', '2024-05-07 15:08:23');
INSERT INTO `base_regions` VALUES ('3', '1', '包河区', '2024-05-07 15:08:31');
INSERT INTO `base_regions` VALUES ('4', '1', '庐阳区', '2024-05-07 15:08:44');
INSERT INTO `base_regions` VALUES ('5', '1', '瑶海区', '2024-05-07 15:08:56');
INSERT INTO `base_regions` VALUES ('6', '1', '长丰县', '2024-05-07 15:09:05');
INSERT INTO `base_regions` VALUES ('7', '1', '肥西县', '2024-05-07 15:09:18');
INSERT INTO `base_regions` VALUES ('8', '1', '肥东县', '2024-05-07 15:09:29');
INSERT INTO `base_regions` VALUES ('9', '2', '电子产业园中队', '2024-05-07 15:09:51');

-- ----------------------------
-- Table structure for ems_dets
-- ----------------------------
DROP TABLE IF EXISTS `ems_dets`;
CREATE TABLE `ems_dets`  (
  `ID` char(14) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '检测器编号 全局唯一，取值路口编号+2位顺序号',
  `CROSS_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '路口ID 全局唯一，12+5',
  `DISTANCE` int(0) NULL DEFAULT NULL COMMENT '距停车线距离。单位cm',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  `DET_PHASE` int(0) NULL DEFAULT NULL COMMENT '检测器对应请求相位',
  `DET_TYPE` int(0) NULL DEFAULT NULL COMMENT '检测器类型',
  `DET_DIRECTION` int(0) NULL DEFAULT NULL COMMENT '检测器方向',
  `AVAILABLE_TIME` int(0) NULL DEFAULT NULL COMMENT '有效时间',
  `DET_OPTION` int(0) NULL DEFAULT NULL COMMENT '检测器选项参数',
  `SATURATION_FLOW` int(0) NULL DEFAULT NULL COMMENT '对应车道饱和流量',
  `OCCUPANCY_RATE` int(0) NULL DEFAULT NULL COMMENT '对应车道饱和占有率',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ems_dets
-- ----------------------------

-- ----------------------------
-- Table structure for ems_info
-- ----------------------------
DROP TABLE IF EXISTS `ems_info`;
CREATE TABLE `ems_info`  (
  `ID` int(0) NOT NULL COMMENT '信号机类型ID',
  `CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机类型编号',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机类型名称',
  `COMMENTS` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ems_info
-- ----------------------------

-- ----------------------------
-- Table structure for ems_ts_controler_types
-- ----------------------------
DROP TABLE IF EXISTS `ems_ts_controler_types`;
CREATE TABLE `ems_ts_controler_types`  (
  `ID` int(0) NOT NULL,
  `CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机类型编码',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机类型名称',
  `COMMENTS` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `EMS_ID` int(0) NULL DEFAULT NULL COMMENT '产品制造商ID',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ems_ts_controler_types
-- ----------------------------

-- ----------------------------
-- Table structure for ems_ts_controlers
-- ----------------------------
DROP TABLE IF EXISTS `ems_ts_controlers`;
CREATE TABLE `ems_ts_controlers`  (
  `ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '12位交管部门机构代码+5位序号',
  `EMS_ID` int(0) NULL DEFAULT NULL COMMENT '产品制造商id',
  `TYPE_ID` int(0) NULL DEFAULT NULL COMMENT '规格型号ID',
  `PROTOCOL_VERID` int(0) NULL DEFAULT NULL COMMENT '通信协议版本ID',
  `SERIAL_NO` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '产品序列号',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ems_ts_controlers
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '代码生成业务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table
-- ----------------------------
INSERT INTO `gen_table` VALUES (2, 'sys_users', '', NULL, NULL, 'SysUsers', 'crud', '', 'com.ruoyi.system', 'system', 'users', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 09:59:05', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (3, 'base_lampgroup_types', '', NULL, NULL, 'BaseLampgroupTypes', 'crud', '', 'com.ruoyi.system', 'system', 'types', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (4, 'base_lanes', '', NULL, NULL, 'BaseLanes', 'crud', '', 'com.ruoyi.system', 'system', 'lanes', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (5, 'base_pedestrians', '', NULL, NULL, 'BasePedestrians', 'crud', '', 'com.ruoyi.system', 'system', 'pedestrians', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (6, 'base_regions', '', NULL, NULL, 'BaseRegions', 'crud', '', 'com.ruoyi.system', 'system', 'regions', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (7, 'ems_dets', '', NULL, NULL, 'EmsDets', 'crud', '', 'com.ruoyi.system', 'system', 'dets', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (8, 'ems_info', '', NULL, NULL, 'EmsInfo', 'crud', '', 'com.ruoyi.system', 'system', 'info', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (9, 'ems_ts_controler_types', '', NULL, NULL, 'EmsTsControlerTypes', 'crud', '', 'com.ruoyi.system', 'system', 'types', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (10, 'ems_ts_controlers', '', NULL, NULL, 'EmsTsControlers', 'crud', '', 'com.ruoyi.system', 'system', 'controlers', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (11, 'sys_roles', '', NULL, NULL, 'SysRoles', 'crud', '', 'com.ruoyi.system', 'system', 'roles', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (12, 'sys_user_group', '', NULL, NULL, 'SysUserGroup', 'crud', '', 'com.ruoyi.system', 'system', 'group', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:01', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (13, 'base_crosses', '', NULL, NULL, 'BaseCrosses', 'crud', '', 'com.ruoyi.system', 'system', 'crosses', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:13', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (14, 'itc_stage_phase', '', NULL, NULL, 'ItcStagePhase', 'crud', '', 'com.ruoyi.system', 'system', 'phase', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:13', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (15, 'sys_group_region', '', NULL, NULL, 'SysGroupRegion', 'crud', '', 'com.ruoyi.system', 'system', 'region', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:13', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (16, 'sys_groups', '', NULL, NULL, 'SysGroups', 'crud', '', 'com.ruoyi.system', 'system', 'groups', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:13', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (17, 'sys_menus', '', NULL, NULL, 'SysMenus', 'crud', '', 'com.ruoyi.system', 'system', 'menus', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (18, 'sys_user_role', '', NULL, NULL, 'SysUserRole', 'crud', '', 'com.ruoyi.system', 'system', 'role', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (19, 'utc_lampgroups', '', NULL, NULL, 'UtcLampgroups', 'crud', '', 'com.ruoyi.system', 'system', 'lampgroups', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (20, 'utc_lane_lampgroup', '', NULL, NULL, 'UtcLaneLampgroup', 'crud', '', 'com.ruoyi.system', 'system', 'lampgroup', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (21, 'utc_phase', '', NULL, NULL, 'UtcPhase', 'crud', '', 'com.ruoyi.system', 'system', 'phase', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (22, 'utc_phase_lampgroup', '', NULL, NULL, 'UtcPhaseLampgroup', 'crud', '', 'com.ruoyi.system', 'system', 'lampgroup', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (23, 'utc_plan', '', NULL, NULL, 'UtcPlan', 'crud', '', 'com.ruoyi.system', 'system', 'plan', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (24, 'utc_schedul_plan', '', NULL, NULL, 'UtcSchedulPlan', 'crud', '', 'com.ruoyi.system', 'system', 'plan', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (25, 'utc_stage', '', NULL, NULL, 'UtcStage', 'crud', '', 'com.ruoyi.system', 'system', 'stage', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (26, 'utc_stage_plan', '', NULL, NULL, 'UtcStagePlan', 'crud', '', 'com.ruoyi.system', 'system', 'plan', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-07 10:00:29', '', NULL, NULL);
INSERT INTO `gen_table` VALUES (27, 'sys_roles_menus', '', NULL, NULL, 'SysRolesMenus', 'crud', '', 'com.ruoyi.system', 'system', 'menus', NULL, 'ruoyi', '0', '/', NULL, 'admin', '2024-05-13 14:04:45', '', NULL, NULL);

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint(0) NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int(0) NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 182 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------
INSERT INTO `gen_table_column` VALUES (20, 2, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (21, 2, 'LOGIN_NAME', '登录名', 'varchar(32)', 'String', 'loginName', '0', '0', '1', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (22, 2, 'PASSWORD', '密码', 'varchar(32)', 'String', 'PASSWORD', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (23, 2, 'NAME', '姓名', 'varchar(32)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (24, 2, 'PHONE', '手机号', 'varchar(20)', 'String', 'PHONE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (25, 2, 'EMAIL', '邮箱', 'varchar(64)', 'String', 'EMAIL', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (26, 2, 'ENABLED', '有效', 'tinyint(1)', 'Integer', 'ENABLED', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (27, 2, 'UPDATE_TIME', '最后更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 8, 'admin', '2024-05-07 09:59:05', '', NULL);
INSERT INTO `gen_table_column` VALUES (28, 3, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (29, 3, 'CODE', '灯组类型编码', 'varchar(32)', 'String', 'CODE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (30, 3, 'NAME', '灯组类型名称', 'varchar(64)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (31, 3, 'COMMENT', '灯组类型描述', 'varchar(64)', 'String', 'COMMENT', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (32, 4, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (33, 4, 'CROSS_ID', '路口ID编码12+5', 'char(17)', 'String', 'crossId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (34, 4, 'LANE_NO', '车道序号', 'smallint', 'Long', 'laneNo', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (35, 4, 'DIRECTION', '进口车道所在的方向 取系统代码表', 'varchar(32)', 'String', 'DIRECTION', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (36, 4, 'ATTRIBUTE', '车道属性 取系统代码表', 'varchar(32)', 'String', 'ATTRIBUTE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (37, 4, 'MOVEMENT', '车道交通流向 取系统代码表', 'varchar(12)', 'String', 'MOVEMENT', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (38, 4, 'FEATURE', '车道特性 取系统代码表', 'varchar(12)', 'String', 'FEATURE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (39, 4, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 8, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (40, 5, 'ID', '人行道id', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (41, 5, 'PHASE_ID', '相位id', 'int', 'Long', 'phaseId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (42, 5, 'PEDESTRIAN_NO', '人行道序号', 'smallint', 'Long', 'pedestrianNo', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (43, 5, 'DIRECTION', '人行道放行方向 取系统代码表', 'varchar(32)', 'String', 'DIRECTION', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (44, 5, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 5, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (45, 6, 'ID', '6位行政区划区域码+3位子区编号+3位序号', 'char(12)', 'String', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (46, 6, 'PARENT_ID', '所属区域ID', 'char(12)', 'String', 'parentId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (47, 6, 'REGION_NAME', '区域名称', 'varchar(32)', 'String', 'regionName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (48, 6, 'UPDATE_TIME', '最后更新时间', 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (49, 7, 'ID', '检测器编号 全局唯一，取值路口编号+2位顺序号', 'char(14)', 'String', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (50, 7, 'CROSS_ID', '路口ID 全局唯一，12+5', 'char(17)', 'String', 'crossId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (51, 7, 'DISTANCE', '距停车线距离。单位cm', 'int', 'Long', 'DISTANCE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (52, 7, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (53, 7, 'DET_PHASE', '检测器对应请求相位', 'int', 'Long', 'detPhase', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (54, 7, 'DET_TYPE', '检测器类型', 'int', 'Long', 'detType', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'select', '', 6, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (55, 7, 'DET_DIRECTION', '检测器方向', 'int', 'Long', 'detDirection', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (56, 7, 'AVAILABLE_TIME', '有效时间', 'int', 'Long', 'availableTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (57, 7, 'DET_OPTION', '检测器选项参数', 'int', 'Long', 'detOption', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (58, 7, 'SATURATION_FLOW', '对应车道饱和流量', 'int', 'Long', 'saturationFlow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (59, 7, 'OCCUPANCY_RATE', '对应车道饱和占有率', 'int', 'Long', 'occupancyRate', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (60, 8, 'ID', '信号机类型ID', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (61, 8, 'CODE', '信号机类型编号', 'varchar(32)', 'String', 'CODE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (62, 8, 'NAME', '信号机类型名称', 'varchar(64)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (63, 8, 'COMMENTS', '备注', 'varchar(64)', 'String', 'COMMENTS', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (64, 9, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (65, 9, 'CODE', '信号机类型编码', 'varchar(32)', 'String', 'CODE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (66, 9, 'NAME', '信号机类型名称', 'varchar(64)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (67, 9, 'COMMENTS', '备注', 'varchar(64)', 'String', 'COMMENTS', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (68, 9, 'EMS_ID', '产品制造商ID', 'int', 'Long', 'emsId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (69, 10, 'ID', '12位交管部门机构代码+5位序号', 'char(17)', 'String', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (70, 10, 'EMS_ID', '产品制造商id', 'int', 'Long', 'emsId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (71, 10, 'TYPE_ID', '规格型号ID', 'int', 'Long', 'typeId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (72, 10, 'PROTOCOL_VERID', '通信协议版本ID', 'int', 'Long', 'protocolVerid', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (73, 10, 'SERIAL_NO', '产品序列号', 'varchar(128)', 'String', 'serialNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (74, 10, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 6, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (75, 11, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (76, 11, 'CODE', '角色编码', 'varchar(32)', 'String', 'CODE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (77, 11, 'NAME', '角色名称', 'varchar(64)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (78, 11, 'COMMENT', '角色描述', 'varchar(64)', 'String', 'COMMENT', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (79, 12, 'USER_ID', NULL, 'int', 'Long', 'userId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (80, 12, 'GROUP_ID', NULL, 'int', 'Long', 'groupId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:01', '', NULL);
INSERT INTO `gen_table_column` VALUES (81, 13, 'ID', '路口ID全局唯一区域ID码+5-sn', 'char(17)', 'String', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (82, 13, 'REGION_ID', '区域ID码[6+3]+3', 'char(12)', 'String', 'regionId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (83, 13, 'TS_CONTROLER_ID', '信号机ID码 TCC12+5', 'char(17)', 'String', 'tsControlerId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (84, 13, 'CROSS_NAME', '路口名称', 'varchar(32)', 'String', 'crossName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (85, 13, 'FEATURE', '路口特征', 'varchar(12)', 'String', 'FEATURE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (86, 13, 'IS_KEY', '是否关键路口：1，是；0，不是', 'tinyint(1)', 'Integer', 'isKey', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (87, 13, 'LAT', '纬度', 'double(10,6)', 'BigDecimal', 'LAT', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (88, 13, 'LON', '经度', 'double(10,6)', 'BigDecimal', 'LON', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (89, 13, 'IMAGE', '路口渠化图片', 'mediumblob', 'String', 'IMAGE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'imageUpload', '', 9, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (90, 13, 'VECTOGRAM', '矢量图二进制存储', 'varbinary(255)', 'String', 'VECTOGRAM', '0', '0', '0', '1', '1', '1', '1', 'EQ', NULL, '', 10, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (91, 14, 'STAGE_ID', '阶段ID', 'int', 'Long', 'stageId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (92, 14, 'PHASE_ID', '相位ID', 'bigint', 'Long', 'phaseId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (93, 14, 'PHASE_ORDER', '相位顺序', 'int', 'Long', 'phaseOrder', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (94, 14, 'DEFER_SY_TIME', '推迟启动秒数', 'tinyint(1)', 'Integer', 'deferSyTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (95, 14, 'EARLY_END_TIME', '提早结束秒数', 'tinyint(1)', 'Integer', 'earlyEndTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (96, 15, 'REGION_ID', '区域ID全局唯一，6+3+3', 'char(12)', 'String', 'regionId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (97, 15, 'GROUP_ID', NULL, 'int', 'Long', 'groupId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (98, 16, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (99, 16, 'CODE', '工作组编码', 'varchar(32)', 'String', 'CODE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (100, 16, 'NAME', '工作组名称', 'varchar(64)', 'String', 'NAME', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (101, 16, 'COMMENT', '工作组描述', 'varchar(64)', 'String', 'COMMENT', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:13', '', NULL);
INSERT INTO `gen_table_column` VALUES (102, 17, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (103, 17, 'MENU_NAME', NULL, 'varchar(64)', 'String', 'menuName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (104, 17, 'MENU_LINK', NULL, 'varchar(128)', 'String', 'menuLink', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (105, 17, 'MENU_ACTION', NULL, 'varchar(128)', 'String', 'menuAction', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (106, 17, 'SHORT_CUT', NULL, 'varchar(128)', 'String', 'shortCut', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (107, 17, 'PARENT_ID', NULL, 'bigint', 'Long', 'parentId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (108, 17, 'MENU_ORDER', NULL, 'int', 'Long', 'menuOrder', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (109, 17, 'ICON', NULL, 'varchar(128)', 'String', 'ICON', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (110, 18, 'USER_ID', NULL, 'int', 'Long', 'userId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (111, 18, 'ROLE_ID', NULL, 'int', 'Long', 'roleId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (112, 19, 'ID', '灯组id', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (113, 19, 'SIGNAL_ID', '信号机id 12+5_sn', 'char(17)', 'String', 'signalId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (114, 19, 'LAMPGROUP_NAME', '信号机路口名称+序号', 'varchar(255)', 'String', 'lampgroupName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (115, 19, 'LAMPGROUP_NO', '灯组序号', 'smallint', 'Long', 'lampgroupNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (116, 19, 'DIRECTION', '方向', 'varchar(32)', 'String', 'DIRECTION', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (117, 19, 'LAMPGROUP_TYPEID', '信号灯组类型ID', 'int', 'Long', 'lampgroupTypeid', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (118, 19, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (119, 20, 'LAMP_ID', '灯组id', 'int', 'Long', 'lampId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (120, 20, 'LANE_ID', '车道id', 'int', 'Long', 'laneId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (121, 21, 'ID', '相位id', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (122, 21, 'CROSS_ID', NULL, 'char(17)', 'String', 'crossId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (123, 21, 'PHASE_NO', '相位序号 1-64', 'smallint', 'Long', 'phaseNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (124, 21, 'PHASE_NAME', '相位名称', 'varchar(32)', 'String', 'phaseName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (125, 21, 'FEATURE', '相位特征：是否为关键相位 0/1', 'tinyint(1)', 'Integer', 'FEATURE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (126, 21, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (127, 21, 'PEDESTRIAN_CROSS', '行人绿灯-s    0-255', 'smallint', 'Long', 'pedestrianCross', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (128, 21, 'PEDESTRIAN_CLEAR', '行人清空-s    0-255', 'smallint', 'Long', 'pedestrianClear', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (129, 21, 'MIN_GREEN', '最小绿', 'smallint', 'Long', 'minGreen', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 9, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (130, 21, 'DELAY_GREEN', '延长绿', 'smallint', 'Long', 'delayGreen', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 10, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (131, 21, 'MAX_GREEN1', '最大绿1', 'smallint', 'Long', 'maxGreen1', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 11, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (132, 21, 'MAX_GREEN2', '最大绿2', 'smallint', 'Long', 'maxGreen2', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 12, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (133, 21, 'REGULAR_GREEN', '固定绿', 'smallint', 'Long', 'regularGreen', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 13, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (134, 21, 'FLASH_GREEN', '绿闪时间', 'smallint', 'Long', 'flashGreen', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 14, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (135, 21, 'ADDITIONAL', '扩展', 'smallint', 'Long', 'ADDITIONAL', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 15, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (136, 21, 'IS_FIXED', '是否固定相位', 'tinyint(1)', 'Integer', 'isFixed', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 16, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (137, 21, 'IS_TBD', '是否待定相位', 'tinyint(1)', 'Integer', 'isTbd', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 17, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (138, 21, 'IS_ELASTIC', '是否弹性相位', 'tinyint(1)', 'Integer', 'isElastic', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 18, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (139, 21, 'IS_PED', '是否行人相位', 'tinyint(1)', 'Integer', 'isPed', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 19, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (140, 21, 'IS_BIKE', '是否自行车相位', 'tinyint(1)', 'Integer', 'isBike', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 20, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (141, 21, 'IS_VEHICLE', '是否机动车相位', 'tinyint(1)', 'Integer', 'isVehicle', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 21, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (142, 21, 'STAGE_FOLLOW', '无检测器请求同阶段跟随（待定、弹性时可选）', 'tinyint(1)', 'Integer', 'stageFollow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 22, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (143, 21, 'FOLLOW_VEHICLE', '行人跟随机动车放行（待定、弹性、行人相位时可选）', 'tinyint(1)', 'Integer', 'followVehicle', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 23, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (144, 21, 'STAGE_SHOW', '待定相位，同阶段相位出现时，本相位是否出现', 'tinyint(1)', 'Integer', 'stageShow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 24, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (145, 21, 'ROAD_PED', '是否路段行人过街', 'tinyint(1)', 'Integer', 'roadPed', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 25, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (146, 21, 'IS_ENABLED', '此相位是否有效', 'tinyint(1)', 'Integer', 'isEnabled', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 26, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (147, 22, 'LAMPGROUP_ID', NULL, 'int', 'Long', 'lampgroupId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (148, 22, 'PHASE_ID', NULL, 'int', 'Long', 'phaseId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (149, 23, 'ID', '配时ID', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (150, 23, 'CROSS_ID', '路口ID全局唯一  12+5', 'char(17)', 'String', 'crossId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (151, 23, 'PLAN_NO', '方案序号', 'int', 'Long', 'planNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (152, 23, 'CYCLE_LEN', '周期', 'int', 'Long', 'cycleLen', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (153, 23, 'COORD_PHASE_NO', '协调相位号', 'int', 'Long', 'coordPhaseNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (154, 23, 'OFF_SET', '协调相位差', 'int', 'Long', 'offSet', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (155, 23, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (156, 24, 'ID', '计划id', 'bigint', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (157, 24, 'PLAN_NAME', '计划名称', 'varchar(32)', 'String', 'planName', '0', '0', '0', '1', '1', '1', '1', 'LIKE', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (158, 24, 'SIGNAL_ID', '信号机ID取值12位交通管理部门机构代码+5位数字', 'bigint', 'Long', 'signalId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (159, 24, 'PLAN_MONTH', '计划月份', 'int', 'Long', 'planMonth', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (160, 24, 'PLAN_WEEK', '计划周', 'int', 'Long', 'planWeek', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (161, 24, 'PLAN_DAY', '计划日', 'bigint', 'Long', 'planDay', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (162, 24, 'INTERVAL_ID', '时段id', 'bigint', 'Long', 'intervalId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (163, 24, 'SCHEDUL_NO', '调度计划号', 'int', 'Long', 'schedulNo', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (164, 25, 'ID', '阶段ID', 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (165, 25, 'CROSS_ID', '路口ID全局唯一 12+5', 'char(17)', 'String', 'crossId', '0', '0', '1', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (166, 25, 'STAGE_NAM', '阶段名称', 'varchar(32)', 'String', 'stageNam', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (167, 25, 'FEATURE', '特征', 'varchar(12)', 'String', 'FEATURE', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (168, 25, 'GREEN', '绿灯时间', 'int', 'Long', 'GREEN', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (169, 25, 'RED_YELLOW', '红黄时间', 'tinyint', 'Long', 'redYellow', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (170, 25, 'YELLOW', '黄灯时间', 'tinyint', 'Long', 'YELLOW', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 7, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (171, 25, 'ALL_RED', '全红时间', 'tinyint', 'Long', 'allRed', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 8, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (172, 25, 'UPDATE_TIME', NULL, 'datetime', 'Date', 'updateTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'datetime', '', 9, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (173, 26, 'STAGEPLAN_ID', '阶段配时方案ID', 'int', 'Long', 'stageplanId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (174, 26, 'STAGE_ID', '阶段ID', 'int', 'Long', 'stageId', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 2, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (175, 26, 'STAGE_SN', '阶段链中相对序号', 'smallint', 'Long', 'stageSn', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (176, 26, 'STAGE_TIME', '阶段绿灯长度s', 'smallint', 'Long', 'stageTime', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 4, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (177, 26, 'SHIELD_FLAG', '相位阶段屏蔽标志', 'tinyint(1)', 'Integer', 'shieldFlag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 5, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (178, 26, 'FORBID_FLAG', '相位阶段禁止标志', 'tinyint(1)', 'Integer', 'forbidFlag', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 6, 'admin', '2024-05-07 10:00:29', '', NULL);
INSERT INTO `gen_table_column` VALUES (179, 27, 'ID', NULL, 'int', 'Long', 'ID', '1', '0', '0', '1', NULL, NULL, NULL, 'EQ', 'input', '', 1, 'admin', '2024-05-13 14:04:45', '', NULL);
INSERT INTO `gen_table_column` VALUES (180, 27, 'ROLE_ID', NULL, 'int', 'Long', 'roleId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 2, 'admin', '2024-05-13 14:04:45', '', NULL);
INSERT INTO `gen_table_column` VALUES (181, 27, 'MENU_ID', NULL, 'int', 'Long', 'menuId', '0', '0', '0', '1', '1', '1', '1', 'EQ', 'input', '', 3, 'admin', '2024-05-13 14:04:45', '', NULL);

-- ----------------------------
-- Table structure for itc_stage_phase
-- ----------------------------
DROP TABLE IF EXISTS `itc_stage_phase`;
CREATE TABLE `itc_stage_phase`  (
  `STAGE_ID` int(0) NOT NULL COMMENT '阶段ID',
  `PHASE_ID` bigint(0) NOT NULL COMMENT '相位ID',
  `PHASE_ORDER` int(0) NULL DEFAULT NULL COMMENT '相位顺序',
  `DEFER_SY_TIME` tinyint(1) NULL DEFAULT NULL COMMENT '推迟启动秒数',
  `EARLY_END_TIME` tinyint(1) NULL DEFAULT NULL COMMENT '提早结束秒数',
  PRIMARY KEY (`STAGE_ID`, `PHASE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of itc_stage_phase
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '参数配置表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'true', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'true', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2024-05-07 09:19:49', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint(0) NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '合肥市', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:32:43');
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '蜀山区', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:32:52');
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '包河区', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:57:21');
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '电子产业园中队', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:33:11');
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '井岗大队', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:33:21');
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '若依', '15888888888', 'ry@qq.com', '0', '2', 'admin', '2024-05-07 09:19:48', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '若依', '15888888888', 'ry@qq.com', '0', '2', 'admin', '2024-05-07 09:19:48', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '若依', '15888888888', 'ry@qq.com', '0', '2', 'admin', '2024-05-07 09:19:48', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '海恒中队', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:57:31');
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '2', 'admin', '2024-05-07 09:19:48', '', NULL);
INSERT INTO `sys_dept` VALUES (200, 100, '0,100', '庐阳区', 3, '若依', NULL, NULL, '0', '0', 'admin', '2024-05-14 13:57:51', '', NULL);
INSERT INTO `sys_dept` VALUES (201, 100, '0,100', '瑶海区', 4, NULL, NULL, NULL, '0', '0', 'admin', '2024-05-14 13:58:00', '', NULL);
INSERT INTO `sys_dept` VALUES (202, 100, '0,100', '长丰县', 5, NULL, NULL, NULL, '0', '0', 'admin', '2024-05-14 13:58:10', '', NULL);
INSERT INTO `sys_dept` VALUES (203, 100, '0,100', '肥西县', 6, NULL, NULL, NULL, '0', '0', 'admin', '2024-05-14 13:58:18', '', NULL);
INSERT INTO `sys_dept` VALUES (204, 100, '0,100', '肥东县', 7, NULL, NULL, NULL, '0', '0', 'admin', '2024-05-14 13:58:25', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int(0) NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 106 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (100, 0, '正常', '1', 'xhj', NULL, 'default', 'N', '0', 'admin', '2024-05-13 16:58:54', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (101, 1, '故障', '2', 'xhj', NULL, 'default', 'N', '0', 'admin', '2024-05-13 16:59:07', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (102, 2, '离线', '3', 'xhj', NULL, 'default', 'N', '0', 'admin', '2024-05-13 16:59:19', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (103, 0, '红', '1', 'dz', NULL, 'default', 'N', '0', 'admin', '2024-05-13 17:00:00', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (104, 0, '绿', '2', 'dz', NULL, 'default', 'N', '0', 'admin', '2024-05-13 17:00:08', '', NULL, NULL);
INSERT INTO `sys_dict_data` VALUES (105, 0, '黄', '2', 'dz', NULL, 'default', 'N', '0', 'admin', '2024-05-13 17:00:24', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 102 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2024-05-07 09:19:49', '', NULL, '登录状态列表');
INSERT INTO `sys_dict_type` VALUES (100, '信号机状态', 'xhj', '0', 'admin', '2024-05-13 16:58:04', '', NULL, NULL);
INSERT INTO `sys_dict_type` VALUES (101, '灯组', 'dz', '0', 'admin', '2024-05-13 16:59:45', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_group_region
-- ----------------------------
DROP TABLE IF EXISTS `sys_group_region`;
CREATE TABLE `sys_group_region`  (
  `REGION_ID` char(12) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '区域ID全局唯一，6+3+3',
  `GROUP_ID` int(0) NOT NULL,
  PRIMARY KEY (`REGION_ID`, `GROUP_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_group_region
-- ----------------------------
INSERT INTO `sys_group_region` VALUES ('1', 1);
INSERT INTO `sys_group_region` VALUES ('10', 3);
INSERT INTO `sys_group_region` VALUES ('11', 3);
INSERT INTO `sys_group_region` VALUES ('2', 2);
INSERT INTO `sys_group_region` VALUES ('3', 2);
INSERT INTO `sys_group_region` VALUES ('4', 2);
INSERT INTO `sys_group_region` VALUES ('5', 2);
INSERT INTO `sys_group_region` VALUES ('7', 2);
INSERT INTO `sys_group_region` VALUES ('8', 2);
INSERT INTO `sys_group_region` VALUES ('9', 3);

-- ----------------------------
-- Table structure for sys_groups
-- ----------------------------
DROP TABLE IF EXISTS `sys_groups`;
CREATE TABLE `sys_groups`  (
  `ID` int(0) NOT NULL,
  `CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工作组编码',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工作组名称',
  `COMMENT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '工作组描述',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_groups
-- ----------------------------
INSERT INTO `sys_groups` VALUES (1, '1', '中心管理人员', '对应超级管理员');
INSERT INTO `sys_groups` VALUES (2, '2', '县区级管理人员', NULL);
INSERT INTO `sys_groups` VALUES (3, '3', '大队中队管理人员', NULL);

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '定时任务调度表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2024-05-07 09:19:49', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime(0) NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status`) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 168 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '系统访问记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 09:26:21');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 09:54:11');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 09:54:19');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:15:57');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:31:47');
INSERT INTO `sys_logininfor` VALUES (105, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '注册成功', '2024-05-07 10:53:02');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:53:56');
INSERT INTO `sys_logininfor` VALUES (107, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:54:10');
INSERT INTO `sys_logininfor` VALUES (108, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:55:55');
INSERT INTO `sys_logininfor` VALUES (109, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:55:59');
INSERT INTO `sys_logininfor` VALUES (110, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:56:27');
INSERT INTO `sys_logininfor` VALUES (111, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:56:35');
INSERT INTO `sys_logininfor` VALUES (112, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:56:43');
INSERT INTO `sys_logininfor` VALUES (113, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:56:47');
INSERT INTO `sys_logininfor` VALUES (114, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:58:18');
INSERT INTO `sys_logininfor` VALUES (115, 'ry', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:58:25');
INSERT INTO `sys_logininfor` VALUES (116, 'ry', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:58:30');
INSERT INTO `sys_logininfor` VALUES (117, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:58:35');
INSERT INTO `sys_logininfor` VALUES (118, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 10:58:46');
INSERT INTO `sys_logininfor` VALUES (119, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 10:58:54');
INSERT INTO `sys_logininfor` VALUES (120, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:01:59');
INSERT INTO `sys_logininfor` VALUES (121, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:02:07');
INSERT INTO `sys_logininfor` VALUES (122, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:06:33');
INSERT INTO `sys_logininfor` VALUES (123, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:06:40');
INSERT INTO `sys_logininfor` VALUES (124, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:12:03');
INSERT INTO `sys_logininfor` VALUES (125, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:12:12');
INSERT INTO `sys_logininfor` VALUES (126, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:12:54');
INSERT INTO `sys_logininfor` VALUES (127, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:13:03');
INSERT INTO `sys_logininfor` VALUES (128, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:19:49');
INSERT INTO `sys_logininfor` VALUES (129, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:19:53');
INSERT INTO `sys_logininfor` VALUES (130, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:33:45');
INSERT INTO `sys_logininfor` VALUES (131, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '1', '验证码错误', '2024-05-07 11:33:58');
INSERT INTO `sys_logininfor` VALUES (132, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:34:01');
INSERT INTO `sys_logininfor` VALUES (133, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:34:14');
INSERT INTO `sys_logininfor` VALUES (134, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:34:19');
INSERT INTO `sys_logininfor` VALUES (135, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:44:03');
INSERT INTO `sys_logininfor` VALUES (136, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:44:10');
INSERT INTO `sys_logininfor` VALUES (137, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:56:52');
INSERT INTO `sys_logininfor` VALUES (138, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 11:56:55');
INSERT INTO `sys_logininfor` VALUES (139, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 11:59:22');
INSERT INTO `sys_logininfor` VALUES (140, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '1', '验证码已失效', '2024-05-07 13:55:42');
INSERT INTO `sys_logininfor` VALUES (141, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 13:55:47');
INSERT INTO `sys_logininfor` VALUES (142, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:20:34');
INSERT INTO `sys_logininfor` VALUES (143, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:20:39');
INSERT INTO `sys_logininfor` VALUES (144, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:21:28');
INSERT INTO `sys_logininfor` VALUES (145, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:21:32');
INSERT INTO `sys_logininfor` VALUES (146, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:22:02');
INSERT INTO `sys_logininfor` VALUES (147, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:22:10');
INSERT INTO `sys_logininfor` VALUES (148, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:22:27');
INSERT INTO `sys_logininfor` VALUES (149, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:22:39');
INSERT INTO `sys_logininfor` VALUES (150, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:26:58');
INSERT INTO `sys_logininfor` VALUES (151, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:27:05');
INSERT INTO `sys_logininfor` VALUES (152, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:29:58');
INSERT INTO `sys_logininfor` VALUES (153, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:30:06');
INSERT INTO `sys_logininfor` VALUES (154, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:44:04');
INSERT INTO `sys_logininfor` VALUES (155, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:44:13');
INSERT INTO `sys_logininfor` VALUES (156, 'edwardLee', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-07 14:44:18');
INSERT INTO `sys_logininfor` VALUES (157, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 14:44:21');
INSERT INTO `sys_logininfor` VALUES (158, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-07 17:02:09');
INSERT INTO `sys_logininfor` VALUES (159, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-08 10:08:30');
INSERT INTO `sys_logininfor` VALUES (160, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-08 11:47:27');
INSERT INTO `sys_logininfor` VALUES (161, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '退出成功', '2024-05-08 11:50:02');
INSERT INTO `sys_logininfor` VALUES (162, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-08 11:50:08');
INSERT INTO `sys_logininfor` VALUES (163, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-08 13:36:57');
INSERT INTO `sys_logininfor` VALUES (164, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-13 14:04:21');
INSERT INTO `sys_logininfor` VALUES (165, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-13 16:56:54');
INSERT INTO `sys_logininfor` VALUES (166, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-13 18:15:04');
INSERT INTO `sys_logininfor` VALUES (167, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-14 09:40:51');
INSERT INTO `sys_logininfor` VALUES (168, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-14 10:32:30');
INSERT INTO `sys_logininfor` VALUES (169, 'admin', '127.0.0.1', '内网IP', 'Firefox 12', 'Windows 10', '0', '登录成功', '2024-05-14 13:32:16');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint(0) NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int(0) NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路由参数',
  `is_frame` int(0) NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int(0) NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2000 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '菜单权限表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2024-05-07 09:19:49', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2024-05-07 09:19:49', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 5, 'tool', NULL, '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2024-05-07 09:19:49', 'admin', '2024-05-14 10:44:54', '系统工具目录');
INSERT INTO `sys_menu` VALUES (4, '若依官网', 0, 6, 'http://ruoyi.vip', NULL, '', 0, 0, 'M', '0', '0', '', 'guide', 'admin', '2024-05-07 09:19:49', 'admin', '2024-05-14 10:47:59', '若依官网地址');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2024-05-07 09:19:49', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2024-05-07 09:19:49', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2024-05-07 09:19:49', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2024-05-07 09:19:49', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2024-05-07 09:19:49', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2024-05-07 09:19:49', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2024-05-07 09:19:49', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2024-05-07 09:19:49', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2024-05-07 09:19:49', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2024-05-07 09:19:49', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2024-05-07 09:19:49', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2024-05-07 09:19:49', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2024-05-07 09:19:49', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2024-05-07 09:19:49', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2024-05-07 09:19:49', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2024-05-07 09:19:49', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2024-05-07 09:19:49', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2024-05-07 09:19:49', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2024-05-07 09:19:49', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2024-05-07 09:19:49', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2024-05-07 09:19:49', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '设备管理', 0, 3, 'device', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'cascader', 'admin', '2024-05-14 10:44:38', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2001, '信号机管理', 2000, 1, 'signal', NULL, NULL, 1, 0, 'M', '0', '0', NULL, 'component', 'admin', '2024-05-14 10:46:08', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2002, '摄像头管理', 2000, 2, 'camera', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:47:22', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2003, '检测器管理', 2000, 3, 'detector', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:47:47', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2004, '信号设计', 0, 4, 'signalDesign', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:48:23', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2005, '相位设计', 2004, 1, 'phaseDesign', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:48:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2006, '相位组合配时', 2004, 2, 'phaseCombineDesign', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:49:01', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2007, '方案设计', 2004, 3, 'planDesign', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:49:17', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2008, '日计划', 2004, 4, 'dayPlan', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:49:31', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2009, '调度计划', 2004, 5, 'schedulePlan', NULL, NULL, 1, 0, 'M', '0', '0', NULL, '404', 'admin', '2024-05-14 10:49:49', '', NULL, '');

-- ----------------------------
-- Table structure for sys_menus
-- ----------------------------
DROP TABLE IF EXISTS `sys_menus`;
CREATE TABLE `sys_menus`  (
  `ID` int(0) NOT NULL,
  `MENU_NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `MENU_LINK` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `MENU_ACTION` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `SHORT_CUT` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `PARENT_ID` bigint(0) NULL DEFAULT NULL,
  `MENU_ORDER` int(0) NULL DEFAULT NULL,
  `ICON` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `PERMS` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `COMPONENT` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menus
-- ----------------------------
INSERT INTO `sys_menus` VALUES (1, '系统管理', 'system', NULL, 'M', 0, 1, 'system', NULL, NULL);
INSERT INTO `sys_menus` VALUES (2, '系统监控', 'monitor', NULL, 'M', 0, 2, 'monitor', NULL, NULL);
INSERT INTO `sys_menus` VALUES (3, '系统工具', 'tool', NULL, 'M', 0, 3, 'tool', NULL, NULL);
INSERT INTO `sys_menus` VALUES (4, '若依官网', 'http://ruoyi.vip', NULL, 'M', 0, 4, 'guide', NULL, NULL);
INSERT INTO `sys_menus` VALUES (100, '用户管理', 'user', '', 'C', 1, 1, 'user', 'system:user:list', 'system/user/index');
INSERT INTO `sys_menus` VALUES (101, '角色管理', 'role', '', 'C', 1, 2, 'peoples', 'system:role:list', 'system/role/index');
INSERT INTO `sys_menus` VALUES (102, '菜单管理', 'menu', NULL, 'C', 1, 3, 'tree-table', 'system:menu:list', 'system/menu/index');
INSERT INTO `sys_menus` VALUES (103, '部门管理', 'region', NULL, 'C', 1, 4, 'tree', 'system:region:list', 'system/region/index');
INSERT INTO `sys_menus` VALUES (104, '岗位管理', NULL, NULL, NULL, NULL, NULL, NULL, NULL, 'system/post/index');
INSERT INTO `sys_menus` VALUES (105, '字典管理', 'dict', NULL, 'C', 1, 6, 'dict', 'system:dict:list', 'system/dict/index');
INSERT INTO `sys_menus` VALUES (106, '参数设置', 'config', NULL, 'C', 1, 7, 'edit', 'system:config:list', 'system/config/index');
INSERT INTO `sys_menus` VALUES (107, '通知公告', 'notice', NULL, 'C', 1, 8, 'message', 'system:notice:list', 'system/notice/index');
INSERT INTO `sys_menus` VALUES (108, '日志管理', 'log', NULL, 'M', 1, 9, 'log', NULL, NULL);
INSERT INTO `sys_menus` VALUES (109, '在线用户', 'online', NULL, 'C', 2, 1, 'online', 'monitor:online:list', 'monitor/online/inde');
INSERT INTO `sys_menus` VALUES (110, '定时任务', 'job', NULL, 'C', 2, 2, 'job', 'monitor:job:list', 'monitor/job/index');
INSERT INTO `sys_menus` VALUES (111, '数据监控', 'druid', NULL, 'C', 2, 3, 'druid', 'monitor:druid:list', 'monitor/druid/index');
INSERT INTO `sys_menus` VALUES (112, '服务监控', 'server', NULL, 'C', 2, 4, 'server', 'monitor:server:list', 'monitor/server/index');
INSERT INTO `sys_menus` VALUES (113, '缓存监控', 'cache', NULL, 'C', 2, 5, 'redis', 'monitor:cache:list', 'monitor/cache/index');
INSERT INTO `sys_menus` VALUES (114, '缓存列表', 'cacheList', NULL, 'C', 2, 6, 'redis-list', 'monitor:cache:list', 'monitor/cache/list');
INSERT INTO `sys_menus` VALUES (115, '表单构建', 'build', NULL, 'C', 3, 1, 'build', 'tool:build:list', 'tool/build/index');
INSERT INTO `sys_menus` VALUES (116, '代码生成', 'gen', NULL, 'C', 3, 2, 'code', 'tool:gen:list', 'tool/gen/index');
INSERT INTO `sys_menus` VALUES (117, '系统接口', 'swagger', NULL, 'C', 3, 3, 'swagger', 'tool:swagger:list', 'tool/swagger/index');
INSERT INTO `sys_menus` VALUES (500, '操作日志', 'operlog', NULL, 'C', 108, 1, 'form', 'monitor:operlog:list', 'monitor/operlog/index');
INSERT INTO `sys_menus` VALUES (501, '登录日志', 'logininfor', NULL, 'C', 108, 2, 'logininfor', 'monitor:logininfor:list', 'monitor/logininfor/index');
INSERT INTO `sys_menus` VALUES (1000, '用户查询', NULL, NULL, 'F', 100, 1, '#', 'system:user:query', NULL);
INSERT INTO `sys_menus` VALUES (1001, '用户新增', NULL, NULL, 'F', 100, 2, '#', 'system:user:add', NULL);
INSERT INTO `sys_menus` VALUES (1002, '用户修改', NULL, NULL, 'F', 100, 3, '#', 'system:user:edit', NULL);
INSERT INTO `sys_menus` VALUES (1003, '用户删除', NULL, NULL, 'F', 100, 4, '#', 'system:user:remove', NULL);
INSERT INTO `sys_menus` VALUES (1004, '用户导出', NULL, NULL, 'F', 100, 5, '#', 'system:user:export', NULL);
INSERT INTO `sys_menus` VALUES (1005, '用户导入', NULL, NULL, 'F', 100, 6, '#', 'system:user:import', NULL);
INSERT INTO `sys_menus` VALUES (1006, '重置密码', NULL, NULL, 'F', 100, 7, '#', 'system:user:resetPwd', NULL);
INSERT INTO `sys_menus` VALUES (1007, '用户查询', NULL, NULL, 'F', 101, 1, '#', 'system:role:query', NULL);
INSERT INTO `sys_menus` VALUES (1008, '角色新增', NULL, NULL, 'F', 101, 2, '#', 'system:role:add', NULL);
INSERT INTO `sys_menus` VALUES (1009, '角色修改', NULL, NULL, 'F', 101, 3, '#', 'system:role:edit', NULL);
INSERT INTO `sys_menus` VALUES (1010, '角色删除', NULL, NULL, 'F', 101, 4, '#', 'system:role:remove', NULL);
INSERT INTO `sys_menus` VALUES (1011, '角色导出', NULL, NULL, 'F', 101, 5, '#', 'system:role:export', NULL);
INSERT INTO `sys_menus` VALUES (1012, '菜单查询', NULL, NULL, 'F', 102, 1, '#', 'system:menu:query', NULL);
INSERT INTO `sys_menus` VALUES (1013, '菜单新增', NULL, NULL, 'F', 102, 2, '#', 'system:menu:add', NULL);
INSERT INTO `sys_menus` VALUES (1014, '菜单修改', NULL, NULL, 'F', 102, 3, '#', 'system:menu:edit', NULL);
INSERT INTO `sys_menus` VALUES (1015, '菜单删除', NULL, NULL, 'F', 102, 4, '#', 'system:menu:remove', NULL);
INSERT INTO `sys_menus` VALUES (1016, '部门查询', NULL, NULL, 'F', 103, 1, '#', 'system:region:query', NULL);
INSERT INTO `sys_menus` VALUES (1017, '部门新增', NULL, NULL, 'F', 103, 2, '#', 'system:region:add', NULL);
INSERT INTO `sys_menus` VALUES (1018, '部门修改', NULL, NULL, 'F', 103, 3, '#', 'system:region:edit', NULL);
INSERT INTO `sys_menus` VALUES (1019, '部门删除', NULL, NULL, 'F', 103, 4, '#', 'system:region:remove', NULL);
INSERT INTO `sys_menus` VALUES (1020, '岗位查询', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `sys_menus` VALUES (1021, '岗位新增', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `sys_menus` VALUES (1022, '岗位修改', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `sys_menus` VALUES (1023, '岗位删除', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `sys_menus` VALUES (1024, '岗位导出', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `sys_menus` VALUES (1025, '字典查询', '#', NULL, 'F', 105, 1, '#', 'system:dict:query', NULL);
INSERT INTO `sys_menus` VALUES (1026, '字典新增', '#', NULL, 'F', 105, 2, '#', 'system:dict:add', NULL);
INSERT INTO `sys_menus` VALUES (1027, '字典修改', '#', NULL, 'F', 105, 3, '#', 'system:dict:edit', NULL);
INSERT INTO `sys_menus` VALUES (1028, '字典删除', '#', NULL, 'F', 105, 4, '#', 'system:dict:remove', NULL);
INSERT INTO `sys_menus` VALUES (1029, '字典导出', '#', NULL, 'F', 105, 5, '#', 'system:dict:export', NULL);
INSERT INTO `sys_menus` VALUES (1030, '参数查询', '#', NULL, 'F', 106, 1, '#', 'system:config:query', NULL);
INSERT INTO `sys_menus` VALUES (1031, '参数新增', '#', NULL, 'F', 106, 2, '#', 'system:config:add', NULL);
INSERT INTO `sys_menus` VALUES (1032, '参数修改', '#', NULL, 'F', 106, 3, '#', 'system:config:edit', NULL);
INSERT INTO `sys_menus` VALUES (1033, '参数删除', '#', NULL, 'F', 106, 4, '#', 'system:config:remove', NULL);
INSERT INTO `sys_menus` VALUES (1034, '参数导出', '#', NULL, 'F', 106, 5, '#', 'system:config:export', NULL);
INSERT INTO `sys_menus` VALUES (1035, '公告查询', '#', NULL, 'F', 107, 1, '#', 'system:notice:query', NULL);
INSERT INTO `sys_menus` VALUES (1036, '公告新增', '#', NULL, 'F', 107, 2, '#', 'system:notice:add', NULL);
INSERT INTO `sys_menus` VALUES (1037, '公告修改', '#', NULL, 'F', 107, 3, '#', 'system:notice:edit', NULL);
INSERT INTO `sys_menus` VALUES (1038, '公告删除', '#', NULL, 'F', 107, 4, '#', 'system:notice:remove', NULL);
INSERT INTO `sys_menus` VALUES (1039, '操作查询', '#', NULL, 'F', 500, 1, '#', 'monitor:operlog:query', NULL);
INSERT INTO `sys_menus` VALUES (1040, '操作删除', '#', NULL, 'F', 500, 2, '#', 'monitor:operlog:remove', NULL);
INSERT INTO `sys_menus` VALUES (1041, '日志导出', '#', NULL, 'F', 500, 3, '#', 'monitor:operlog:export', NULL);
INSERT INTO `sys_menus` VALUES (1042, '登录查询', '#', NULL, 'F', 501, 1, '#', 'monitor:logininfor:query', NULL);
INSERT INTO `sys_menus` VALUES (1043, '登录删除', '#', NULL, 'F', 501, 2, '#', 'monitor:logininfor:remove', NULL);
INSERT INTO `sys_menus` VALUES (1044, '日志导出', '#', NULL, 'F', 501, 3, '#', 'monitor:logininfor:export', NULL);
INSERT INTO `sys_menus` VALUES (1045, '账户解锁', '#', NULL, 'F', 501, 4, '#', 'monitor:logininfor:unlock', NULL);
INSERT INTO `sys_menus` VALUES (1046, '在线查询', '#', NULL, 'F', 109, 1, '#', 'monitor:online:query', NULL);
INSERT INTO `sys_menus` VALUES (1047, '批量强退', '#', NULL, 'F', 109, 2, '#', 'monitor:online:batchLogout', NULL);
INSERT INTO `sys_menus` VALUES (1048, '单条强退', '#', NULL, 'F', 109, 3, '#', 'monitor:online:forceLogout', NULL);
INSERT INTO `sys_menus` VALUES (1049, '任务查询', '#', NULL, 'F', 110, 1, '#', 'monitor:job:query', NULL);
INSERT INTO `sys_menus` VALUES (1050, '任务新增', '#', NULL, 'F', 110, 2, '#', 'monitor:job:add', NULL);
INSERT INTO `sys_menus` VALUES (1051, '任务修改', '#', NULL, 'F', 110, 3, '#', 'monitor:job:edit', NULL);
INSERT INTO `sys_menus` VALUES (1052, '任务删除', '#', NULL, 'F', 110, 4, '#', 'monitor:job:remove', NULL);
INSERT INTO `sys_menus` VALUES (1053, '状态修改', '#', NULL, 'F', 110, 5, '#', 'monitor:job:changeStatus', NULL);
INSERT INTO `sys_menus` VALUES (1054, '任务导出', '#', NULL, 'F', 110, 6, '#', 'monitor:job:export', NULL);
INSERT INTO `sys_menus` VALUES (1055, '生成查询', '#', NULL, 'F', 116, 1, '#', 'tool:gen:query', NULL);
INSERT INTO `sys_menus` VALUES (1056, '生成修改', '#', NULL, 'F', 116, 2, '#', 'tool:gen:edit', NULL);
INSERT INTO `sys_menus` VALUES (1057, '生成删除', '#', NULL, 'F', 116, 3, '#', 'tool:gen:remove', NULL);
INSERT INTO `sys_menus` VALUES (1058, '导入代码', '#', NULL, 'F', 116, 4, '#', 'tool:gen:import', NULL);
INSERT INTO `sys_menus` VALUES (1059, '预览代码', '#', NULL, 'F', 116, 5, '#', 'tool:gen:preview', NULL);
INSERT INTO `sys_menus` VALUES (1060, '生成代码', '#', NULL, 'F', 116, 6, '#', 'tool:gen:code', NULL);

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int(0) NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '通知公告表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2024-05-07 09:19:49', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2024-05-07 09:19:49', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int(0) NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int(0) NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int(0) NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime(0) NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint(0) NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type`) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status`) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 127 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '操作日志记录' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_user\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 09:55:10', 149);
INSERT INTO `sys_oper_log` VALUES (101, '代码生成', 3, 'com.ruoyi.generator.controller.GenController.remove()', 'DELETE', 1, 'admin', '研发部门', '/tool/gen/1', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 09:58:55', 50);
INSERT INTO `sys_oper_log` VALUES (102, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_users\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 09:59:05', 103);
INSERT INTO `sys_oper_log` VALUES (103, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_roles,sys_user_group,base_lampgroup_types,base_lanes,base_pedestrians,base_regions,ems_dets,ems_info,ems_ts_controler_types,ems_ts_controlers\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:00:01', 312);
INSERT INTO `sys_oper_log` VALUES (104, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_groups,sys_group_region,itc_stage_phase,base_crosses\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:00:13', 118);
INSERT INTO `sys_oper_log` VALUES (105, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_menus,sys_user_role,utc_lampgroups,utc_lane_lampgroup,utc_phase,utc_phase_lampgroup,utc_plan,utc_schedul_plan,utc_stage,utc_stage_plan\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:00:29', 287);
INSERT INTO `sys_oper_log` VALUES (106, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"sys_users\"}', NULL, 0, NULL, '2024-05-07 10:00:50', 86);
INSERT INTO `sys_oper_log` VALUES (107, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"sys_users,base_lampgroup_types,base_lanes,base_pedestrians,base_regions,ems_dets,ems_info,ems_ts_controler_types,ems_ts_controlers,sys_roles\"}', NULL, 0, NULL, '2024-05-07 10:01:20', 496);
INSERT INTO `sys_oper_log` VALUES (108, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"sys_user_group,base_crosses,itc_stage_phase,sys_group_region,sys_groups,sys_menus,sys_user_role,utc_lampgroups,utc_lane_lampgroup,utc_phase\"}', NULL, 0, NULL, '2024-05-07 10:02:03', 457);
INSERT INTO `sys_oper_log` VALUES (109, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"utc_phase_lampgroup,utc_plan,utc_schedul_plan,utc_stage,utc_stage_plan\"}', NULL, 0, NULL, '2024-05-07 10:02:29', 226);
INSERT INTO `sys_oper_log` VALUES (110, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"\",\"createTime\":\"2024-05-07 10:53:02\",\"delFlag\":\"0\",\"deptId\":103,\"email\":\"\",\"loginIp\":\"\",\"nickName\":\"edwardLee\",\"params\":{},\"phonenumber\":\"\",\"postIds\":[],\"roleIds\":[],\"roles\":[],\"sex\":\"0\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":100,\"userName\":\"edwardLee\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:53:47', 39);
INSERT INTO `sys_oper_log` VALUES (111, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"\",\"createTime\":\"2024-05-07 10:53:02\",\"delFlag\":\"0\",\"dept\":{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":103,\"deptName\":\"研发部门\",\"leader\":\"若依\",\"orderNum\":1,\"params\":{},\"parentId\":101,\"status\":\"0\"},\"deptId\":103,\"email\":\"\",\"loginDate\":\"2024-05-07 10:54:11\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"edwardLee\",\"params\":{},\"phonenumber\":\"\",\"postIds\":[2],\"roleIds\":[],\"roles\":[],\"sex\":\"0\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":100,\"userName\":\"edwardLee\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:56:24', 24);
INSERT INTO `sys_oper_log` VALUES (112, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"\",\"createTime\":\"2024-05-07 10:53:02\",\"delFlag\":\"0\",\"dept\":{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":103,\"deptName\":\"研发部门\",\"leader\":\"若依\",\"orderNum\":1,\"params\":{},\"parentId\":101,\"status\":\"0\"},\"deptId\":103,\"email\":\"\",\"loginDate\":\"2024-05-07 10:56:36\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"edwardLee\",\"params\":{},\"phonenumber\":\"\",\"postIds\":[1],\"roleIds\":[],\"roles\":[],\"sex\":\"0\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":100,\"userName\":\"edwardLee\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-07 10:58:43', 20);
INSERT INTO `sys_oper_log` VALUES (113, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.changeStatus()', 'PUT', 1, 'admin', '研发部门', '/system/user/changeStatus', '127.0.0.1', '内网IP', '{\"admin\":false,\"params\":{},\"status\":\"1\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2024-05-08 13:44:53', 24);
INSERT INTO `sys_oper_log` VALUES (114, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.changeStatus()', 'PUT', 1, 'admin', '研发部门', '/system/user/changeStatus', '127.0.0.1', '内网IP', '{\"admin\":false,\"params\":{},\"status\":\"1\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2024-05-08 13:44:54', 4);
INSERT INTO `sys_oper_log` VALUES (115, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.changeStatus()', 'PUT', 1, 'admin', '研发部门', '/system/user/changeStatus', '127.0.0.1', '内网IP', '{\"admin\":false,\"params\":{},\"status\":\"1\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2024-05-08 13:46:05', 4);
INSERT INTO `sys_oper_log` VALUES (116, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.changeStatus()', 'PUT', 1, 'admin', '研发部门', '/system/user/changeStatus', '127.0.0.1', '内网IP', '{\"admin\":false,\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作失败\",\"code\":500}', 0, NULL, '2024-05-08 13:49:16', 5);
INSERT INTO `sys_oper_log` VALUES (117, '代码生成', 6, 'com.ruoyi.generator.controller.GenController.importTableSave()', 'POST', 1, 'admin', '研发部门', '/tool/gen/importTable', '127.0.0.1', '内网IP', '{\"tables\":\"sys_roles_menus\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 14:04:45', 108);
INSERT INTO `sys_oper_log` VALUES (118, '代码生成', 8, 'com.ruoyi.generator.controller.GenController.batchGenCode()', 'GET', 1, 'admin', '研发部门', '/tool/gen/batchGenCode', '127.0.0.1', '内网IP', '{\"tables\":\"sys_roles_menus\"}', NULL, 0, NULL, '2024-05-13 14:04:57', 491);
INSERT INTO `sys_oper_log` VALUES (119, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"信号机状态\",\"dictType\":\"xhj\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 16:58:04', 25);
INSERT INTO `sys_oper_log` VALUES (120, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"正常\",\"dictSort\":0,\"dictType\":\"xhj\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 16:58:54', 34);
INSERT INTO `sys_oper_log` VALUES (121, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"故障\",\"dictSort\":1,\"dictType\":\"xhj\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 16:59:07', 16);
INSERT INTO `sys_oper_log` VALUES (122, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"离线\",\"dictSort\":2,\"dictType\":\"xhj\",\"dictValue\":\"3\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 16:59:19', 17);
INSERT INTO `sys_oper_log` VALUES (123, '字典类型', 1, 'com.ruoyi.web.controller.system.SysDictTypeController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/type', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"dictName\":\"灯组\",\"dictType\":\"dz\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 16:59:45', 18);
INSERT INTO `sys_oper_log` VALUES (124, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"红\",\"dictSort\":0,\"dictType\":\"dz\",\"dictValue\":\"1\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 17:00:00', 16);
INSERT INTO `sys_oper_log` VALUES (125, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"绿\",\"dictSort\":0,\"dictType\":\"dz\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 17:00:08', 16);
INSERT INTO `sys_oper_log` VALUES (126, '字典数据', 1, 'com.ruoyi.web.controller.system.SysDictDataController.add()', 'POST', 1, 'admin', '研发部门', '/system/dict/data', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"default\":false,\"dictLabel\":\"黄\",\"dictSort\":0,\"dictType\":\"dz\",\"dictValue\":\"2\",\"listClass\":\"default\",\"params\":{},\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-13 17:00:24', 16);
INSERT INTO `sys_oper_log` VALUES (127, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"设备管理\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"path\":\"device\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:44:38', 46);
INSERT INTO `sys_oper_log` VALUES (128, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-05-07 09:19:49\",\"icon\":\"tool\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":3,\"menuName\":\"系统工具\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"tool\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:44:54', 18);
INSERT INTO `sys_oper_log` VALUES (129, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"component\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"信号机管理\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":2000,\"path\":\"signal\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:46:08', 23);
INSERT INTO `sys_oper_log` VALUES (130, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"摄像头管理\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":2000,\"path\":\"camera\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:47:22', 26);
INSERT INTO `sys_oper_log` VALUES (131, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"检测器管理\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":2000,\"path\":\"detector\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:47:47', 16);
INSERT INTO `sys_oper_log` VALUES (132, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-05-07 09:19:49\",\"icon\":\"guide\",\"isCache\":\"0\",\"isFrame\":\"0\",\"menuId\":4,\"menuName\":\"若依官网\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":0,\"path\":\"http://ruoyi.vip\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:47:54', 16);
INSERT INTO `sys_oper_log` VALUES (133, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2024-05-07 09:19:49\",\"icon\":\"guide\",\"isCache\":\"0\",\"isFrame\":\"0\",\"menuId\":4,\"menuName\":\"若依官网\",\"menuType\":\"M\",\"orderNum\":6,\"params\":{},\"parentId\":0,\"path\":\"http://ruoyi.vip\",\"perms\":\"\",\"query\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:47:59', 15);
INSERT INTO `sys_oper_log` VALUES (134, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"信号设计\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":0,\"path\":\"signalDesign\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:48:23', 16);
INSERT INTO `sys_oper_log` VALUES (135, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"相位设计\",\"menuType\":\"M\",\"orderNum\":1,\"params\":{},\"parentId\":2004,\"path\":\"phaseDesign\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:48:39', 16);
INSERT INTO `sys_oper_log` VALUES (136, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"相位组合配时\",\"menuType\":\"M\",\"orderNum\":2,\"params\":{},\"parentId\":2004,\"path\":\"phaseCombineDesign\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:49:01', 15);
INSERT INTO `sys_oper_log` VALUES (137, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"方案设计\",\"menuType\":\"M\",\"orderNum\":3,\"params\":{},\"parentId\":2004,\"path\":\"planDesign\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:49:17', 17);
INSERT INTO `sys_oper_log` VALUES (138, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"日计划\",\"menuType\":\"M\",\"orderNum\":4,\"params\":{},\"parentId\":2004,\"path\":\"dayPlan\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:49:31', 15);
INSERT INTO `sys_oper_log` VALUES (139, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"icon\":\"404\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"调度计划\",\"menuType\":\"M\",\"orderNum\":5,\"params\":{},\"parentId\":2004,\"path\":\"schedulePlan\",\"status\":\"0\",\"visible\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:49:49', 17);
INSERT INTO `sys_oper_log` VALUES (140, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2024-05-07 09:19:48\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[1,100,1000,1001,1002,1003,1004,1005,1006,101,1007,1008,1009,1010,1011,102,1012,1013,1014,1015,103,1016,1017,1018,1019,104,1020,1021,1022,1023,1024,105,1025,1026,1027,1028,1029,106,1030,1031,1032,1033,1034,107,1035,1036,1037,1038,108,500,1039,1040,1041,501,1042,1043,1044,1045,2,109,1046,1047,1048,110,1049,1050,1051,1052,1053,1054,111,112,113,114,2000,2001,2002,2003,2004,2005,2006,2007,2008,2009,3,115,116,1055,1056,1057,1058,1059,1060,117,4],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 10:52:45', 98);
INSERT INTO `sys_oper_log` VALUES (141, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0\",\"children\":[],\"deptId\":100,\"deptName\":\"合肥市\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":0,\"params\":{},\"parentId\":0,\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:32:43', 33);
INSERT INTO `sys_oper_log` VALUES (142, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"deptId\":101,\"deptName\":\"蜀山区\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":1,\"params\":{},\"parentId\":100,\"parentName\":\"合肥市\",\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:32:52', 63);
INSERT INTO `sys_oper_log` VALUES (143, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":103,\"deptName\":\"电子产业园中队\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":1,\"params\":{},\"parentId\":101,\"parentName\":\"蜀山区\",\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:33:11', 36);
INSERT INTO `sys_oper_log` VALUES (144, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":104,\"deptName\":\"井岗大队\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":2,\"params\":{},\"parentId\":101,\"parentName\":\"蜀山区\",\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:33:21', 36);
INSERT INTO `sys_oper_log` VALUES (145, '部门管理', 3, 'com.ruoyi.web.controller.system.SysDeptController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dept/105', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"部门存在用户,不允许删除\",\"code\":601}', 0, NULL, '2024-05-14 13:33:24', 14);
INSERT INTO `sys_oper_log` VALUES (146, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"admin\",\"createTime\":\"2024-05-07 09:19:48\",\"delFlag\":\"0\",\"dept\":{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":105,\"deptName\":\"测试部门\",\"leader\":\"若依\",\"orderNum\":3,\"params\":{},\"parentId\":101,\"status\":\"0\"},\"deptId\":105,\"email\":\"ry@qq.com\",\"loginDate\":\"2024-05-07 10:58:26\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"若依\",\"params\":{},\"phonenumber\":\"15666666666\",\"postIds\":[2],\"remark\":\"测试员\",\"roleIds\":[2],\"roles\":[{\"admin\":false,\"dataScope\":\"2\",\"deptCheckStrictly\":false,\"flag\":false,\"menuCheckStrictly\":false,\"params\":{},\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\"}],\"sex\":\"1\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":2,\"userName\":\"ry\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:51:35', 52);
INSERT INTO `sys_oper_log` VALUES (147, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"avatar\":\"\",\"createBy\":\"admin\",\"createTime\":\"2024-05-07 09:19:48\",\"delFlag\":\"0\",\"dept\":{\"ancestors\":\"0,100,101\",\"children\":[],\"deptId\":105,\"deptName\":\"测试部门\",\"leader\":\"若依\",\"orderNum\":3,\"params\":{},\"parentId\":101,\"status\":\"0\"},\"deptId\":103,\"email\":\"ry@qq.com\",\"loginDate\":\"2024-05-07 10:58:26\",\"loginIp\":\"127.0.0.1\",\"nickName\":\"若依\",\"params\":{},\"phonenumber\":\"15666666666\",\"postIds\":[2],\"remark\":\"测试员\",\"roleIds\":[2],\"roles\":[{\"admin\":false,\"dataScope\":\"2\",\"deptCheckStrictly\":false,\"flag\":false,\"menuCheckStrictly\":false,\"params\":{},\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\"}],\"sex\":\"1\",\"status\":\"0\",\"updateBy\":\"admin\",\"userId\":2,\"userName\":\"ry\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:56:56', 46);
INSERT INTO `sys_oper_log` VALUES (148, '部门管理', 3, 'com.ruoyi.web.controller.system.SysDeptController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dept/105', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:10', 23);
INSERT INTO `sys_oper_log` VALUES (149, '部门管理', 3, 'com.ruoyi.web.controller.system.SysDeptController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dept/106', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:12', 26);
INSERT INTO `sys_oper_log` VALUES (150, '部门管理', 3, 'com.ruoyi.web.controller.system.SysDeptController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dept/107', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:13', 20);
INSERT INTO `sys_oper_log` VALUES (151, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"deptId\":102,\"deptName\":\"包河区\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":2,\"params\":{},\"parentId\":100,\"parentName\":\"合肥市\",\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:21', 49);
INSERT INTO `sys_oper_log` VALUES (152, '部门管理', 2, 'com.ruoyi.web.controller.system.SysDeptController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100,102\",\"children\":[],\"deptId\":108,\"deptName\":\"海恒中队\",\"email\":\"ry@qq.com\",\"leader\":\"若依\",\"orderNum\":1,\"params\":{},\"parentId\":102,\"parentName\":\"包河区\",\"phone\":\"15888888888\",\"status\":\"0\",\"updateBy\":\"admin\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:31', 38);
INSERT INTO `sys_oper_log` VALUES (153, '部门管理', 3, 'com.ruoyi.web.controller.system.SysDeptController.remove()', 'DELETE', 1, 'admin', '研发部门', '/system/dept/109', '127.0.0.1', '内网IP', '{}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:34', 55);
INSERT INTO `sys_oper_log` VALUES (154, '部门管理', 1, 'com.ruoyi.web.controller.system.SysDeptController.add()', 'POST', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"createBy\":\"admin\",\"deptName\":\"庐阳区\",\"leader\":\"若依\",\"orderNum\":3,\"params\":{},\"parentId\":100,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:57:51', 22);
INSERT INTO `sys_oper_log` VALUES (155, '部门管理', 1, 'com.ruoyi.web.controller.system.SysDeptController.add()', 'POST', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"createBy\":\"admin\",\"deptName\":\"瑶海区\",\"orderNum\":4,\"params\":{},\"parentId\":100,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:58:00', 23);
INSERT INTO `sys_oper_log` VALUES (156, '部门管理', 1, 'com.ruoyi.web.controller.system.SysDeptController.add()', 'POST', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"createBy\":\"admin\",\"deptName\":\"长丰县\",\"orderNum\":5,\"params\":{},\"parentId\":100,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:58:10', 21);
INSERT INTO `sys_oper_log` VALUES (157, '部门管理', 1, 'com.ruoyi.web.controller.system.SysDeptController.add()', 'POST', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"createBy\":\"admin\",\"deptName\":\"肥西县\",\"orderNum\":6,\"params\":{},\"parentId\":100,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:58:18', 20);
INSERT INTO `sys_oper_log` VALUES (158, '部门管理', 1, 'com.ruoyi.web.controller.system.SysDeptController.add()', 'POST', 1, 'admin', '研发部门', '/system/dept', '127.0.0.1', '内网IP', '{\"ancestors\":\"0,100\",\"children\":[],\"createBy\":\"admin\",\"deptName\":\"肥东县\",\"orderNum\":7,\"params\":{},\"parentId\":100,\"status\":\"0\"}', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2024-05-14 13:58:25', 21);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int(0) NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2024-05-07 09:19:48', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2024-05-07 09:19:48', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2024-05-07 09:19:48', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2024-05-07 09:19:48', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int(0) NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2024-05-07 09:19:48', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 10:52:45', '普通角色');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint(0) NOT NULL COMMENT '角色ID',
  `dept_id` bigint(0) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色和部门关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept` VALUES (2, 100);
INSERT INTO `sys_role_dept` VALUES (2, 101);
INSERT INTO `sys_role_dept` VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint(0) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(0) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 1);
INSERT INTO `sys_role_menu` VALUES (2, 2);
INSERT INTO `sys_role_menu` VALUES (2, 3);
INSERT INTO `sys_role_menu` VALUES (2, 4);
INSERT INTO `sys_role_menu` VALUES (2, 100);
INSERT INTO `sys_role_menu` VALUES (2, 101);
INSERT INTO `sys_role_menu` VALUES (2, 102);
INSERT INTO `sys_role_menu` VALUES (2, 103);
INSERT INTO `sys_role_menu` VALUES (2, 104);
INSERT INTO `sys_role_menu` VALUES (2, 105);
INSERT INTO `sys_role_menu` VALUES (2, 106);
INSERT INTO `sys_role_menu` VALUES (2, 107);
INSERT INTO `sys_role_menu` VALUES (2, 108);
INSERT INTO `sys_role_menu` VALUES (2, 109);
INSERT INTO `sys_role_menu` VALUES (2, 110);
INSERT INTO `sys_role_menu` VALUES (2, 111);
INSERT INTO `sys_role_menu` VALUES (2, 112);
INSERT INTO `sys_role_menu` VALUES (2, 113);
INSERT INTO `sys_role_menu` VALUES (2, 114);
INSERT INTO `sys_role_menu` VALUES (2, 115);
INSERT INTO `sys_role_menu` VALUES (2, 116);
INSERT INTO `sys_role_menu` VALUES (2, 117);
INSERT INTO `sys_role_menu` VALUES (2, 500);
INSERT INTO `sys_role_menu` VALUES (2, 501);
INSERT INTO `sys_role_menu` VALUES (2, 1000);
INSERT INTO `sys_role_menu` VALUES (2, 1001);
INSERT INTO `sys_role_menu` VALUES (2, 1002);
INSERT INTO `sys_role_menu` VALUES (2, 1003);
INSERT INTO `sys_role_menu` VALUES (2, 1004);
INSERT INTO `sys_role_menu` VALUES (2, 1005);
INSERT INTO `sys_role_menu` VALUES (2, 1006);
INSERT INTO `sys_role_menu` VALUES (2, 1007);
INSERT INTO `sys_role_menu` VALUES (2, 1008);
INSERT INTO `sys_role_menu` VALUES (2, 1009);
INSERT INTO `sys_role_menu` VALUES (2, 1010);
INSERT INTO `sys_role_menu` VALUES (2, 1011);
INSERT INTO `sys_role_menu` VALUES (2, 1012);
INSERT INTO `sys_role_menu` VALUES (2, 1013);
INSERT INTO `sys_role_menu` VALUES (2, 1014);
INSERT INTO `sys_role_menu` VALUES (2, 1015);
INSERT INTO `sys_role_menu` VALUES (2, 1016);
INSERT INTO `sys_role_menu` VALUES (2, 1017);
INSERT INTO `sys_role_menu` VALUES (2, 1018);
INSERT INTO `sys_role_menu` VALUES (2, 1019);
INSERT INTO `sys_role_menu` VALUES (2, 1020);
INSERT INTO `sys_role_menu` VALUES (2, 1021);
INSERT INTO `sys_role_menu` VALUES (2, 1022);
INSERT INTO `sys_role_menu` VALUES (2, 1023);
INSERT INTO `sys_role_menu` VALUES (2, 1024);
INSERT INTO `sys_role_menu` VALUES (2, 1025);
INSERT INTO `sys_role_menu` VALUES (2, 1026);
INSERT INTO `sys_role_menu` VALUES (2, 1027);
INSERT INTO `sys_role_menu` VALUES (2, 1028);
INSERT INTO `sys_role_menu` VALUES (2, 1029);
INSERT INTO `sys_role_menu` VALUES (2, 1030);
INSERT INTO `sys_role_menu` VALUES (2, 1031);
INSERT INTO `sys_role_menu` VALUES (2, 1032);
INSERT INTO `sys_role_menu` VALUES (2, 1033);
INSERT INTO `sys_role_menu` VALUES (2, 1034);
INSERT INTO `sys_role_menu` VALUES (2, 1035);
INSERT INTO `sys_role_menu` VALUES (2, 1036);
INSERT INTO `sys_role_menu` VALUES (2, 1037);
INSERT INTO `sys_role_menu` VALUES (2, 1038);
INSERT INTO `sys_role_menu` VALUES (2, 1039);
INSERT INTO `sys_role_menu` VALUES (2, 1040);
INSERT INTO `sys_role_menu` VALUES (2, 1041);
INSERT INTO `sys_role_menu` VALUES (2, 1042);
INSERT INTO `sys_role_menu` VALUES (2, 1043);
INSERT INTO `sys_role_menu` VALUES (2, 1044);
INSERT INTO `sys_role_menu` VALUES (2, 1045);
INSERT INTO `sys_role_menu` VALUES (2, 1046);
INSERT INTO `sys_role_menu` VALUES (2, 1047);
INSERT INTO `sys_role_menu` VALUES (2, 1048);
INSERT INTO `sys_role_menu` VALUES (2, 1049);
INSERT INTO `sys_role_menu` VALUES (2, 1050);
INSERT INTO `sys_role_menu` VALUES (2, 1051);
INSERT INTO `sys_role_menu` VALUES (2, 1052);
INSERT INTO `sys_role_menu` VALUES (2, 1053);
INSERT INTO `sys_role_menu` VALUES (2, 1054);
INSERT INTO `sys_role_menu` VALUES (2, 1055);
INSERT INTO `sys_role_menu` VALUES (2, 1056);
INSERT INTO `sys_role_menu` VALUES (2, 1057);
INSERT INTO `sys_role_menu` VALUES (2, 1058);
INSERT INTO `sys_role_menu` VALUES (2, 1059);
INSERT INTO `sys_role_menu` VALUES (2, 1060);
INSERT INTO `sys_role_menu` VALUES (2, 2000);
INSERT INTO `sys_role_menu` VALUES (2, 2001);
INSERT INTO `sys_role_menu` VALUES (2, 2002);
INSERT INTO `sys_role_menu` VALUES (2, 2003);
INSERT INTO `sys_role_menu` VALUES (2, 2004);
INSERT INTO `sys_role_menu` VALUES (2, 2005);
INSERT INTO `sys_role_menu` VALUES (2, 2006);
INSERT INTO `sys_role_menu` VALUES (2, 2007);
INSERT INTO `sys_role_menu` VALUES (2, 2008);
INSERT INTO `sys_role_menu` VALUES (2, 2009);

-- ----------------------------
-- Table structure for sys_roles
-- ----------------------------
DROP TABLE IF EXISTS `sys_roles`;
CREATE TABLE `sys_roles`  (
  `ID` int(0) NOT NULL,
  `CODE` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色编码',
  `NAME` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色名称',
  `COMMENT` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '角色描述',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_roles
-- ----------------------------

-- ----------------------------
-- Table structure for sys_roles_menus
-- ----------------------------
DROP TABLE IF EXISTS `sys_roles_menus`;
CREATE TABLE `sys_roles_menus`  (
  `ID` int(0) NOT NULL,
  `ROLE_ID` int(0) NULL DEFAULT NULL,
  `MENU_ID` int(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_roles_menus
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint(0) NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '帐号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  `create_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime(0) NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '若依', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-05-14 13:32:17', 'admin', '2024-05-07 09:19:48', '', '2024-05-14 13:32:16', '管理员');
INSERT INTO `sys_user` VALUES (2, 103, 'ry', '若依', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2024-05-07 10:58:26', 'admin', '2024-05-07 09:19:48', 'admin', '2024-05-14 13:56:56', '测试员');
INSERT INTO `sys_user` VALUES (100, 103, 'edwardLee', 'edwardLee', '00', '', '', '0', '', '$2a$10$qfzoMqZaT89ipkTiYIF5jeI0M3Cxk1gWGultiWsNK06BS6QWg7QOu', '0', '0', '127.0.0.1', '2024-05-07 14:44:13', '', '2024-05-07 10:53:02', 'admin', '2024-05-07 14:44:13', NULL);

-- ----------------------------
-- Table structure for sys_user_group
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_group`;
CREATE TABLE `sys_user_group`  (
  `USER_ID` int(0) NOT NULL,
  `GROUP_ID` int(0) NOT NULL,
  PRIMARY KEY (`USER_ID`, `GROUP_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_group
-- ----------------------------
INSERT INTO `sys_user_group` VALUES (1, 1);
INSERT INTO `sys_user_group` VALUES (2, 2);
INSERT INTO `sys_user_group` VALUES (3, 3);

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint(0) NOT NULL COMMENT '用户ID',
  `post_id` bigint(0) NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);
INSERT INTO `sys_user_post` VALUES (100, 1);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `USER_ID` int(0) NOT NULL,
  `ROLE_ID` int(0) NOT NULL,
  PRIMARY KEY (`USER_ID`, `ROLE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (100, 2);

-- ----------------------------
-- Table structure for sys_users
-- ----------------------------
DROP TABLE IF EXISTS `sys_users`;
CREATE TABLE `sys_users`  (
  `ID` int(0) NOT NULL,
  `LOGIN_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '登录名',
  `PASSWORD` varchar(100) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '密码',
  `NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `PHONE` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机号',
  `EMAIL` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `ENABLED` tinyint(1) NULL DEFAULT NULL COMMENT '有效',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL COMMENT '最后更新时间',
  `LOGIN_IP` varchar(128) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '最后登录ip',
  `LOGIN_DATE` datetime(0) NULL DEFAULT NULL COMMENT '最后登录时间',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_users
-- ----------------------------
INSERT INTO `sys_users` VALUES (1, 'admin', '$2a$10$qfzoMqZaT89ipkTiYIF5jeI0M3Cxk1gWGultiWsNK06BS6QWg7QOu', '总管理', '123456789', '111', 1, '2024-05-07 15:19:58', NULL, NULL);
INSERT INTO `sys_users` VALUES (2, 'edwardLee', '$2a$10$qfzoMqZaT89ipkTiYIF5jeI0M3Cxk1gWGultiWsNK06BS6QWg7QOu', '县区管理', '123456789', '11', 1, '2024-05-07 15:20:25', NULL, NULL);
INSERT INTO `sys_users` VALUES (3, 'test', '$2a$10$qfzoMqZaT89ipkTiYIF5jeI0M3Cxk1gWGultiWsNK06BS6QWg7QOu', '队级管理', '123', '1', 1, '2024-05-07 15:20:46', NULL, NULL);

-- ----------------------------
-- Table structure for sys_users_roles
-- ----------------------------
DROP TABLE IF EXISTS `sys_users_roles`;
CREATE TABLE `sys_users_roles`  (
  `USER_ID` int(0) NOT NULL COMMENT '用户ID',
  `ROLE_ID` int(0) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`USER_ID`, `ROLE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_users_roles
-- ----------------------------

-- ----------------------------
-- Table structure for utc_lampgroups
-- ----------------------------
DROP TABLE IF EXISTS `utc_lampgroups`;
CREATE TABLE `utc_lampgroups`  (
  `ID` int(0) NOT NULL COMMENT '灯组id',
  `SIGNAL_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机id 12+5_sn',
  `LAMPGROUP_NAME` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '信号机路口名称+序号',
  `LAMPGROUP_NO` smallint(0) NULL DEFAULT NULL COMMENT '灯组序号',
  `DIRECTION` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '方向',
  `LAMPGROUP_TYPEID` int(0) NULL DEFAULT NULL COMMENT '信号灯组类型ID',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_lampgroups
-- ----------------------------

-- ----------------------------
-- Table structure for utc_lane_lampgroup
-- ----------------------------
DROP TABLE IF EXISTS `utc_lane_lampgroup`;
CREATE TABLE `utc_lane_lampgroup`  (
  `LAMP_ID` int(0) NOT NULL COMMENT '灯组id',
  `LANE_ID` int(0) NOT NULL COMMENT '车道id',
  PRIMARY KEY (`LAMP_ID`, `LANE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_lane_lampgroup
-- ----------------------------

-- ----------------------------
-- Table structure for utc_phase
-- ----------------------------
DROP TABLE IF EXISTS `utc_phase`;
CREATE TABLE `utc_phase`  (
  `ID` int(0) NOT NULL COMMENT '相位id',
  `CROSS_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `PHASE_NO` smallint(0) NULL DEFAULT NULL COMMENT '相位序号 1-64',
  `PHASE_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '相位名称',
  `FEATURE` tinyint(1) NULL DEFAULT NULL COMMENT '相位特征：是否为关键相位 0/1',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  `PEDESTRIAN_CROSS` smallint(0) NULL DEFAULT NULL COMMENT '行人绿灯-s    0-255',
  `PEDESTRIAN_CLEAR` smallint(0) NULL DEFAULT NULL COMMENT '行人清空-s    0-255',
  `MIN_GREEN` smallint(0) NULL DEFAULT NULL COMMENT '最小绿',
  `DELAY_GREEN` smallint(0) NULL DEFAULT NULL COMMENT '延长绿',
  `MAX_GREEN1` smallint(0) NULL DEFAULT NULL COMMENT '最大绿1',
  `MAX_GREEN2` smallint(0) NULL DEFAULT NULL COMMENT '最大绿2',
  `REGULAR_GREEN` smallint(0) NULL DEFAULT NULL COMMENT '固定绿',
  `FLASH_GREEN` smallint(0) NULL DEFAULT NULL COMMENT '绿闪时间',
  `ADDITIONAL` smallint(0) NULL DEFAULT NULL COMMENT '扩展',
  `IS_FIXED` tinyint(1) NULL DEFAULT NULL COMMENT '是否固定相位',
  `IS_TBD` tinyint(1) NULL DEFAULT NULL COMMENT '是否待定相位',
  `IS_ELASTIC` tinyint(1) NULL DEFAULT NULL COMMENT '是否弹性相位',
  `IS_PED` tinyint(1) NULL DEFAULT NULL COMMENT '是否行人相位',
  `IS_BIKE` tinyint(1) NULL DEFAULT NULL COMMENT '是否自行车相位',
  `IS_VEHICLE` tinyint(1) NULL DEFAULT NULL COMMENT '是否机动车相位',
  `STAGE_FOLLOW` tinyint(1) NULL DEFAULT NULL COMMENT '无检测器请求同阶段跟随（待定、弹性时可选）',
  `FOLLOW_VEHICLE` tinyint(1) NULL DEFAULT NULL COMMENT '行人跟随机动车放行（待定、弹性、行人相位时可选）',
  `STAGE_SHOW` tinyint(1) NULL DEFAULT NULL COMMENT '待定相位，同阶段相位出现时，本相位是否出现',
  `ROAD_PED` tinyint(1) NULL DEFAULT NULL COMMENT '是否路段行人过街',
  `IS_ENABLED` tinyint(1) NULL DEFAULT NULL COMMENT '此相位是否有效',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_phase
-- ----------------------------

-- ----------------------------
-- Table structure for utc_phase_lampgroup
-- ----------------------------
DROP TABLE IF EXISTS `utc_phase_lampgroup`;
CREATE TABLE `utc_phase_lampgroup`  (
  `LAMPGROUP_ID` int(0) NOT NULL,
  `PHASE_ID` int(0) NOT NULL,
  PRIMARY KEY (`LAMPGROUP_ID`, `PHASE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_phase_lampgroup
-- ----------------------------

-- ----------------------------
-- Table structure for utc_plan
-- ----------------------------
DROP TABLE IF EXISTS `utc_plan`;
CREATE TABLE `utc_plan`  (
  `ID` int(0) NOT NULL COMMENT '配时ID',
  `CROSS_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '路口ID全局唯一  12+5',
  `PLAN_NO` int(0) NULL DEFAULT NULL COMMENT '方案序号',
  `CYCLE_LEN` int(0) NULL DEFAULT NULL COMMENT '周期',
  `COORD_PHASE_NO` int(0) NULL DEFAULT NULL COMMENT '协调相位号',
  `OFF_SET` int(0) NULL DEFAULT NULL COMMENT '协调相位差',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_plan
-- ----------------------------

-- ----------------------------
-- Table structure for utc_schedul_plan
-- ----------------------------
DROP TABLE IF EXISTS `utc_schedul_plan`;
CREATE TABLE `utc_schedul_plan`  (
  `ID` bigint(0) NOT NULL COMMENT '计划id',
  `PLAN_NAME` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '计划名称',
  `SIGNAL_ID` bigint(0) NULL DEFAULT NULL COMMENT '信号机ID取值12位交通管理部门机构代码+5位数字',
  `PLAN_MONTH` int(0) NULL DEFAULT NULL COMMENT '计划月份',
  `PLAN_WEEK` int(0) NULL DEFAULT NULL COMMENT '计划周',
  `PLAN_DAY` bigint(0) NULL DEFAULT NULL COMMENT '计划日',
  `INTERVAL_ID` bigint(0) NULL DEFAULT NULL COMMENT '时段id',
  `SCHEDUL_NO` int(0) NULL DEFAULT NULL COMMENT '调度计划号',
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_schedul_plan
-- ----------------------------

-- ----------------------------
-- Table structure for utc_stage
-- ----------------------------
DROP TABLE IF EXISTS `utc_stage`;
CREATE TABLE `utc_stage`  (
  `ID` int(0) NOT NULL COMMENT '阶段ID',
  `CROSS_ID` char(17) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '路口ID全局唯一 12+5',
  `STAGE_NAM` varchar(32) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '阶段名称',
  `FEATURE` varchar(12) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '特征',
  `GREEN` int(0) NULL DEFAULT NULL COMMENT '绿灯时间',
  `RED_YELLOW` tinyint(0) NULL DEFAULT NULL COMMENT '红黄时间',
  `YELLOW` tinyint(0) NULL DEFAULT NULL COMMENT '黄灯时间',
  `ALL_RED` tinyint(0) NULL DEFAULT NULL COMMENT '全红时间',
  `UPDATE_TIME` datetime(0) NULL DEFAULT NULL,
  PRIMARY KEY (`ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_stage
-- ----------------------------

-- ----------------------------
-- Table structure for utc_stage_plan
-- ----------------------------
DROP TABLE IF EXISTS `utc_stage_plan`;
CREATE TABLE `utc_stage_plan`  (
  `STAGEPLAN_ID` int(0) NOT NULL COMMENT '阶段配时方案ID',
  `STAGE_ID` int(0) NOT NULL COMMENT '阶段ID',
  `STAGE_SN` smallint(0) NULL DEFAULT NULL COMMENT '阶段链中相对序号',
  `STAGE_TIME` smallint(0) NULL DEFAULT NULL COMMENT '阶段绿灯长度s',
  `SHIELD_FLAG` tinyint(1) NULL DEFAULT NULL COMMENT '相位阶段屏蔽标志',
  `FORBID_FLAG` tinyint(1) NULL DEFAULT NULL COMMENT '相位阶段禁止标志',
  PRIMARY KEY (`STAGEPLAN_ID`, `STAGE_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of utc_stage_plan
-- ----------------------------

SET FOREIGN_KEY_CHECKS = 1;
