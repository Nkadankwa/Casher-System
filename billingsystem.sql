/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80037 (8.0.37)
 Source Host           : localhost:3306
 Source Schema         : billingsystem

 Target Server Type    : MySQL
 Target Server Version : 80037 (8.0.37)
 File Encoding         : 65001

 Date: 04/07/2024 08:59:35
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for db_casher
-- ----------------------------
DROP TABLE IF EXISTS `db_casher`;
CREATE TABLE `db_casher`  (
  `Casher_ID` int NOT NULL AUTO_INCREMENT,
  `Casher_Code` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Casher_Name` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Casher_PWD` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Casher_Status` int NOT NULL,
  `Casher_Type` int NOT NULL,
  `Casher_LastLoginDateTime` datetime NOT NULL,
  PRIMARY KEY (`Casher_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_casher
-- ----------------------------
INSERT INTO `db_casher` VALUES (1, '100001', 'Tom', '12345', 1, 0, '0001-01-01 00:00:00');
INSERT INTO `db_casher` VALUES (2, '100002', 'Tom123', '123', 0, 1, '0001-01-01 00:00:00');

-- ----------------------------
-- Table structure for db_cashmachineinfo
-- ----------------------------
DROP TABLE IF EXISTS `db_cashmachineinfo`;
CREATE TABLE `db_cashmachineinfo`  (
  `CashMachineInfo_ID` int NOT NULL AUTO_INCREMENT,
  `CashMachineInfo_Code` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `CashMachineInfo_Status` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`CashMachineInfo_ID`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_cashmachineinfo
-- ----------------------------

-- ----------------------------
-- Table structure for db_discountpriceinfo
-- ----------------------------
DROP TABLE IF EXISTS `db_discountpriceinfo`;
CREATE TABLE `db_discountpriceinfo`  (
  `DiscountPrice_ID` int NOT NULL AUTO_INCREMENT,
  `Product_ID` int NOT NULL,
  `DiscountPrice_Type` int NULL DEFAULT NULL,
  `DiscountPrice_Price` decimal(10, 2) NOT NULL,
  `DiscountPrice_Percent` int NOT NULL,
  `DiscountPrice_StartDate` datetime NULL DEFAULT NULL,
  `DiscountPrice_EndDate` datetime NULL DEFAULT NULL,
  `DiscountPrice_State` int NOT NULL,
  `Casher_ID` int NOT NULL,
  PRIMARY KEY (`DiscountPrice_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_discountpriceinfo
-- ----------------------------
INSERT INTO `db_discountpriceinfo` VALUES (1, 1, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0);
INSERT INTO `db_discountpriceinfo` VALUES (2, 2, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1);
INSERT INTO `db_discountpriceinfo` VALUES (3, 3, 0, 0.00, 60, '2022-05-01 00:00:00', '2022-05-29 00:00:00', 0, 0);
INSERT INTO `db_discountpriceinfo` VALUES (4, 1, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0);
INSERT INTO `db_discountpriceinfo` VALUES (5, 2, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1);
INSERT INTO `db_discountpriceinfo` VALUES (6, 1, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0);
INSERT INTO `db_discountpriceinfo` VALUES (7, 2, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1);
INSERT INTO `db_discountpriceinfo` VALUES (8, 1, 0, 0.00, 80, '2022-04-01 00:00:00', '2023-05-05 00:00:00', 1, 0);
INSERT INTO `db_discountpriceinfo` VALUES (9, 2, 1, 0.40, 0, '2022-04-01 00:00:00', '2023-05-01 00:00:00', 1, 1);
INSERT INTO `db_discountpriceinfo` VALUES (10, 2, 0, 0.30, 80, '2023-08-01 00:00:00', '2023-08-20 00:00:00', 0, 0);

-- ----------------------------
-- Table structure for db_productinfo
-- ----------------------------
DROP TABLE IF EXISTS `db_productinfo`;
CREATE TABLE `db_productinfo`  (
  `Product_ID` int NOT NULL AUTO_INCREMENT,
  `Product_Code` varchar(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Product_Name` varchar(128) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Product_Unit` varchar(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Product_Amount` decimal(10, 2) NOT NULL,
  `Product_NormalPrice` decimal(10, 2) NOT NULL,
  `Product_Status` int NOT NULL,
  `CasherID` int NOT NULL,
  PRIMARY KEY (`Product_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 34 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_productinfo
-- ----------------------------
INSERT INTO `db_productinfo` VALUES (1, '10000001', '黄瓜', '千克', 23.40, 5.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (2, '10000002', '西瓜', '千克', 23.40, 3.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (3, '10000003', '冬瓜', '千克', 23.40, 33.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (4, '10000004', '南瓜', '千克', 23.40, 2.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (5, '10000005', '葡萄', '千克', 23.40, 54.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (6, '10000006', '手机', '个', 23.40, 3.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (7, '10000007', '笔', '支', 300.00, 14.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (8, '10000008', 'jelly ', 'piece', 600.00, 23.00, 0, 1);
INSERT INTO `db_productinfo` VALUES (29, '10000007', '笔', '支', 23.40, 14.20, 0, 1);
INSERT INTO `db_productinfo` VALUES (30, '10000009', 'CHERRY', 'KG', 100.00, 200.00, 0, 7);
INSERT INTO `db_productinfo` VALUES (32, '10000010', '11', '55', 100.00, 53.00, 0, 1);
INSERT INTO `db_productinfo` VALUES (33, '10000012', '1', '1', 100.00, 1.00, 0, 1);

-- ----------------------------
-- Table structure for db_saledetailinfo
-- ----------------------------
DROP TABLE IF EXISTS `db_saledetailinfo`;
CREATE TABLE `db_saledetailinfo`  (
  `SaleDetailInfo_ID` int NOT NULL AUTO_INCREMENT,
  `SaleInfo_Code` varchar(30) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  `Product_ID` int NOT NULL,
  `DiscountPriceInfo_ID` int NULL DEFAULT NULL,
  `Amount` decimal(10, 2) NOT NULL,
  `NormalPayment` decimal(10, 2) NOT NULL,
  `DiscountPayment` decimal(10, 2) NOT NULL,
  `FinalPayment` decimal(10, 2) NOT NULL,
  `NormalUnitPrice` decimal(10, 2) NOT NULL,
  `DiscountUnitPrice` decimal(10, 2) NOT NULL,
  PRIMARY KEY (`SaleDetailInfo_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_saledetailinfo
-- ----------------------------
INSERT INTO `db_saledetailinfo` VALUES (1, '20225130011000010', 1, 1, 1.00, 5.20, 4.16, 4.16, 5.20, 4.16);
INSERT INTO `db_saledetailinfo` VALUES (2, '20225250011000010', 1, 1, 1.60, 8.32, 6.66, 6.66, 5.20, 4.16);
INSERT INTO `db_saledetailinfo` VALUES (3, '20225250011000010', 2, 2, 1.60, 5.12, 0.64, 0.64, 3.20, 0.40);
INSERT INTO `db_saledetailinfo` VALUES (4, '20225300011000010', 1, 1, 5.00, 26.00, 20.80, 20.80, 5.20, 4.16);
INSERT INTO `db_saledetailinfo` VALUES (5, '20225300011000011', 2, 2, 1.00, 3.20, 0.40, 0.40, 3.20, 0.40);
INSERT INTO `db_saledetailinfo` VALUES (6, '20226270011000010', 1, 1, 2.30, 11.96, 9.57, 9.57, 5.20, 4.16);
INSERT INTO `db_saledetailinfo` VALUES (7, '20226270011000010', 3, -1, 10.00, 332.00, 0.00, 332.00, 33.20, 0.00);
INSERT INTO `db_saledetailinfo` VALUES (8, '20226270011000010', 5, -1, 2.60, 140.92, 0.00, 140.92, 54.20, 0.00);
INSERT INTO `db_saledetailinfo` VALUES (9, '2023650011000010', 1, -1, 1.00, 5.20, 0.00, 5.20, 5.20, 0.00);
INSERT INTO `db_saledetailinfo` VALUES (10, '2023720011000010', 1, -1, 25.00, 130.00, 0.00, 130.00, 5.20, 0.00);
INSERT INTO `db_saledetailinfo` VALUES (11, '2023720011000010', 2, -1, 10.00, 32.00, 0.00, 32.00, 3.20, 0.00);

-- ----------------------------
-- Table structure for db_saleinfo
-- ----------------------------
DROP TABLE IF EXISTS `db_saleinfo`;
CREATE TABLE `db_saleinfo`  (
  `SaleInfo_ID` int NOT NULL AUTO_INCREMENT,
  `Casher_ID` int NOT NULL,
  `SaleInfo_Code` varchar(20) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NOT NULL,
  `SaleInfo_TotalNormalPayment` decimal(10, 2) NOT NULL,
  `SaleInfo_TotalPayment` decimal(10, 2) NOT NULL,
  `SaleInfo_DisountTotal` decimal(10, 2) NOT NULL,
  `SaleInfo_ClientPay` decimal(10, 2) NOT NULL,
  `SaleInfo_Charge` decimal(10, 2) NOT NULL,
  `SaleInfo_PayType` int NOT NULL,
  `SaleInfo_Date` datetime NOT NULL,
  `SaleInfo_State` varchar(8) CHARACTER SET utf8mb3 COLLATE utf8mb3_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`SaleInfo_ID`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb3 COLLATE = utf8mb3_general_ci ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of db_saleinfo
-- ----------------------------
INSERT INTO `db_saleinfo` VALUES (3, 1, '20225300011000010', 26.00, 20.80, 5.20, 21.00, 0.20, 1, '2022-05-30 09:26:32', '已支付');
INSERT INTO `db_saleinfo` VALUES (4, 1, '20225300011000011', 3.20, 0.40, 2.80, 5.00, 4.60, 1, '2022-05-30 09:28:23', '已支付');
INSERT INTO `db_saleinfo` VALUES (5, 1, '20226270011000010', 484.88, 482.49, 2.39, 500.00, 17.51, 1, '2022-06-27 10:15:17', '已支付');
INSERT INTO `db_saleinfo` VALUES (6, 3, '2023650011000010', 5.20, 5.20, 0.00, 52.00, 46.80, 1, '2023-06-05 09:19:13', '已支付');
INSERT INTO `db_saleinfo` VALUES (7, 7, '2023720011000010', 162.00, 162.00, 0.00, 200.00, 38.00, 1, '2023-07-02 10:18:35', '已支付');

SET FOREIGN_KEY_CHECKS = 1;
