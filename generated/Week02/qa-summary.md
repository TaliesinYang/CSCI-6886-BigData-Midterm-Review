# Week 02: Q&A Summary - Python & PySpark Fundamentals

> 课堂互动问答记录（基于 1,096 段转录）

---

## 📋 Class Logistics

### Q: 课堂使用什么工具？
**A**: Google Colab（云端 Jupyter Notebook）。已经自带 Spark 环境，不需要本地安装。
**Why Important**: 确保所有学生在同一环境下操作，避免安装问题。

---

## 🔧 SparkSession 相关

### Q1: 为什么必须先创建 SparkSession？
**Student Question**: 有些学生跳过 Session 创建直接写代码，结果报错。

**Professor's Answer**:
"If you don't create a session, you can't run the other code. The session creation is necessary. Otherwise, loading is not possible."

**Why Important**:
SparkSession 是 PySpark 的入口点。没有它，无法创建 DataFrame、加载数据、执行查询。这是最基础但也是最容易忘记的一步。

---

### Q2: SparkSession 只需要创建一次吗？
**Student Confusion**: 每次运行代码是否需要重新创建？

**Professor's Answer**:
"Use `getOrCreate()`. If the session already exists, it will get the existing one, not create a new one."

**Why Important**:
`getOrCreate()` 的设计意味着不会创建重复 Session。但在 Colab 中重启 runtime 后需要重新创建。

---

## 📊 DataFrame 创建

### Q3: 创建 Pandas DataFrame 时，字典的值长度不一致会怎样？
**Student Question**: 如果一列有 3 个值，另一列有 2 个值会怎样？

**Professor's Answer**:
"This one should be same as this. We have three labels. We need to have the same number."

**Explanation**:
字典中所有值列表长度必须一致。不一致会报 `ValueError`。如果确实有缺失值，需要用 `None` 或 `np.nan` 填充。

**Why Important**:
手动创建 DataFrame 时的常见错误。课堂上教授专门纠正了这个问题。

---

### Q4: 能从 HDFS 加载数据吗？
**Student Question**: "Usually we use the big data framework, we will use data from the HDFS, right? You only show us CSV format, so how can we use data from HDFS?"

**Professor's Answer**:
"As I'm working on Google Colab, that's where I am loading the data. Otherwise, you just need to provide the path of your HDFS. I'll show that one later when I talk about the data."

**Why Important**:
课堂演示用 CSV 是为了方便，实际大数据场景数据通常在 HDFS 上。加载方式相同，只是路径不同。

---

## 📺 数据显示

### Q5: 为什么 `print(df)` 不显示数据？
**Student Confusion**: 习惯了 Pandas 用 `print()` 显示数据。

**Professor's Answer**:
"If you print the df, it doesn't show properly. To do so, you need to write `df.show()`. So always df.show() shows you what you have in your data frame."

**Comparison**:
```python
# Pandas
print(pandas_df)      # ✅ Works, shows data

# PySpark
print(spark_df)       # ❌ Only shows schema info
spark_df.show()       # ✅ Shows actual data
spark_df.show(5)      # ✅ Shows first 5 rows
```

**Why Important**:
这是从 Pandas 转到 PySpark 的最大习惯差异之一。几乎每个初学者都会犯这个错误。

---

### Q6: 如何只显示部分数据？
**Student Question**: 数据有百万条记录，如何只看前几条？

**Professor's Answer**:
"Sometimes you want to show just some data. Inside of show, just put the number. So this will be only two records."

```python
df.show(2)   # 只显示前 2 行
df.show(10)  # 只显示前 10 行
```

**Why Important**:
大数据集不可能全部显示。`.show(n)` 是日常最常用的操作之一。

---

## 📁 CSV 加载

### Q7: CSV 加载报错怎么办？
**Student Problem**: 多个学生在加载 CSV 文件时遇到错误。

**Professor's Answer**:
"Are you guys getting error for loading that CSV file? Did you load that file?"

**常见问题及解决**：

| 问题 | 原因 | 解决方案 |
|------|------|---------|
| FileNotFound | 文件未上传到 Colab | 先上传文件，复制正确路径 |
| 第一行变成数据 | 未设置 `header=True` | 添加 `header=True` |
| 数值列是 string | 未设置 `inferSchema` | 添加 `inferSchema=True` |
| 路径错误 | Colab 路径问题 | 使用文件管理器复制完整路径 |

**Why Important**:
CSV 加载是最基础的操作。课堂上多人遇到同样问题，说明这些细节容易被忽略。

---

### Q8: `header=True` 是必须的吗？
**Student Observation**: 不加 header 时数据显示异常。

**Professor's Answer**:
"The default value is false. If I remove that one, it considers as false. That's why it doesn't show properly. This one is necessary."

**Demo**:
```python
# ❌ Without header=True → first row becomes data
df = spark.read.csv("data.csv")

# ✅ With header=True → first row becomes column names
df = spark.read.csv("data.csv", header=True)
```

**Why Important**:
这是 CSV 加载最重要的参数。默认 `False` 是一个很容易踩的坑。

---

## 🔍 数据过滤

### Q9: 过滤时数据类型不匹配怎么办？
**Student Problem**: 用 `<` 比较 string 类型的数值列时结果不对。

**Professor's Answer**:
"The value cannot be cast. That's right. So I need to cast it. Because this value for Age is the same, that's why I need to cast Age."

**Solution**:
```python
from pyspark.sql.types import FloatType
df = df.withColumn("Age", df["Age"].cast(FloatType()))
```

**Why Important**:
数据类型是过滤操作正确性的前提。String `"5"` 和 Integer `5` 的比较结果完全不同。

---

### Q10: 如何同时过滤多个条件？
**Professor's Explanation**: 课堂中演示了逐步增加条件的过程。

**Example**:
```python
# 年龄 < 10 且 总房间数 > 1000
df.filter(
    (df.Age < 10) & (df.TotalRooms > 1000)
).show()

# 年龄 > 40 且 不等于 15
df.filter(
    (df.Age > 40) & (df.Value != 15)
).show()
```

**Key Rules**:
1. 每个条件必须用括号包围
2. 用 `&`（AND）、`|`（OR）、`~`（NOT）
3. **绝对不要**用 Python 的 `and`、`or`、`not`

**Why Important**:
多条件过滤是数据分析的核心操作。括号和运算符的正确使用是最常见的错误点。

---

## 🧹 数据清洗

### Q11: CSV 数据中有多余空格和引号怎么处理？
**Student Observation**: 过滤城市名时匹配不到，因为数据有多余字符。

**Professor's Answer**:
"If you see something like this, the first step before applying this condition, we need to clean our data. Always we have a cleaning step to get the data, make it clean first, and then apply the solution."

**Why Important**:
教授强调了数据清洗是数据分析的**第一步**，不是可选步骤。这也是 Week02 最重要的教训之一。

---

### Q12: 能否在定义 DataFrame 时忽略空格？
**Student Suggestion**: "When you define the DF, you can ignore the space. In the Python code."

**Professor's Response**:
"It's a good point. But always we have a cleaning step. This one says that it's a kind of temporary situation. Always clean your data first."

**Why Important**:
虽然有 workaround，但教授推荐标准做法：先清洗数据，再做分析。

---

## 🔄 列操作

### Q13: 如何重命名列？
**Professor's Demonstration**:
"I want to change the name of column. Like occupation, I want to change to job. I want to change salary to income."

```python
df = df.withColumnRenamed("Occupation", "Job")
df = df.withColumnRenamed("Salary", "Income")
```

**Why Important**:
实际数据集的列名经常不够直观，重命名是常见操作。

---

## 📝 课堂练习相关

### Q14: CSV 文件在哪里下载？
**Student Question**: "Do we have this CSV file on the campus?"

**Professor's Answer**:
"If you go to Moodle, similar data you have it. Or just Google 'sample CSV', the first thing you see from a tool list of information."

**Why Important**:
练习数据可从 Moodle 获取，也可以从网上下载任何 CSV 用于练习。

---

## 关键 Takeaways

1. **SparkSession 是必须的** — 忘记创建是最常见的第一个错误
2. **`.show()` 不是 `print()`** — PySpark 和 Pandas 的关键区别
3. **`header=True` 不能忘** — CSV 加载的基本设置
4. **数据类型要检查** — 过滤前确认类型是否正确
5. **清洗先于分析** — 数据质量是一切的基础
6. **括号 + `&`/`|`/`~`** — 多条件过滤的正确写法
