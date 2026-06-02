# 图书管理系统

一个基于 Java 控制台的图书管理系统，练习 Java 集合 API 和文件 I/O。

## 功能

- 添加图书
- 删除图书
- 修改图书
- 按 ID 查询图书
- 显示全部图书
- 数据自动持久化到本地文件

## 技术点

- **集合 API**: 使用 `ArrayList` 管理内存中的图书数据
- **Java I/O**: 使用 `BufferedReader` / `BufferedWriter` 读写文件
- **控制台交互**: `Scanner` 处理用户输入

## 项目结构

```
src/
├── Book.java          # 图书实体类
├── BookService.java   # 业务逻辑与文件读写
└── Main.java          # 控制台菜单入口
```

## 运行

```bash
javac -encoding UTF-8 -d out src/*.java
java -Dfile.encoding=UTF-8 -cp out Main
```

## 数据格式

图书数据保存在 `books.txt`，每行一本：

```
ID,书名,作者,价格
1,三国演义,罗贯中,39.90
```
