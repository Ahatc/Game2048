/*
 Navicat Premium Dump SQL

 Source Server         : CentOS_mysql
 Source Server Type    : MySQL
 Source Server Version : 80040 (8.0.40)
 Source Host           : 159.75.98.228:3306
 Source Schema         : game2048

 Target Server Type    : MySQL
 Target Server Version : 80040 (8.0.40)
 File Encoding         : 65001

 Date: 05/08/2025 16:41:55
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for game_record
-- ----------------------------
DROP TABLE IF EXISTS `game_record`;
CREATE TABLE `game_record`  (
  `record_id` int NOT NULL AUTO_INCREMENT COMMENT '记录id',
  `user_id` int NULL DEFAULT NULL COMMENT '用户id 外键',
  `grid_size` double NULL DEFAULT 4 COMMENT '地图大小 默认4',
  `score` int NULL DEFAULT 0 COMMENT '当前分数',
  `is_over` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'true' COMMENT '是否胜利',
  `grid_state` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '游戏状态',
  `game_mode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '普通模式',
  `game_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '游戏时间',
  PRIMARY KEY (`record_id`) USING BTREE,
  INDEX `user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 152 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of game_record
-- ----------------------------
INSERT INTO `game_record` VALUES (145, 25, 4, 32, 'false', '[[0,2,0,0],[0,0,8,4],[0,0,4,8],[0,0,2,4]]', '普通模式', '2025-08-05 16:07:43');
INSERT INTO `game_record` VALUES (146, 25, 4, 72, 'false', '[[0,2,0,0],[0,0,0,4],[0,0,0,16],[0,0,8,4]]', '计时模式', '2025-08-05 16:07:56');
INSERT INTO `game_record` VALUES (147, 25, 4, 132, 'false', '[[4,2,4,2],[0,0,32,2],[0,0,2,4],[0,2,0,4]]', '普通模式', '2025-08-05 16:33:53');
INSERT INTO `game_record` VALUES (148, 26, 4, 332, 'false', '[[0,0,2,0],[2,4,8,8],[0,32,2,32],[2,4,16,8]]', '普通模式', '2025-08-05 16:37:44');
INSERT INTO `game_record` VALUES (149, 27, 4, 196, 'false', '[[2,2,0,0],[8,0,0,0],[16,2,0,0],[4,32,4,0]]', '普通模式', '2025-08-05 16:38:23');
INSERT INTO `game_record` VALUES (150, 27, 4, 68, 'false', '[[2,8,2,4],[4,2,16,2],[0,0,0,0],[0,2,0,2]]', '普通模式', '2025-08-05 16:38:50');
INSERT INTO `game_record` VALUES (151, 28, 4, 360, 'false', '[[2,0,0,0],[0,0,0,2],[0,0,16,64],[2,4,2,8]]', '普通模式', '2025-08-05 16:40:06');

-- ----------------------------
-- Table structure for ranking
-- ----------------------------
DROP TABLE IF EXISTS `ranking`;
CREATE TABLE `ranking`  (
  `user_id` int NULL DEFAULT NULL COMMENT '外键',
  `ranking_id` int NOT NULL AUTO_INCREMENT COMMENT '内键',
  `max_score` int NULL DEFAULT 0,
  `grid_size` double NULL DEFAULT 4 COMMENT '地图大小 默认4',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `game_mode` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '普通模式',
  PRIMARY KEY (`ranking_id`) USING BTREE,
  INDEX `use_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 33 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ranking
-- ----------------------------
INSERT INTO `ranking` VALUES (25, 29, 132, 4, '2025-08-05 16:33:46', '限时模式');
INSERT INTO `ranking` VALUES (26, 30, 332, 4, '2025-08-05 16:37:42', '限时模式');
INSERT INTO `ranking` VALUES (27, 31, 196, 4, '2025-08-05 16:38:21', '限时模式');
INSERT INTO `ranking` VALUES (28, 32, 360, 4, '2025-08-05 16:40:04', '限时模式');

-- ----------------------------
-- Table structure for users
-- ----------------------------
DROP TABLE IF EXISTS `users`;
CREATE TABLE `users`  (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `account` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL,
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of users
-- ----------------------------
INSERT INTO `users` VALUES (25, 'text', 'text', '2025-08-05 16:07:27');
INSERT INTO `users` VALUES (26, 'text2', 'text2', '2025-08-05 16:37:21');
INSERT INTO `users` VALUES (27, 'text3', 'text3', '2025-08-05 16:38:06');
INSERT INTO `users` VALUES (28, 'text4', 'text4', '2025-08-05 16:39:38');

SET FOREIGN_KEY_CHECKS = 1;
