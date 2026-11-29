# smart-locker

智能快递柜存取系统，Java 控制台项目（最终考核项目）。

## 项目简介

模拟小区快递柜：用户凭 11 位手机号存件、取件、查询个人记录；管理员查看全部柜体状态。数据保存在本地 `locker_data.txt`，重启可恢复。

## 功能需求

- 固定 100 个柜体：大柜 30 个、中柜 40 个、小柜 30 个，编号 1~100
- 存件：校验手机号，按规格分配第一个空闲柜体，生成 6 位数字 + 大写字母的取件码
- 取件：手机号 + 取件码（忽略大小写）匹配，成功释放柜体
- 连续输错 3 次锁定该手机号 10 秒，期间拦截操作并提示剩余时间
- 个人查询：列出该手机号所有未取件记录
- 管理员：密码 `admin123`，查看全部柜体表格、按柜号查询存件时间
- 持久化：每次存件取件后立即写文件，启动时恢复状态，文件损坏不崩溃

## 目录结构

```text
src/com/fengjialin/locker/
├── Main.java                 入口：组装对象、主菜单
├── model/
│   ├── LockerSize.java       规格枚举（大/中/小）
│   ├── LockerStatus.java     状态枚举（空闲/占用）
│   ├── Locker.java           单个柜体
│   └── LockerRoom.java       100 个柜体：分配、查找、统计
├── storage/
│   └── LockerRepository.java 文件读写与损坏恢复
├── service/
│   └── LockerService.java    存件、取件、查询、锁定规则
├── view/
│   └── ConsoleView.java      菜单与表格输出
└── util/
    └── InputReader.java      带校验的输入
```

## 编译与运行

```bat
javac -encoding UTF-8 -d out src\com\fengjialin\locker\*.java src\com\fengjialin\locker\*\*.java
java -cp out com.fengjialin.locker.Main
```

## 数据文件格式

`locker_data.txt`，一行一条记录：

```text
柜号,手机号,取件码,存件时间戳（毫秒）
```

## 开发进度

- [ ] 柜体初始化与按规格分配
- [ ] 存件与取件码生成
- [ ] 取件与 3 次错误锁定
- [ ] 个人查询
- [ ] 管理员查看与查询
- [ ] 文件持久化与损坏恢复
- [ ] 控制台菜单与输入校验
