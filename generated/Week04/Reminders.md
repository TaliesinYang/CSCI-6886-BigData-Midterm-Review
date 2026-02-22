# Week 04: Reminders - PySpark DataFrame Operations

> ⚠️ 重要提醒、考点、常见错误、复习清单

---

## 🔔 本周概况

### 📌 课程主题
- **Topic**: PySpark DataFrame 操作回顾与实践
- **形式**: Review Session — 学生演示 + 教授指导
- **重点**: 过滤、缺失值处理、Join、GroupBy + Aggregation

### 📚 涵盖主题
1. DataFrame 创建与加载（复习）
2. 条件过滤（Filtering）— 单条件 + 多条件
3. 缺失值处理（fillna）
4. DataFrame 合并（Join）
5. 分组与聚合（GroupBy + Agg）

---

## 🎯 Must-Know Concepts for Exam

### 🔥 High-Priority（必考内容）

#### 1. 多条件过滤（Filtering with Multiple Conditions）

**必须掌握**：
```python
# AND 条件
df.filter((df["Quantity"] > 5) & (df["Price"] < 15))

# OR 条件
df.filter((df["Quantity"] > 5) | (df["Price"] < 15))

# NOT 条件
df.filter(~(df["Quantity"] > 5))
```

**Expected Skill**:
- ✅ 能写任意组合的多条件过滤
- ✅ 知道必须用括号
- ✅ 知道用 `&`/`|`/`~`（不是 `and`/`or`/`not`）
- ✅ 能解释为什么需要括号（运算符优先级）

---

#### 2. 缺失值处理（fillna）

**必须掌握**：
```python
# 固定值填充
df.fillna(0)
df.fillna({"Age": 25, "Price": 10.0})

# 均值填充
from pyspark.sql.functions import avg
mean_val = df.select(avg("Price")).first()[0]
df.fillna({"Price": mean_val})
```

**Expected Skill**:
- ✅ 能用固定值填充（单值和字典）
- ✅ 能用统计值（均值）填充
- ✅ 理解为什么选择均值 vs 中位数 vs 固定值

**选择策略**:
| 情况 | 推荐方法 | 原因 |
|------|---------|------|
| 数值列，分布对称 | 均值 (mean) | 最佳无偏估计 |
| 数值列，有异常值 | 中位数 (median) | 对异常值稳健 |
| 类别列 | 众数或特定值 | 保持分布 |
| 全部列 | 0 或 -1 | 简单快速（不推荐） |

---

#### 3. Join 操作

**必须掌握**：
```python
# Inner Join
df1.join(df2, on="ID", how="inner")

# Left Join
df1.join(df2, on="ID", how="left")

# Right Join
df1.join(df2, on="ID", how="right")

# Outer Join
df1.join(df2, on="ID", how="outer")
```

**Join 类型对比**:
| 类型 | 保留 | 不匹配时 | 使用场景 |
|------|------|---------|---------|
| **inner** | 两边都匹配 | 丢弃 | 只要交集 |
| **left** | 左表全部 | 右表 NULL | 以左表为主 |
| **right** | 右表全部 | 左表 NULL | 以右表为主 |
| **outer** | 两边全部 | 用 NULL 填充 | 完整视图 |

**Expected Skill**:
- ✅ 能写出四种 Join
- ✅ 能解释每种 Join 的结果差异
- ✅ 能根据场景选择正确的 Join 类型

---

#### 4. GroupBy + Aggregation

**必须掌握**：
```python
from pyspark.sql.functions import avg, sum, count, max, min

# 单列分组 + 单个聚合
df.groupBy("Gender").agg(avg("Age").alias("AvgAge"))

# 多列分组 + 多个聚合
df.groupBy("Gender", "Dept").agg(
    avg("Age").alias("AvgAge"),
    sum("Salary").alias("TotalSalary"),
    count("*").alias("Count"),
    max("Age").alias("MaxAge")
)
```

**Expected Skill**:
- ✅ 能写 groupBy + agg 代码
- ✅ 知道要用 `.alias()` 命名结果列
- ✅ 能组合多个聚合函数
- ✅ 理解 groupBy 的分组逻辑

---

## ⚠️ 常见错误清单（详细版）

### 错误 1: 多条件过滤缺少括号
```python
# ❌ 错误 — 运算符优先级问题
df.filter(df["A"] > 5 & df["B"] < 10)
# Python 先执行 5 & df["B"]，导致错误

# ✅ 正确
df.filter((df["A"] > 5) & (df["B"] < 10))
```
**原因**: Python 中 `&` 优先级高于 `>` 和 `<`。

---

### 错误 2: 用 `and`/`or` 代替 `&`/`|`
```python
# ❌ 错误 — Python 内置逻辑运算符
df.filter((df["A"] > 5) and (df["B"] < 10))
# ValueError: cannot convert column to bool

# ✅ 正确 — PySpark 位运算符
df.filter((df["A"] > 5) & (df["B"] < 10))
```
**原因**: `and`/`or`/`not` 是 Python 内置运算符，不支持 DataFrame Column 对象。

---

### 错误 3: 聚合结果不命名
```python
# ❌ 不直观 — 列名是 "avg(Age)"
df.groupBy("Gender").agg(avg("Age")).show()

# ✅ 清晰 — 列名是 "AvgAge"
df.groupBy("Gender").agg(avg("Age").alias("AvgAge")).show()
```
**原因**: 不命名会导致后续引用困难（列名含特殊字符）。

---

### 错误 4: fillna 只填一列但影响全部
```python
# ⚠️ 注意 — 这会尝试填充所有列
df.fillna(0)

# ✅ 精确控制
df.fillna({"Price": 0, "Quantity": 1})
```
**建议**: 始终明确指定要填充的列和值。

---

### 错误 5: Join 后列名冲突
```python
# ⚠️ 如果两个 DataFrame 有同名列（非 key）
df1.join(df2, on="ID")
# 可能导致歧义列名

# ✅ 先重命名
df2 = df2.withColumnRenamed("Name", "Name2")
df1.join(df2, on="ID")
```

---

### 错误 6: 忘记 SparkSession
```python
# ❌ NameError
df = spark.read.csv("data.csv")

# ✅ 先创建
spark = SparkSession.builder.appName("App").getOrCreate()
df = spark.read.csv("data.csv", header=True)
```

---

### 错误 7: 忘记 header=True
```python
# ❌ 第一行数据变成列名
df = spark.read.csv("data.csv")

# ✅ 第一行正确识别为列名
df = spark.read.csv("data.csv", header=True, inferSchema=True)
```

---

## 🧠 完整复习清单

### PySpark 基础操作
- [ ] 创建 SparkSession（能默写）
- [ ] 从 CSV 加载数据（header + inferSchema）
- [ ] 查看 DataFrame 信息（show, count, columns, dtypes, printSchema）
- [ ] 使用 describe() 查看统计信息

### 数据过滤
- [ ] 单条件过滤（filter / where）
- [ ] 多条件 AND 过滤（用 `&` + 括号）
- [ ] 多条件 OR 过滤（用 `|` + 括号）
- [ ] NOT 条件过滤（用 `~`）
- [ ] 理解运算符优先级

### 缺失值处理
- [ ] 用 fillna 填充固定值
- [ ] 用 fillna 填充字典（不同列不同值）
- [ ] 计算均值并用 fillna 填充
- [ ] 理解均值 vs 中位数的选择

### DataFrame 合并
- [ ] Inner Join（只保留匹配的）
- [ ] Left Join（保留左表全部）
- [ ] Right Join（保留右表全部）
- [ ] Outer Join（保留全部）
- [ ] 理解各 Join 类型的区别和使用场景

### 分组聚合
- [ ] 单列 groupBy + 单个 agg
- [ ] 多列 groupBy + 多个 agg
- [ ] 使用 alias() 命名聚合结果
- [ ] 常用聚合函数：avg, sum, count, max, min

### 常见错误
- [ ] 知道多条件必须加括号
- [ ] 知道用 `&` 不是 `and`
- [ ] 知道用 `.alias()` 命名
- [ ] 知道 header=True 的重要性

---

## 📊 PySpark 操作速查表

### 数据加载
```python
df = spark.read.csv("file.csv", header=True, inferSchema=True)
```

### 数据查看
```python
df.show()                    # 前 20 行
df.show(5)                   # 前 5 行
df.count()                   # 行数
df.columns                   # 列名
df.printSchema()             # 数据类型
df.describe().show()         # 统计摘要
```

### 过滤
```python
df.filter(df["col"] > val)                              # 单条件
df.filter((df["A"] > 5) & (df["B"] < 10))              # AND
df.filter((df["A"] > 5) | (df["B"] < 10))              # OR
df.filter(~(df["A"] > 5))                               # NOT
```

### 缺失值
```python
df.fillna(0)                                             # 全部填 0
df.fillna({"col1": val1, "col2": val2})                 # 指定列
mean_v = df.select(avg("col")).first()[0]                # 计算均值
df.fillna({"col": mean_v})                              # 用均值填充
```

### Join
```python
df1.join(df2, on="key", how="inner")                    # 内连接
df1.join(df2, on="key", how="left")                     # 左连接
df1.join(df2, on="key", how="right")                    # 右连接
df1.join(df2, on="key", how="outer")                    # 全外连接
```

### 分组聚合
```python
df.groupBy("col").agg(
    avg("val").alias("avg_val"),
    sum("val").alias("sum_val"),
    count("*").alias("cnt")
).show()
```

---

## 📝 练习建议

### 基础练习
1. 加载任意 CSV → 显示信息 → 描述统计
2. 写 3 个不同的过滤条件（单条件 + AND + OR）
3. 创建有缺失值的 DataFrame → 用不同方法填充
4. 创建两个 DataFrame → 分别用 4 种 Join 合并 → 比较结果
5. 分组聚合 → 使用 2+ 个聚合函数 → 用 alias 命名

### 综合练习
1. 加载 CSV → 清洗（fillna）→ 过滤 → 分组聚合 → 展示结果
2. 两个数据源 → Join → 过滤 → 聚合（模拟真实数据分析流程）

---

## 🔗 相关资源

### 课程笔记
- [[Week04/notes|完整笔记]]
- [[Week04/vocabulary|术语表]]
- [[Week04/qa-summary|Q&A 总结]]

### 回顾
- [[Week02/notes|Week02 PySpark 基础]]（本周的基础来源）

### 下周预告
- **Week05**: Decision Trees & Ensemble Methods（决策树与集成学习）

---

**Last updated**: 2026-02-18
