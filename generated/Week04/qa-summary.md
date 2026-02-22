# Week 04: Q&A Summary — PySpark DataFrame Operations

> 课堂互动问答记录（基于 1,492 段转录）
> 本周为 Review Session，学生演示代码 + 教授指导

---

## 📋 Class Format

### Q: 本周课程形式是什么？
**A**: 回顾课（Review Session）。学生在 Google Colab 上演示 PySpark 代码，教授提供指导和纠正。
**Why Important**: 这是巩固 Week02 PySpark 基础的重要环节。

---

## 🔍 数据过滤（Filtering）

### Q1: 多条件过滤需要括号吗？
**Student Problem**: `df.filter(df["A"] > 5 & df["B"] < 10)` 报错。

**Professor's Answer**:
"必须给每个条件加括号。正确写法是 `df.filter((df["A"] > 5) & (df["B"] < 10))`"

**原因**:
- Python 运算符优先级：`&` 优先级高于 `>` 和 `<`
- 不加括号时，`5 & df["B"]` 先执行，导致错误
- 这是 Python 语言特性，不是 PySpark 的 bug

**Correct Pattern**:
```python
# ✅ 每个条件用括号包裹
df.filter((condition1) & (condition2))
df.filter((condition1) | (condition2))
df.filter(~(condition))
```

**Why Important**:
教授多次强调这是最常见的错误。考试中可能直接考"找出以下代码的错误"。

---

### Q2: 用 `and` 还是 `&`？
**Student Error**: `df.filter((df["A"] > 5) and (df["B"] < 10))` 报错。

**Professor's Answer**:
"DataFrame 条件必须用 `&`，不是 `and`。同理：用 `|` 不是 `or`，用 `~` 不是 `not`。"

**原因**:
- `and`/`or`/`not` 是 Python 内置逻辑运算符
- 它们尝试将 DataFrame Column 转为 bool，但 Column 不支持
- 必须用重载的位运算符 `&`/`|`/`~`

**Quick Reference**:
| Python 原生 | PySpark DataFrame | 注意 |
|-------------|------------------|------|
| `and` | `&` | 必须用 `&` |
| `or` | `\|` | 必须用 `\|` |
| `not` | `~` | 必须用 `~` |

**Why Important**:
从 Python 转到 PySpark 最容易犯的错误之一。

---

### Q3: filter() 和 where() 有什么区别？
**Student Question**: 这两个方法是一样的吗？

**Professor's Answer**:
"Yes, they are exactly the same. Both work identically."

```python
# 完全等价
df.filter(df["Age"] > 25)
df.where(df["Age"] > 25)
```

**Why Important**:
考试可能会问两者的区别。答案：没有区别。

---

## 🔧 缺失值处理

### Q4: fillna 可以对不同列填充不同值吗？
**Student Question**: 能否给不同列填充不同值？

**Professor's Answer**:
"可以，用字典指定。`df.fillna({"Age": 25, "Price": 10.0})`"

**多种填充方式**:
```python
# 方式一：所有列填同一个值
df.fillna(0)

# 方式二：字典指定不同列不同值
df.fillna({"Age": 25, "Price": 10.0, "Name": "Unknown"})

# 方式三：用统计值填充
mean_price = df.select(avg("Price")).first()[0]
df.fillna({"Price": mean_price})
```

**Why Important**:
实际工作中几乎总是需要对不同列用不同策略填充。

---

### Q5: 什么时候用均值填充，什么时候用中位数？
**Professor's Guidance** (implied from context):
- **均值 (mean)**：数据分布对称、无异常值时
- **中位数 (median)**：数据有偏斜或异常值时
- **固定值 (0, -1)**：简单快速但可能引入偏差

**Example**:
```python
# 均值填充
from pyspark.sql.functions import avg
mean_val = df.select(avg("Price")).first()[0]
df.fillna({"Price": mean_val})
```

**Why Important**:
选择正确的填充策略是数据分析的关键决策。

---

## 🔗 DataFrame 合并（Join）

### Q6: Join 类型有哪些？什么时候用哪种？
**Professor's Explanation**:
"We have four main types:
- `inner`: 只保留匹配的
- `left`: 保留左表所有，右表不匹配则 NULL
- `right`: 保留右表所有
- `outer`: 保留双方所有"

**Student Follow-up**: 什么时候用哪种？

**Professor's Answer**:
- **Inner**: 只关心两边都有的记录
- **Left**: 以左表为主，补充右表信息（最常用）
- **Right**: 以右表为主（较少用）
- **Outer**: 需要完整视图，不丢失任何记录

**Visual Comparison**:
```
Left Table:     Right Table:
ID | Name       ID | Course
1  | Alice      1  | Math
2  | Bob        3  | Physics
4  | Diana

Inner:  ID 1 only (both have)
Left:   ID 1, 2, 4 (all from left)
Right:  ID 1, 3 (all from right)
Outer:  ID 1, 2, 3, 4 (all from both)
```

**Why Important**:
Join 是数据处理的核心操作。理解不同类型的结果差异是基本功。

---

### Q7: Join 时列名冲突怎么办？
**Student Problem** (implicit): 两个 DataFrame 有同名列。

**Solution**:
```python
# 先重命名有冲突的列
df2 = df2.withColumnRenamed("Name", "CourseName")
result = df1.join(df2, on="ID", how="inner")
```

**Why Important**:
实际数据中列名冲突很常见。

---

## 📊 分组聚合（GroupBy + Aggregation）

### Q8: groupBy 后必须跟 agg 吗？
**Professor's Explanation**:
"GroupBy 之后需要 aggregation 来告诉 PySpark 怎么处理每个组。可以用 `.agg()` 或直接链式调用。"

```python
# 方式一：agg() — 推荐，更灵活
df.groupBy("Gender").agg(avg("Age").alias("AvgAge"))

# 方式二：直接调用（只能一个聚合）
df.groupBy("Gender").avg("Age")

# 方式三：count（特殊）
df.groupBy("Gender").count()
```

**Why Important**:
`.agg()` 是最通用的方式，支持多个聚合函数。

---

### Q9: 为什么要用 alias？
**Student Confusion**: 不用 alias 也能运行啊？

**Professor's Answer**:
"不用 alias 的话，列名会是 `avg(Age)` 这样的格式。后续引用很麻烦。用 alias 让列名更清晰。"

```python
# ❌ 不用 alias — 列名是 "avg(Age)"
df.groupBy("Gender").agg(avg("Age")).show()

# ✅ 用 alias — 列名是 "AvgAge"
df.groupBy("Gender").agg(avg("Age").alias("AvgAge")).show()
```

**Why Important**:
好的命名是代码可读性的基础。考试中也会检查这个习惯。

---

### Q10: 如何同时计算多个聚合？
**Professor's Demo**:

```python
from pyspark.sql.functions import avg, sum, count, max, min

df.groupBy("Gender").agg(
    avg("Age").alias("AvgAge"),
    sum("Salary").alias("TotalSalary"),
    count("*").alias("Count"),
    max("Age").alias("MaxAge"),
    min("Age").alias("MinAge")
).show()
```

**Why Important**:
实际分析中经常需要同时计算多个指标。

---

## 🛠️ 其他操作

### Q11: 如何查看 DataFrame 的基本信息？
**Professor's Quick Reference**:

```python
df.show()              # 显示数据
df.show(5)             # 前 5 行
df.count()             # 行数
df.columns             # 列名列表
len(df.columns)        # 列数
df.printSchema()       # 数据类型
df.describe().show()   # 统计摘要
```

**Why Important**:
加载数据后的第一步总是检查基本信息。

---

### Q12: collect() 和 show() 有什么区别？
**Professor's Note** (implied):
- `show()`: 只在控制台显示，不返回数据
- `collect()`: 返回所有数据到 driver 节点（list of Row）
- **注意**: 大数据集慎用 `collect()`，可能导致内存溢出

```python
df.show()       # 打印显示，无返回值
rows = df.collect()  # 返回 list of Row 对象
```

**Why Important**:
大数据场景下 `collect()` 是危险操作。

---

## 📝 课堂实践相关

### Q13: 学生演示时最常犯的错误是什么？
**Professor's Observation**:
1. **忘记括号** — 多条件过滤
2. **用 `and` 代替 `&`** — Python vs PySpark 运算符
3. **忘记 `header=True`** — CSV 加载
4. **不命名聚合结果** — 没用 alias
5. **忘记创建 SparkSession** — 跳过第一步

**Why Important**:
这些错误在考试中很可能以"纠错题"形式出现。

---

## 关键 Takeaways

1. **括号是必须的** — 多条件过滤的铁律
2. **用 `&` 不是 `and`** — PySpark 和 Python 的关键区别
3. **fillna 支持字典和统计值** — 灵活处理缺失值
4. **4 种 Join 类型** — 根据业务需求选择
5. **用 alias 给聚合结果命名** — 代码可读性和后续操作
6. **groupBy + agg 是黄金组合** — 数据分析的核心操作
7. **先检查数据再分析** — show, count, printSchema, describe

---

## 📝 可能的考试题型

### 1. 代码纠错题
"以下代码有什么问题？如何修复？"
```python
df.filter(df["Age"] > 25 and df["Salary"] > 50000)
```

### 2. Join 结果预测题
"给定两个 DataFrame，分别写出 inner join 和 left join 的结果。"

### 3. 填空题
"用 PySpark 实现：按部门分组，计算平均薪资和员工总数。"

### 4. 概念比较题
"比较 fillna(0) 和 fillna(mean) 的优缺点。"
