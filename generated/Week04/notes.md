# Week04 — PySpark DataFrame Operations (Review & Practice)

> 基于两段录音合并转录（共 1492 segments, 约 140 分钟）。本周是 **PySpark DataFrame 操作的回顾与实践课**，重点复习：数据过滤、缺失值处理、数据框合并、分组聚合等核心操作。

---

## 1) 课程概述

**本周形式**：
- **回顾课（Review Session）**
- 学生演示代码 + 教授指导
- 重点：PySpark DataFrame 基本操作

**涵盖主题**：
1. DataFrame 创建与加载
2. 条件过滤（Filtering）
3. 缺失值处理（Handling Missing Values）
4. DataFrame 合并（Merge/Join）
5. 分组与聚合（GroupBy & Aggregation）

---

## 2) PySpark Session 初始化

### 2.1 创建 SparkSession

**核心步骤**：
```python
from pyspark.sql import SparkSession

# 创建 session
spark = SparkSession.builder \
    .appName("BasicOperations") \
    .getOrCreate()
```

**要点**：
- `appName`: 给 session 起名字（可自定义）
- `getOrCreate()`: 如果已存在则获取，否则创建新的

---

## 3) DataFrame 创建与加载

### 3.1 从 CSV 加载

```python
df = spark.read.csv("data.csv", 
                    header=True,      # 第一行是列名
                    inferSchema=True) # 自动推断数据类型
```

### 3.2 手动创建（用于测试）

```python
data = [
    ("Alice", 25, "F"),
    ("Bob", 30, "M"),
    ("Charlie", 35, "M")
]

columns = ["Name", "Age", "Gender"]

df = spark.createDataFrame(data, columns)
```

---

## 4) 条件过滤（Filtering）

### 4.1 单条件过滤

**例子**：筛选数量 > 5 的记录

```python
# 方法 1: filter()
df_filtered = df.filter(df["Quantity"] > 5)

# 方法 2: where() (等价)
df_filtered = df.where(df["Quantity"] > 5)
```

### 4.2 多条件过滤（重要！）

**课堂讨论的重点**：多条件时的语法

**错误写法**（课堂常见错误）：
```python
# ❌ 错误：缺少括号
df.filter(df["Quantity"] > 5 & df["Price"] < 15)
```

**正确写法**：
```python
# ✅ 正确：每个条件用括号包裹
df.filter((df["Quantity"] > 5) & (df["Price"] < 15))
```

**逻辑运算符**：
- `&` : AND
- `|` : OR
- `~` : NOT

**例子**：
```python
# AND: 数量 > 5 且 价格 < 15
df.filter((df["Quantity"] > 5) & (df["Price"] < 15))

# OR: 数量 > 5 或 价格 < 15
df.filter((df["Quantity"] > 5) | (df["Price"] < 15))

# NOT: 数量不大于 5
df.filter(~(df["Quantity"] > 5))
```

**重要提醒**：
- ⚠️ **必须用括号**包裹每个条件
- ⚠️ 用 `&` 而不是 `and`（Python 的 `and` 不适用于 DataFrame）

---

## 5) 缺失值处理（Handling Missing Values）

### 5.1 检测缺失值

```python
# 查看哪些列有缺失值
df.select([
    sum(col(c).isNull().cast("int")).alias(c) 
    for c in df.columns
]).show()
```

### 5.2 填充缺失值（fillna）

**课堂演示的方法**：

**填充固定值**：
```python
# 所有缺失值填 0
df_filled = df.fillna(0)

# 指定列填充
df_filled = df.fillna({"Age": 25, "Price": 10.0})
```

**填充平均值/中位数**：
```python
# 计算平均值
mean_price = df.select(mean("Price")).collect()[0][0]

# 用平均值填充
df_filled = df.fillna({"Price": mean_price})
```

**课堂例子**：
```python
# 用价格的平均值填充缺失的价格
df_filled = df.fillna({"Price": df.select(mean("Price")).first()[0]})
```

---

## 6) DataFrame 合并（Merge/Join）

### 6.1 Join 操作

**场景**：两个 DataFrame（例如：学生表 + 课程表）

**基本语法**：
```python
df1 = spark.createDataFrame([
    (1, "Alice"),
    (2, "Bob")
], ["ID", "Name"])

df2 = spark.createDataFrame([
    (1, "Math"),
    (2, "Physics")
], ["ID", "Course"])

# Inner Join（默认）
df_merged = df1.join(df2, on="ID", how="inner")
```

**Join 类型**：
- `inner`: 内连接（只保留匹配的）
- `left`: 左连接（保留左表所有记录）
- `right`: 右连接（保留右表所有记录）
- `outer`: 全外连接（保留双方所有记录）

**例子**：
```python
# 左连接：保留 df1 所有学生，即使没有课程
df_merged = df1.join(df2, on="ID", how="left")
```

---

## 7) 分组与聚合（GroupBy & Aggregation）

### 7.1 基本 GroupBy

**课堂例子**：按性别分组，计算平均年龄

```python
# 按 Gender 分组，计算 Age 的平均值
df.groupBy("Gender").agg(avg("Age").alias("AvgAge")).show()
```

**输出**：
```
+------+------+
|Gender|AvgAge|
+------+------+
|     F|  25.0|
|     M|  32.5|
+------+------+
```

### 7.2 多列分组

```python
# 按多列分组
df.groupBy("Gender", "Department") \
  .agg(avg("Salary").alias("AvgSalary")) \
  .show()
```

### 7.3 多个聚合函数

```python
from pyspark.sql.functions import avg, sum, count, max, min

df.groupBy("Gender").agg(
    avg("Age").alias("AvgAge"),
    sum("Salary").alias("TotalSalary"),
    count("*").alias("Count"),
    max("Age").alias("MaxAge")
).show()
```

---

## 8) 常用聚合函数

| 函数 | 说明 | 用法 |
|------|------|------|
| `count()` | 计数 | `count("*")` |
| `sum()` | 求和 | `sum("Salary")` |
| `avg()` / `mean()` | 平均值 | `avg("Age")` |
| `max()` | 最大值 | `max("Score")` |
| `min()` | 最小值 | `min("Price")` |
| `stddev()` | 标准差 | `stddev("Value")` |

---

## 9) 课堂强调的常见错误

### 错误 1：多条件过滤缺少括号

❌ **错误**：
```python
df.filter(df["A"] > 5 & df["B"] < 10)
```

✅ **正确**：
```python
df.filter((df["A"] > 5) & (df["B"] < 10))
```

### 错误 2：使用 Python 的 `and` 而不是 `&`

❌ **错误**：
```python
df.filter((df["A"] > 5) and (df["B"] < 10))
```

✅ **正确**：
```python
df.filter((df["A"] > 5) & (df["B"] < 10))
```

### 错误 3：忘记 `alias` 给聚合结果命名

❌ **不够清晰**：
```python
df.groupBy("Gender").agg(avg("Age")).show()
# 输出列名是 "avg(Age)"，不直观
```

✅ **更好**：
```python
df.groupBy("Gender").agg(avg("Age").alias("AvgAge")).show()
# 输出列名是 "AvgAge"
```

---

## 10) DataFrame 查看与调试

### 10.1 查看数据

```python
# 显示前 20 行
df.show()

# 显示前 N 行
df.show(10)

# 不截断长文本
df.show(truncate=False)

# 查看 schema
df.printSchema()

# 查看列名
df.columns

# 查看行数
df.count()
```

### 10.2 查看部分数据

```python
# 查看前 5 行（返回 Row 对象列表）
df.head(5)

# 查看第一行
df.first()

# 收集所有数据到本地（小数据集）
df.collect()
```

---

## 11) 完整示例（课堂演示）

```python
from pyspark.sql import SparkSession
from pyspark.sql.functions import avg, sum, count

# 1. 创建 Session
spark = SparkSession.builder.appName("Week04Review").getOrCreate()

# 2. 创建 DataFrame
data = [
    ("Alice", 25, "F", 100),
    ("Bob", 30, "M", 150),
    ("Charlie", 35, "M", None),  # 缺失值
    ("Diana", 28, "F", 120)
]
df = spark.createDataFrame(data, ["Name", "Age", "Gender", "Score"])

# 3. 填充缺失值
mean_score = df.select(avg("Score")).first()[0]
df = df.fillna({"Score": mean_score})

# 4. 过滤：年龄 > 25 且 分数 > 110
df_filtered = df.filter((df["Age"] > 25) & (df["Score"] > 110))

# 5. 按性别分组，计算平均年龄和总分
df_grouped = df.groupBy("Gender").agg(
    avg("Age").alias("AvgAge"),
    sum("Score").alias("TotalScore"),
    count("*").alias("Count")
)

# 6. 显示结果
df_grouped.show()
```

**输出**：
```
+------+------+----------+-----+
|Gender|AvgAge|TotalScore|Count|
+------+------+----------+-----+
|     F|  26.5|     220.0|    2|
|     M|  32.5|     273.3|    2|
+------+------+----------+-----+
```

---

## 12) 关键概念总结

### 12.1 核心操作

1. **Filter/Where**: 根据条件筛选行
2. **FillNA**: 处理缺失值
3. **Join**: 合并多个 DataFrame
4. **GroupBy + Agg**: 分组聚合统计

### 12.2 必须记住的点

- ✅ 多条件过滤**必须用括号**
- ✅ 逻辑运算符用 `&`, `|`, `~`（不是 `and`, `or`, `not`）
- ✅ 聚合函数用 `.alias()` 命名结果列
- ✅ `fillna()` 可以填充固定值或统计值（均值/中位数）

---

## 小结（1段话）

本周是 **PySpark DataFrame 基础操作的复习课**，通过学生演示代码和教授指导，巩固了数据过滤（多条件需括号）、缺失值填充（fillna）、DataFrame 合并（join）、分组聚合（groupBy + agg）等核心技能。重点强调了常见错误（缺括号、用 `and` 而非 `&`）和最佳实践（用 alias 命名聚合列）。这些是 PySpark 数据处理的基础，必须熟练掌握。
