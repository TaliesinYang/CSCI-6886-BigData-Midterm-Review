#!/bin/bash

# WordCount 运行脚本 - 本地模式
# 使用本地目录避免外置磁盘的macOS元数据文件问题

# 设置变量
PROJECT_DIR="/Volumes/T7 Shield/obsidian/VPL Leaning/FDUClasses/CSCI 6886 V1 Big Data Analytics/MRTest"
LOCAL_OUTPUT="$HOME/hadoop-output"

echo "=== WordCount 本地运行 ==="
echo "项目目录: $PROJECT_DIR"
echo "输入文件: input/sample.txt"
echo "输出目录: $LOCAL_OUTPUT"
echo ""

# 清理旧的输出目录
if [ -d "$LOCAL_OUTPUT" ]; then
    echo "清理旧的输出目录..."
    rm -rf "$LOCAL_OUTPUT"
fi

# 进入项目目录
cd "$PROJECT_DIR"

# 编译项目
echo "编译项目..."
mvn clean compile -q
if [ $? -ne 0 ]; then
    echo "编译失败！"
    exit 1
fi

# 运行WordCount
echo "运行WordCount..."
java -cp "target/classes:$(mvn dependency:build-classpath -q -Dmdep.outputFile=/dev/stdout)" \
    com.example.wordcount.WordCount \
    input/sample.txt \
    "$LOCAL_OUTPUT"

# 检查结果
if [ $? -eq 0 ]; then
    echo ""
    echo "=== 运行成功！==="
    echo "结果文件位置: $LOCAL_OUTPUT/part-r-00000"
    echo ""
    echo "=== 词频统计结果 ==="
    cat "$LOCAL_OUTPUT/part-r-00000"
    echo ""
    
    # 复制结果到项目目录
    echo "复制结果到项目output目录..."
    cp -r "$LOCAL_OUTPUT" "$PROJECT_DIR/output"
    echo "完成！项目output目录已创建"
else
    echo "运行失败！"
    exit 1
fi
