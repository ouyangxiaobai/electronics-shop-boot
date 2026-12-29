CREATE TABLE `address`  (
  `a_id` int(11) NOT NULL AUTO_INCREMENT,
  `u_address_detail` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `u_address_province` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `u_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `u_phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `u_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`a_id`) USING BTREE,
  INDEX `FK7w09f40eg4aavkb5vi18l4h1r`(`u_id`) USING BTREE,
  CONSTRAINT `FK7w09f40eg4aavkb5vi18l4h1r` FOREIGN KEY (`u_id`) REFERENCES `user` (`u_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `collect`  (
  `c_id` int(11) NOT NULL AUTO_INCREMENT,
  `p_id` int(11) NULL DEFAULT NULL,
  `u_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`c_id`) USING BTREE,
  INDEX `FK2f2misj0ovrdm6uqlm2oj137w`(`p_id`) USING BTREE,
  INDEX `FK1dd53l0xe5nlhkli7hswtc7ur`(`u_id`) USING BTREE,
  CONSTRAINT `FK1dd53l0xe5nlhkli7hswtc7ur` FOREIGN KEY (`u_id`) REFERENCES `user` (`u_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FK2f2misj0ovrdm6uqlm2oj137w` FOREIGN KEY (`p_id`) REFERENCES `phone` (`p_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `evaluate`  (
  `e_id` int(11) NOT NULL AUTO_INCREMENT,
  `e_content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `e_time` datetime NULL DEFAULT NULL,
  `o_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`e_id`) USING BTREE,
  INDEX `FK18pxd7y42x0926w972gp59teh`(`o_id`) USING BTREE,
  CONSTRAINT `FK18pxd7y42x0926w972gp59teh` FOREIGN KEY (`o_id`) REFERENCES `indent` (`o_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `expressage`  (
  `e_id` int(11) NOT NULL AUTO_INCREMENT,
  `e_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`e_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `indent`  (
  `o_id` int(11) NOT NULL AUTO_INCREMENT,
  `o_finish_time` datetime NULL DEFAULT NULL,
  `o_status` int(11) NULL DEFAULT NULL,
  `o_time` datetime NULL DEFAULT NULL,
  `a_id` int(11) NULL DEFAULT NULL,
  `p_id` int(11) NULL DEFAULT NULL,
  `u_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`o_id`) USING BTREE,
  INDEX `FKc9jnqmajj7qnbqxnxau8aeltb`(`a_id`) USING BTREE,
  INDEX `FKofyklno8mhpnh1lvicw0uckcf`(`p_id`) USING BTREE,
  INDEX `FKhgwx9yr4cd8th8y3svrlhqmkk`(`u_id`) USING BTREE,
  CONSTRAINT `FKc9jnqmajj7qnbqxnxau8aeltb` FOREIGN KEY (`a_id`) REFERENCES `address` (`a_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKhgwx9yr4cd8th8y3svrlhqmkk` FOREIGN KEY (`u_id`) REFERENCES `user` (`u_id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `FKofyklno8mhpnh1lvicw0uckcf` FOREIGN KEY (`p_id`) REFERENCES `phone` (`p_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `phone`  (
  `p_id` int(11) NOT NULL AUTO_INCREMENT,
  `p_brand` int(1) NULL DEFAULT NULL,
  `p_description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL,
  `p_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `p_price` double(11, 2) NULL DEFAULT NULL,
  `p_residue` int(11) NULL DEFAULT NULL,
  `p_sales` int(11) NULL DEFAULT NULL,
  `p_status` int(1) NULL DEFAULT NULL,
  `p_uuid` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`p_id`) USING BTREE,
  INDEX `FK1wmit3ukewa9kt02akp6djbd9`(`p_brand`) USING BTREE,
  CONSTRAINT `FK1wmit3ukewa9kt02akp6djbd9` FOREIGN KEY (`p_brand`) REFERENCES `phone_brand` (`pb_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 37 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `phone_brand`  (
  `pb_id` int(11) NOT NULL,
  `pb_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`pb_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `phone_picture`  (
  `pic_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `p_id` int(11) NULL DEFAULT NULL,
  `pic_address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`pic_name`) USING BTREE,
  INDEX `FKfyochvqqqs4xhooq56ta7tpp7`(`p_id`) USING BTREE,
  CONSTRAINT `FKfyochvqqqs4xhooq56ta7tpp7` FOREIGN KEY (`p_id`) REFERENCES `phone` (`p_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `record`  (
  `r_id` int(11) NOT NULL AUTO_INCREMENT,
  `r_description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `r_time` datetime NULL DEFAULT NULL,
  `u_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`r_id`) USING BTREE,
  INDEX `FKjw9fdl8xxubsrag2oujjn948l`(`u_id`) USING BTREE,
  CONSTRAINT `FKjw9fdl8xxubsrag2oujjn948l` FOREIGN KEY (`u_id`) REFERENCES `user` (`u_id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

CREATE TABLE `user`  (
  `u_id` int(11) NOT NULL AUTO_INCREMENT COMMENT '用户编号',
  `u_name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户姓名',
  `u_password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '用户密码',
  `u_phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户手机号',
  `u_email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '用户邮箱',
  `u_status` int(1) NOT NULL COMMENT '用户身份',
  `u_time` datetime NOT NULL COMMENT '用户创建时间',
  `u_account` varchar(255) CHARACTER SET latin1 COLLATE latin1_swedish_ci NULL DEFAULT NULL,
  PRIMARY KEY (`u_id`) USING BTREE,
  UNIQUE INDEX `u_name`(`u_name`) USING BTREE,
  INDEX `fk_u1`(`u_status`) USING BTREE,
  CONSTRAINT `FK5clqqbgd1620hc6918vn1ny9u` FOREIGN KEY (`u_status`) REFERENCES `user_status` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 18 CHARACTER SET = latin1 COLLATE = latin1_swedish_ci ROW_FORMAT = Dynamic;

CREATE TABLE `user_status`  (
  `id` int(11) NOT NULL,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;