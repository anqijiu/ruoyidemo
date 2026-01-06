-- ----------------------------
-- 商品分类表
-- ----------------------------
DROP TABLE IF EXISTS `biz_category`;

CREATE TABLE `biz_category` (
    `category_id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `category_name` varchar(100) NOT NULL COMMENT '分类名称',
    `parent_id` bigint DEFAULT 0 COMMENT '父分类ID',
    `order_num` int DEFAULT 0 COMMENT '显示顺序',
    `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1停用）',
    `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    `remark` varchar(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`category_id`)
) ENGINE = InnoDB AUTO_INCREMENT = 1 COMMENT = '商品分类表';

-- ----------------------------
-- 商品表
-- ----------------------------
DROP TABLE IF EXISTS `biz_product`;

CREATE TABLE `biz_product` (
    `product_id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品ID',
    `product_name` varchar(200) NOT NULL COMMENT '商品名称',
    `category_id` bigint DEFAULT NULL COMMENT '分类ID',
    `product_code` varchar(50) DEFAULT NULL COMMENT '商品编码',
    `price` decimal(10, 2) DEFAULT 0.00 COMMENT '销售价格',
    `cost_price` decimal(10, 2) DEFAULT 0.00 COMMENT '成本价格',
    `stock` int DEFAULT 0 COMMENT '库存数量',
    `unit` varchar(20) DEFAULT NULL COMMENT '计量单位',
    `image` varchar(500) DEFAULT NULL COMMENT '商品图片',
    `description` text COMMENT '商品描述',
    `status` char(1) DEFAULT '0' COMMENT '状态（0正常 1下架）',
    `del_flag` char(1) DEFAULT '0' COMMENT '删除标志（0存在 2删除）',
    `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
    `create_time` datetime DEFAULT NULL COMMENT '创建时间',
    `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
    `update_time` datetime DEFAULT NULL COMMENT '更新时间',
    `remark` varchar(500) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`product_id`),
    KEY `idx_category_id` (`category_id`)
) ENGINE = InnoDB AUTO_INCREMENT = 1 COMMENT = '商品表';

-- ----------------------------
-- 初始化分类数据
-- ----------------------------
INSERT INTO
    `biz_category`
VALUES (
        1,
        '电子产品',
        0,
        1,
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '电子类商品'
    );

INSERT INTO
    `biz_category`
VALUES (
        2,
        '服装鞋帽',
        0,
        2,
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '服装类商品'
    );

INSERT INTO
    `biz_category`
VALUES (
        3,
        '食品饮料',
        0,
        3,
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '食品饮料类商品'
    );

INSERT INTO
    `biz_category`
VALUES (
        4,
        '手机',
        1,
        1,
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '手机及配件'
    );

INSERT INTO
    `biz_category`
VALUES (
        5,
        '电脑',
        1,
        2,
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '电脑及配件'
    );

-- ----------------------------
-- 初始化商品数据
-- ----------------------------
INSERT INTO
    `biz_product`
VALUES (
        1,
        'iPhone 15 Pro',
        4,
        'IP15PRO001',
        7999.00,
        6500.00,
        100,
        '台',
        NULL,
        'Apple iPhone 15 Pro 256GB',
        '0',
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '热销商品'
    );

INSERT INTO
    `biz_product`
VALUES (
        2,
        'MacBook Pro 14',
        5,
        'MBP14001',
        14999.00,
        12000.00,
        50,
        '台',
        NULL,
        'Apple MacBook Pro 14英寸 M3芯片',
        '0',
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '高端笔记本'
    );

INSERT INTO
    `biz_product`
VALUES (
        3,
        '华为 Mate 60 Pro',
        4,
        'HW60PRO001',
        6999.00,
        5500.00,
        80,
        '台',
        NULL,
        '华为 Mate 60 Pro 512GB',
        '0',
        '0',
        'admin',
        NOW(),
        '',
        NULL,
        '国产旗舰'
    );

-- ----------------------------
-- 菜单 SQL
-- ----------------------------
-- 商品管理目录
INSERT INTO
    sys_menu
VALUES (
        2000,
        '商品管理',
        0,
        4,
        'business',
        NULL,
        NULL,
        '',
        1,
        0,
        'M',
        '0',
        '0',
        '',
        'shopping',
        'admin',
        NOW(),
        '',
        NULL,
        '商品管理目录'
    );

-- 商品列表菜单
INSERT INTO
    sys_menu
VALUES (
        2001,
        '商品列表',
        2000,
        1,
        'product',
        'business/product/index',
        NULL,
        '',
        1,
        0,
        'C',
        '0',
        '0',
        'business:product:list',
        'goods',
        'admin',
        NOW(),
        '',
        NULL,
        '商品列表菜单'
    );

-- 商品按钮权限
INSERT INTO
    sys_menu
VALUES (
        2002,
        '商品查询',
        2001,
        1,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:product:query',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2003,
        '商品新增',
        2001,
        2,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:product:add',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2004,
        '商品修改',
        2001,
        3,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:product:edit',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2005,
        '商品删除',
        2001,
        4,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:product:remove',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2006,
        '商品导出',
        2001,
        5,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:product:export',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

-- 分类管理菜单
INSERT INTO
    sys_menu
VALUES (
        2010,
        '分类管理',
        2000,
        2,
        'category',
        'business/category/index',
        NULL,
        '',
        1,
        0,
        'C',
        '0',
        '0',
        'business:category:list',
        'tree',
        'admin',
        NOW(),
        '',
        NULL,
        '分类管理菜单'
    );

INSERT INTO
    sys_menu
VALUES (
        2011,
        '分类查询',
        2010,
        1,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:category:query',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2012,
        '分类新增',
        2010,
        2,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:category:add',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2013,
        '分类修改',
        2010,
        3,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:category:edit',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );

INSERT INTO
    sys_menu
VALUES (
        2014,
        '分类删除',
        2010,
        4,
        '',
        NULL,
        NULL,
        '',
        1,
        0,
        'F',
        '0',
        '0',
        'business:category:remove',
        '#',
        'admin',
        NOW(),
        '',
        NULL,
        ''
    );