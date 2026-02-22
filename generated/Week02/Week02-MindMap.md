# Week 02 Python & PySpark Fundamentals

## SparkSession

### 创建
- `SparkSession.builder.appName().getOrCreate()`
- 所有操作的入口点
- 必须第一步创建

### 配置
- appName：应用名称
- getOrCreate：避免重复创建

## DataFrame 创建

### 从 List 创建
- list of tuples + columns
- `spark.createDataFrame(data, columns)`

### 从 Pandas 创建
- 字典 → pd.DataFrame → spark.createDataFrame
- 值长度必须一致

### 从 CSV 加载
- `spark.read.csv("file.csv")`
- header=True（必须）
- inferSchema=True（推荐）

## 基本操作

### 数据显示
- show()：显示内容
- show(n)：前 n 行
- 不能用 print()

### 信息查看
- count()：行数
- columns：列名列表
- dtypes / printSchema()：类型
- describe().show()：统计

## 数据过滤

### 单条件
- `df.filter(df.Age > 25)`
- filter 和 where 等价

### 多条件
- AND：`(cond1) & (cond2)`
- OR：`(cond1) | (cond2)`
- NOT：`~(cond)`
- 每个条件必须加括号

### 常见错误
- 不加括号 → 优先级错误
- 用 and/or → 不支持 Column

## 数据类型

### 检查类型
- dtypes 属性
- printSchema()

### 类型转换
- withColumn + cast
- FloatType, IntegerType

## 数据清洗

### 原则
- 清洗先于分析
- 检查数据质量

### 常见问题
- 多余空格/引号
- 类型不匹配
- 缺失值

## 课程资源

### 笔记
- [[Week02/notes|完整笔记]]
- [[Week02/vocabulary|术语表]]
- [[Week02/qa-summary|QA总结]]
- [[Week02/Reminders|重点提醒]]
