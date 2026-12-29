# 电子产品销售网站

[99源码网 · 项目介绍](https://ym.maptoface.com/archives/52321) · [GitHub](https://github.com/ouyangxiaobai/electronics-shop-boot) · [Gitee](https://gitee.com/asdfasdasdfe/electronics-shop-boot)

从首页进入单品页，用户可以收藏商品、管理地址和查看订单。IndentController 处理订单，EvaluateController 负责评价，支付逻辑单独位于 AliPayController。

## 原项目运行截图

以下界面来自项目的运行记录，初始化空库后需另行准备本地测试数据。

### 商城首页

![商城首页](docs/1.png)

### 手机详情

![手机详情](docs/2.png)

### 后台登录

![后台登录](docs/3.png)

### 后台工作区

![后台工作区](docs/4.png)

## 初始化数据库

[SQL 脚本](schema.sql) 包含 11 张表的结构。请从仓库根目录启动 MySQL 客户端，使用独立的空库。

~~~sql
CREATE DATABASE dzcp CHARACTER SET utf8mb4;
USE dzcp;
SOURCE schema.sql;
~~~

## 部署应用

修改 [数据源配置](src/main/resources/application.yaml)，使用 JDK 8 和 Maven 导入项目，运行 cn.DessertApplication，访问 http://localhost:8081/ 。地图组件的令牌已移除，浏览器端只可配置限制来源的公开令牌。启动前设置 DRUID_USERNAME 和 DRUID_PASSWORD，短信功能需要 SMS_APP_ID 和 SMS_APP_KEY。支付配置需自备沙箱参数。

请勿将本机数据库口令提交到仓库。

## 功能检查

添加一款测试手机并配置库存，检查详情页与收藏列表中的价格是否一致。下单后核对订单明细，跳过真实付款。

## 许可与验证范围

自有代码采用 [MIT](LICENSE) 许可，第三方声明与许可保留。安装步骤根据源码和原目录整理，未完成部署测试。旧版框架仅建议在隔离的本地环境中使用。
