# Week 04: Vocabulary — PySpark DataFrame Operations

> Key terms from Week04 review session on PySpark DataFrame operations.

---

## Core Concepts

| Term | Definition | Context/Example |
|------|------------|-----------------|
| **DataFrame** | Distributed collection of data organized into named columns | Core PySpark data structure, like a distributed table |
| **SparkSession** | Entry point to PySpark functionality; must be created first | `spark = SparkSession.builder.appName("App").getOrCreate()` |
| **Schema** | Structure of DataFrame defining column names and data types | `df.printSchema()` shows schema tree |
| **Row** | Single record in a DataFrame | Each tuple in `createDataFrame` becomes a Row |
| **Column** | Named series of values in a DataFrame | `df["Age"]` or `df.Age` |
| **RDD (Resilient Distributed Dataset)** | Low-level distributed data structure underlying DataFrame | DataFrame is built on top of RDD |

---

## Data Loading

| Term | Definition | Context |
|------|------------|---------|
| **CSV (Comma-Separated Values)** | Text file format for tabular data | `spark.read.csv("file.csv")` |
| **header** | Parameter to treat first row as column names | `header=True` is essential |
| **inferSchema** | Automatically detect column data types | `inferSchema=True` avoids all-string columns |
| **createDataFrame()** | Method to create DataFrame from Python data | `spark.createDataFrame(data, columns)` |
| **read** | SparkSession's data reading API | `spark.read.csv()`, `spark.read.json()` |

---

## Filtering & Conditions

| Term | Definition | Context |
|------|------------|---------|
| **filter()** | Select rows matching given condition | `df.filter(df["Age"] > 25)` |
| **where()** | Alias for filter(), identical functionality | `df.where(df["Age"] > 25)` |
| **Comparison Operators** | `==`, `!=`, `<`, `>`, `<=`, `>=` for row conditions | `df["Price"] >= 100` |
| **Logical AND (`&`)** | Both conditions must be true | `(df["A"] > 5) & (df["B"] < 10)` |
| **Logical OR (`\|`)** | Either condition can be true | `(df["A"] > 5) \| (df["B"] < 10)` |
| **Logical NOT (`~`)** | Negate a condition | `~(df["Age"] == 25)` |
| **Operator Precedence** | `&` has higher priority than `<`/`>` in Python | Must use parentheses around each condition |
| **Boolean Expression** | Condition that evaluates to True/False for each row | Building block for filter/where |

---

## Missing Values

| Term | Definition | Context |
|------|------------|---------|
| **NULL** | Missing or undefined value in DataFrame cell | PySpark's representation of missing data |
| **NaN (Not a Number)** | Special floating-point value for undefined results | Sometimes used interchangeably with NULL |
| **fillna()** | Replace NULL values with specified values | `df.fillna(0)` or `df.fillna({"col": val})` |
| **dropna()** | Remove rows containing NULL values | `df.dropna()` removes any row with NULL |
| **isNull()** | Check if column value is NULL | `df.filter(df["Age"].isNull())` |
| **isNotNull()** | Check if column value is not NULL | `df.filter(df["Age"].isNotNull())` |
| **Mean Imputation** | Replace missing values with column mean | Common strategy for numerical columns |
| **Median Imputation** | Replace missing values with column median | More robust to outliers than mean |

---

## Joins

| Term | Definition | Context |
|------|------------|---------|
| **Join** | Combining two DataFrames based on common column(s) | `df1.join(df2, on="ID", how="inner")` |
| **Inner Join** | Returns only rows with matching keys in both DataFrames | Default join type; smallest result set |
| **Left Join** | Returns all rows from left DataFrame + matching right rows | NULLs for unmatched right rows |
| **Right Join** | Returns all rows from right DataFrame + matching left rows | NULLs for unmatched left rows |
| **Outer Join (Full)** | Returns all rows from both DataFrames | NULLs for unmatched on either side |
| **Join Key** | Column(s) used to match rows between DataFrames | `on="ID"` or `on=["ID", "Date"]` |
| **Cross Join** | Cartesian product of two DataFrames | Every row × every row (use with caution) |

---

## Aggregation

| Term | Definition | Context |
|------|------------|---------|
| **GroupBy** | Grouping rows by one or more columns for aggregation | `df.groupBy("Gender")` |
| **agg()** | Apply aggregation functions to grouped data | `.agg(avg("Age").alias("AvgAge"))` |
| **avg() / mean()** | Calculate average of a column | `avg("Salary")` |
| **sum()** | Calculate sum of a column | `sum("Revenue")` |
| **count()** | Count number of rows | `count("*")` for all rows |
| **max()** | Find maximum value | `max("Score")` |
| **min()** | Find minimum value | `min("Price")` |
| **stddev()** | Calculate standard deviation | `stddev("Value")` |
| **alias()** | Rename a column or aggregation result | `avg("Age").alias("AvgAge")` |
| **Aggregation Function** | Function that reduces group of values to single value | avg, sum, count, max, min |

---

## Column Operations

| Term | Definition | Context |
|------|------------|---------|
| **select()** | Choose specific columns from DataFrame | `df.select("Name", "Age")` |
| **withColumn()** | Add or replace a column | `df.withColumn("New", df["A"] + df["B"])` |
| **withColumnRenamed()** | Rename an existing column | `df.withColumnRenamed("old", "new")` |
| **drop()** | Remove a column from DataFrame | `df.drop("unwanted_col")` |
| **cast()** | Convert column to different data type | `df["Age"].cast(IntegerType())` |
| **col()** | Reference a column by name | `from pyspark.sql.functions import col` |

---

## Data Inspection

| Term | Definition | Context |
|------|------------|---------|
| **show()** | Display DataFrame contents in tabular format | `df.show()` or `df.show(10)` |
| **printSchema()** | Display formatted tree of column types | Shows column name + data type hierarchy |
| **describe()** | Return statistical summary of DataFrame | Returns count, mean, stddev, min, max |
| **count()** | Return total number of rows | `df.count()` |
| **columns** | Property returning list of column names | `df.columns` → `['Name', 'Age', ...]` |
| **dtypes** | Property returning list of (name, type) tuples | `df.dtypes` → `[('Age', 'int'), ...]` |
| **head()** | Return first n rows as list of Row objects | `df.head(5)` (returns Python objects) |
| **first()** | Return first row | `df.first()` |
| **collect()** | Return all rows as list (use carefully!) | `df.collect()` loads everything to driver |
| **truncate** | Parameter to control text truncation in show() | `df.show(truncate=False)` |

---

## PySpark Functions Module

| Term | Definition | Context |
|------|------------|---------|
| **pyspark.sql.functions** | Module containing built-in functions | `from pyspark.sql.functions import avg, sum` |
| **pyspark.sql.types** | Module containing data type definitions | `from pyspark.sql.types import IntegerType` |
| **lit()** | Create a column with literal value | `df.withColumn("const", lit(100))` |
| **when()** | Conditional expression (like IF-ELSE) | `when(df["A"] > 5, "high").otherwise("low")` |
| **trim()** | Remove leading/trailing whitespace | Data cleaning function |

---

## Professor's Key Phrases

| Phrase | Meaning |
|--------|---------|
| "每个条件必须加括号" | Parentheses around each condition in multi-filter |
| "用 `&` 不是 `and`" | Use bitwise operators for DataFrame conditions |
| "用 alias 给聚合结果命名" | Always name aggregation results |
| "这是回顾课" | Review session to solidify Week02 basics |
| "学生演示代码" | Students demo while professor guides |

---

## 🔥 High-Frequency Exam Terms (Study These!)

1. **filter / where** ⭐⭐⭐
2. **fillna** ⭐⭐⭐
3. **join (inner/left/right/outer)** ⭐⭐⭐
4. **groupBy + agg** ⭐⭐⭐
5. **alias** ⭐⭐
6. **Operator Precedence (括号)** ⭐⭐
7. **header / inferSchema** ⭐⭐
8. **select / withColumn** ⭐
9. **describe** ⭐
10. **cast** ⭐

⭐⭐⭐ = 必考（代码题或概念题）
⭐⭐ = 重要（定义或比较）
⭐ = 了解即可
