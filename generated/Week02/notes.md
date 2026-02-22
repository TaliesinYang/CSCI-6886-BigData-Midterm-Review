# Week02 — Python & PySpark Fundamentals（Python 与 PySpark 基础）

> 基于 2 段录音合并转录（共 1,096 segments, 约 120 分钟）
> 本周重点：**PySpark Session 创建**、**DataFrame 创建与加载**、**基本数据操作**、**数据过滤（Filtering）**

---

## 1) PySpark 环境与 SparkSession

### 1.1 什么是 PySpark

- **PySpark**：Apache Spark 的 Python API
  - Spark 是分布式大数据处理引擎
  - PySpark 让我们用 Python 操作 Spark 的分布式计算能力
- **工作环境**：Google Colab（课堂演示）
  - 自带 Spark 环境，无需本地安装
  - 也可以在 HDFS 集群上运行

### 1.2 创建 SparkSession

**SparkSession** 是 PySpark 的入口点，所有操作前必须先创建：

```python
from pyspark.sql import SparkSession

spark = SparkSession.builder \
    .appName("Week02Demo") \
    .getOrCreate()
```

**关键要点**：
- `builder`：构建 SparkSession 的链式 API
- `appName()`：给 Session 起名字（可自定义）
- `getOrCreate()`：如果已存在则获取，否则创建新的
- **重要**：如果不先创建 Session，后续所有代码都无法运行

### 1.3 Spark 版本

- 课堂环境使用 Spark 4.01
- 版本信息可通过 `spark.version` 查看

---

## 2) DataFrame 创建方法

### 2.1 什么是 DataFrame

- **DataFrame**：分布式数据集，组织成命名列
  - 类似关系数据库的表（table）
  - 类似 Pandas DataFrame，但支持分布式计算
- PySpark 的核心数据结构

### 2.2 方法一：从 List 创建

```python
# 定义数据（list of tuples）
data = [
    ("Alice", 25, "Engineer", 80000),
    ("Bob", 30, "Doctor", 120000),
    ("Charlie", 35, "Teacher", 60000),
    ("Diana", 28, "Designer", 75000),
    ("Eve", 52, "Manager", 95000)
]

# 定义列名
columns = ["Name", "Age", "Occupation", "Salary"]

# 创建 DataFrame
df = spark.createDataFrame(data, columns)
```

**要点**：
- 数据用 **list of tuples** 格式
- 列名单独定义为列表
- 使用 `spark.createDataFrame(data, columns)` 创建

### 2.3 方法二：从 Pandas DataFrame 创建

```python
import pandas as pd

# 创建字典
data_dict = {
    "Name": ["Alice", "Bob", "Charlie"],
    "Age": [25, 30, 35],
    "Occupation": ["Engineer", "Doctor", "Teacher"]
}

# 先创建 Pandas DataFrame
pandas_df = pd.DataFrame(data_dict)

# 转换为 PySpark DataFrame
spark_df = spark.createDataFrame(pandas_df)
```

**要点**：
- `pd` 是 pandas 的别名（`import pandas as pd`）
- 字典的 key 就是列名，value 是该列的数据
- **每列的值数量必须一致**（如果一列 3 个值，其他列也必须 3 个）
- Pandas 用 `print()` 就能显示；PySpark 需要用 `.show()`

### 2.4 方法三：从 CSV 文件加载

```python
df = spark.read.csv("data.csv",
                    header=True,
                    inferSchema=True)
```

**参数说明**：
- `header=True`：第一行是列名（**必须设置**，默认 False）
  - 如果不设 `header=True`，第一行数据会被当成列名
- `inferSchema=True`：自动推断数据类型
  - 不设置时所有列都是 string 类型
- 文件路径：在 Colab 中需要先上传文件，然后复制路径

### 2.5 从其他格式加载

```python
# 从 Excel 文件
df = spark.read.format("com.crealytics.spark.excel") \
    .option("header", "true") \
    .load("data.xlsx")

# 从 HDFS
df = spark.read.csv("hdfs://path/to/data.csv", header=True)
```

**教授建议**：主要使用 CSV 格式，最简单实用。

---

## 3) DataFrame 基本操作

### 3.1 显示数据：`.show()`

```python
# 显示全部数据
df.show()

# 只显示前 n 行
df.show(5)   # 前 5 行
df.show(2)   # 前 2 行
```

**与 Pandas 的区别**：
- Pandas 用 `print(df)` 或 `df.head(5)`
- PySpark **必须**用 `.show()`，`print(df)` 只显示 schema 信息

### 3.2 查看行数和列数

```python
# 行数
num_rows = df.count()

# 列名列表
col_list = df.columns

# 列数
num_cols = len(df.columns)
```

**注意**：
- PySpark 没有 Pandas 的 `.shape` 属性
- 行数用 `.count()`，列数用 `len(df.columns)`

### 3.3 查看数据类型：`.dtypes` / `.printSchema()`

```python
# 方法一：dtypes 返回 list of tuples
df.dtypes
# [('Name', 'string'), ('Age', 'int'), ('Salary', 'double')]

# 方法二：printSchema 打印格式化的结构
df.printSchema()
```

### 3.4 描述性统计：`.describe()`

```python
# 全部列的统计
df.describe().show()

# 特定列的统计
df.describe("Age", "Salary").show()
```

**输出内容**：
- `count`：非空值数量
- `mean`：平均值
- `stddev`：标准差
- `min`：最小值
- `max`：最大值

**注意**：`.describe()` 返回的也是 DataFrame，需要 `.show()` 才能显示

---

## 4) 数据过滤（Filtering）

### 4.1 单条件过滤

```python
# 方法一：点语法
df_young = df[df.Age <= 10]

# 方法二：filter
df_young = df.filter(df.Age <= 10)

# 方法三：字符串条件
df_young = df.filter("Age <= 10")
```

**比较运算符**：
| 运算符 | 含义 | 示例 |
|--------|------|------|
| `==` | 等于 | `df.Age == 25` |
| `!=` | 不等于 | `df.Age != 25` |
| `<` | 小于 | `df.Age < 30` |
| `>` | 大于 | `df.Age > 30` |
| `<=` | 小于等于 | `df.Age <= 30` |
| `>=` | 大于等于 | `df.Age >= 30` |

### 4.2 多条件过滤

```python
# AND 条件：用 & 连接，每个条件必须加括号
df_result = df.filter(
    (df.Age < 10) & (df.TotalRooms > 1000)
)

# OR 条件：用 | 连接
df_result = df.filter(
    (df.Age < 10) | (df.Population > 5000)
)

# NOT 条件：用 ~
df_result = df.filter(~(df.Age == 25))
```

**常见错误**：
1. ❌ 不加括号：`df.filter(df.Age < 10 & df.Rooms > 1000)` → 运算符优先级错误
2. ❌ 用 `and`/`or`：`df.filter((df.Age < 10) and (df.Rooms > 1000))` → Python 内置运算符不支持
3. ✅ 正确写法：每个条件加括号 + 用 `&`/`|`/`~`

### 4.3 过滤结果处理

```python
# 方法一：直接 show
df.filter(df.Age <= 10).show()

# 方法二：赋值给新变量再操作
df_filtered = df.filter(df.Age <= 10)
df_filtered.show()
df_filtered.count()  # 查看符合条件的记录数
```

---

## 5) 数据类型转换（Type Casting）

### 5.1 为什么需要类型转换

- CSV 加载时如果不设 `inferSchema=True`，所有列都是 string
- 数值比较需要正确的数据类型（string 不能用 `<` / `>` 比较数值大小）
- 使用 `.dtypes` 检查当前类型

### 5.2 转换方法

```python
from pyspark.sql.types import FloatType, IntegerType

# 单列转换
df = df.withColumn("Age", df["Age"].cast(FloatType()))

# 批量转换多列
numeric_cols = ["lat", "lng", "pop", "lat_s", "lng_s"]
for col_name in numeric_cols:
    df = df.withColumn(col_name, df[col_name].cast(FloatType()))
```

**常用类型**：
- `FloatType()`：浮点数
- `IntegerType()`：整数
- `StringType()`：字符串
- `DoubleType()`：双精度浮点数

---

## 6) 列操作

### 6.1 查看列名

```python
df.columns  # 返回列名列表
```

### 6.2 选择特定列

```python
# 选择单列
df.select("Name").show()

# 选择多列
df.select("Name", "Age").show()
```

### 6.3 重命名列

```python
# withColumnRenamed(旧名, 新名)
df = df.withColumnRenamed("Occupation", "Job")
df = df.withColumnRenamed("Salary", "Income")
```

**场景**：加载的数据列名不直观时需要重命名

---

## 7) 数据清洗基础

### 7.1 数据清洗的重要性

教授强调：**在对数据做任何分析之前，必须先清洗数据**
- 常见问题：多余空格、引号、不一致的格式
- 例：CSV 中的城市名可能带多余空格或引号 → 导致过滤失败

### 7.2 常见清洗操作

```python
# 去除列值中的空格
from pyspark.sql.functions import trim
df = df.withColumn("City", trim(df["City"]))

# 替换特定字符
from pyspark.sql.functions import regexp_replace
df = df.withColumn("City", regexp_replace(df["City"], '"', ''))
```

### 7.3 课堂案例

教授演示了加载一个城市数据 CSV 文件：
- 发现列值含有多余引号和空格
- 导致过滤条件匹配不到数据
- **教训**：加载数据后先检查数据质量，再做分析

---

## 8) 课堂实践练习

### 练习内容

教授让学生 2 人一组完成以下任务：
1. 从网上下载一个样本 CSV 文件
2. 上传到 Google Colab
3. 加载为 PySpark DataFrame
4. 显示前 n 行记录
5. 打印列名和列数
6. 获取行数
7. 运行 `.describe()` 查看统计信息

### 关键发现

- 一些学生遇到 CSV 加载错误 → 需要正确设置 `header=True`
- 数据类型问题 → 需要 `inferSchema=True` 或手动 cast
- 数据不干净 → 需要清洗后才能正确过滤

---

## 9) Pandas vs PySpark 对比

| 特性 | Pandas | PySpark |
|------|--------|---------|
| **显示数据** | `print(df)` | `df.show()` |
| **前 n 行** | `df.head(n)` | `df.show(n)` |
| **行列数** | `df.shape` | `df.count()`, `len(df.columns)` |
| **数据类型** | `df.dtypes` | `df.dtypes` / `df.printSchema()` |
| **统计** | `df.describe()` | `df.describe().show()` |
| **计算规模** | 单机（内存限制） | 分布式（大数据） |
| **列重命名** | `df.rename(columns={})` | `df.withColumnRenamed()` |

---

## 10) 课堂 Q&A

### Q1: 能从 HDFS 加载数据吗？
**A**: 可以，只需要提供 HDFS 路径即可。课堂用 Google Colab 演示是因为方便，实际工作中数据通常来自 HDFS。

### Q2: 为什么 print(df) 不显示数据？
**A**: PySpark DataFrame 的 `print()` 只显示 schema 信息。必须用 `.show()` 才能看到数据内容。

### Q3: CSV 加载报错怎么办？
**A**: 检查以下几点：
1. 文件路径是否正确
2. 是否设置了 `header=True`
3. 文件是否已上传到 Colab 环境

### Q4: 为什么过滤条件不生效？
**A**: 可能原因：
- 数据类型不对（string 不能数值比较）→ 用 `.cast()` 转换
- 数据有多余空格/引号 → 需要先清洗

---

## 本周关键要点

1. **SparkSession 是一切的基础** — 必须先创建
2. **DataFrame 创建三种方式**：List、Pandas、CSV
3. **`.show()` 而非 `print()`** — PySpark 的显示方式
4. **过滤用 `&`/`|`/`~`** — 不是 `and`/`or`/`not`
5. **每个条件必须加括号** — 避免运算符优先级问题
6. **数据清洗先于分析** — 加载后先检查数据质量
7. **`header=True` 必须设置** — 否则第一行数据被当成列名

---

## 下周预告

Week03 将学习 **K-means 聚类算法**（无监督学习方法）。
