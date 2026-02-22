# WordCount MapReduce 项目

## 项目结构

```
MRTest/
├── pom.xml                 # Maven 配置文件
├── input/                  # 输入文件目录
│   └── sample.txt          # 示例输入文件
└── src/main/java/com/example/wordcount/
    └── WordCount.java      # MapReduce 程序
```

## IDE 运行配置

### IntelliJ IDEA

1. 打开项目：`File` → `Open` → 选择 `MRTest` 文件夹
2. 等待 Maven 下载依赖
3. 配置运行参数：
   - `Run` → `Edit Configurations` → `+` → `Application`
   - **Main class**: `com.example.wordcount.WordCount`
   - **Program arguments**: `input output`
   - **Working directory**: 项目根目录

4. 点击运行

### VS Code

1. 安装 Java Extension Pack
2. 打开 `MRTest` 文件夹
3. 在 `WordCount.java` 中点击 `Run` 按钮
4. 或者使用命令行：
   ```bash
   mvn compile exec:java -Dexec.mainClass="com.example.wordcount.WordCount" -Dexec.args="input output"
   ```

## 命令行运行

```bash
# 编译
mvn clean package

# 本地运行
java -jar target/wordcount-1.0-SNAPSHOT.jar input output

# 提交到 Hadoop 集群
hadoop jar target/wordcount-1.0-SNAPSHOT.jar input output
```

## 查看结果

运行后，结果在 `output/part-r-00000` 文件中。
