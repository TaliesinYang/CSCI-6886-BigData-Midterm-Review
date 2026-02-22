# Week 02: Reminders - Python & PySpark Fundamentals

> ⚠️ 重要提醒、考点、常见错误、实践清单

---

## 🔔 本周概况

### 📌 课程主题
- **Topic**: PySpark 基础操作入门
- **重点**: DataFrame 创建、数据加载、基本操作、数据过滤
- **工具**: Google Colab + PySpark

### 📚 课堂材料
- `Python_Fundamentals_for_AI.ipynb` — Python 基础复习
- `PySpark_Fundamentals.ipynb` — PySpark 入门
- `Pyspark_Fundamentals_2.ipynb` — PySpark 进阶操作

---

## 🎯 Must-Know Concepts

### 🔥 Core Skills（必须掌握）

#### 1. SparkSession 创建
**Code Template**:
```python
from pyspark.sql import SparkSession
spark = SparkSession.builder \
    .appName("MyApp") \
    .getOrCreate()
```

**Expected Skill**:
- ✅ 能默写 SparkSession 创建代码
- ✅ 理解每个方法的作用（builder, appName, getOrCreate）
- ✅ 知道为什么这是第一步

---

#### 2. DataFrame 创建（3 种方式）

**方式一：从 List**
```python
data = [("Alice", 25), ("Bob", 30)]
columns = ["Name", "Age"]
df = spark.createDataFrame(data, columns)
```

**方式二：从 Pandas**
```python
import pandas as pd
pd_df = pd.DataFrame({"Name": ["Alice"], "Age": [25]})
spark_df = spark.createDataFrame(pd_df)
```

**方式三：从 CSV**
```python
df = spark.read.csv("file.csv", header=True, inferSchema=True)
```

**Expected Skill**:
- ✅ 能写出三种创建方式
- ✅ 知道每种方式的适用场景
- ✅ 理解 `header=True` 和 `inferSchema=True` 的作用

---

#### 3. 基本 DataFrame 操作
**Quick Reference**:
```python
df.show()              # 显示数据
df.show(5)             # 显示前 5 行
df.count()             # 行数
df.columns             # 列名列表
len(df.columns)        # 列数
df.dtypes              # 数据类型
df.printSchema()       # 格式化 schema
df.describe().show()   # 统计摘要
```

**Expected Skill**:
- ✅ 能快速获取 DataFrame 基本信息
- ✅ 区分 `.show()` 和 `print()` 的区别
- ✅ 理解 `.describe()` 返回的统计量

---

#### 4. 数据过滤
**Single Condition**:
```python
df.filter(df.Age > 25).show()
```

**Multiple Conditions**:
```python
df.filter((df.Age > 25) & (df.Salary > 50000)).show()
```

**Expected Skill**:
- ✅ 能写单条件和多条件过滤
- ✅ 知道必须用 `&`/`|`/`~`（不是 `and`/`or`/`not`）
- ✅ 知道每个条件必须加括号

---

## ⚠️ 常见错误清单

### 错误 1: 忘记创建 SparkSession
```python
# ❌ 直接使用 spark 对象
df = spark.read.csv("data.csv")  # NameError: 'spark' not defined

# ✅ 先创建 Session
spark = SparkSession.builder.appName("App").getOrCreate()
df = spark.read.csv("data.csv")
```

### 错误 2: 用 print() 显示 PySpark DataFrame
```python
# ❌ 只显示 schema
print(df)

# ✅ 显示数据内容
df.show()
```

### 错误 3: 忘记 header=True
```python
# ❌ 第一行被当成数据
df = spark.read.csv("data.csv")

# ✅ 第一行正确识别为列名
df = spark.read.csv("data.csv", header=True)
```

### 错误 4: 多条件过滤不加括号
```python
# ❌ 运算符优先级错误
df.filter(df.Age > 25 & df.Salary > 50000)

# ✅ 每个条件加括号
df.filter((df.Age > 25) & (df.Salary > 50000))
```

### 错误 5: 用 and/or 代替 &/|
```python
# ❌ Python 逻辑运算符不支持 DataFrame
df.filter((df.Age > 25) and (df.Salary > 50000))

# ✅ 用位运算符
df.filter((df.Age > 25) & (df.Salary > 50000))
```

### 错误 6: 字典值长度不一致
```python
# ❌ ValueError
pd.DataFrame({"Name": ["Alice", "Bob"], "Age": [25]})

# ✅ 长度一致
pd.DataFrame({"Name": ["Alice", "Bob"], "Age": [25, 30]})
```

### 错误 7: 数值列当 string 比较
```python
# ❌ 不设 inferSchema，所有列是 string
df = spark.read.csv("data.csv", header=True)
df.filter(df.Age > 25)  # 字符串比较，结果不对

# ✅ 设置 inferSchema 或手动 cast
df = spark.read.csv("data.csv", header=True, inferSchema=True)
```

---

## 🧠 复习清单

### 基础操作
- [ ] 能创建 SparkSession（默写代码）
- [ ] 能从 List 创建 DataFrame
- [ ] 能从 Pandas 转 PySpark DataFrame
- [ ] 能从 CSV 加载数据（正确设置 header 和 inferSchema）
- [ ] 能用 `.show()` 显示数据
- [ ] 能用 `.count()` 和 `len(df.columns)` 获取行列数
- [ ] 能用 `.dtypes` 查看数据类型
- [ ] 能用 `.describe().show()` 查看统计信息

### 数据过滤
- [ ] 能写单条件过滤
- [ ] 能写多条件过滤（AND、OR、NOT）
- [ ] 知道必须用括号和 `&`/`|`/`~`
- [ ] 能处理数据类型不匹配的过滤

### 列操作
- [ ] 能选择特定列（`select`）
- [ ] 能重命名列（`withColumnRenamed`）
- [ ] 能转换列的数据类型（`cast`）

### 数据清洗
- [ ] 理解数据清洗先于分析的原则
- [ ] 能识别常见数据质量问题（空格、引号、类型错误）

---

## 📊 Pandas vs PySpark 速查表

| 操作 | Pandas | PySpark |
|------|--------|---------|
| 显示数据 | `print(df)` | `df.show()` |
| 前 n 行 | `df.head(n)` | `df.show(n)` |
| 行数 | `len(df)` / `df.shape[0]` | `df.count()` |
| 列数 | `df.shape[1]` | `len(df.columns)` |
| 行列数 | `df.shape` | `df.count()`, `len(df.columns)` |
| 数据类型 | `df.dtypes` | `df.dtypes` / `df.printSchema()` |
| 统计 | `df.describe()` | `df.describe().show()` |
| 过滤 | `df[df.Age > 25]` | `df.filter(df.Age > 25)` |
| 列重命名 | `df.rename(columns={"A":"B"})` | `df.withColumnRenamed("A","B")` |
| 从字典创建 | `pd.DataFrame(dict)` | `spark.createDataFrame(pd.DataFrame(dict))` |

---

## 📝 练习建议

### 课后必做
1. **重复课堂练习**：加载 CSV → 查看基本信息 → 过滤 → 描述统计
2. **尝试不同 CSV**：从 Kaggle 或 Google 下载不同数据集练习
3. **多条件过滤**：练习 2-3 个条件的组合过滤
4. **类型转换**：故意不设 inferSchema，然后手动 cast

### 思考题
1. PySpark DataFrame 和 Pandas DataFrame 最大的区别是什么？（分布式 vs 单机）
2. 为什么大数据场景要用 PySpark 而不是 Pandas？（内存限制）
3. `filter()` 和 `where()` 有什么区别？（没有，完全一样）

---

## 🔗 相关资源

### 课程笔记
- [[Week02/notes|完整笔记]]
- [[Week02/vocabulary|术语表]]
- [[Week02/qa-summary|Q&A 总结]]

### 下周预告
- **Week03**: K-means 聚类（无监督学习）
- 建议提前复习：距离度量（欧几里得距离）、基本统计概念

---

**Last updated**: 2026-02-18
