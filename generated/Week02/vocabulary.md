# Week 02: Vocabulary - Python & PySpark Fundamentals

## PySpark Core Concepts

| Term | Definition | Context/Example |
|------|------------|-----------------|
| **PySpark** | Python API for Apache Spark distributed computing engine | "PySpark lets us use Python to work with Spark" |
| **SparkSession** | Entry point to PySpark functionality; must be created before any operation | `spark = SparkSession.builder.appName("Demo").getOrCreate()` |
| **DataFrame** | Distributed collection of data organized into named columns | Core data structure in PySpark, like a distributed table |
| **Schema** | Structure definition of a DataFrame (column names + data types) | `df.printSchema()` shows the schema |
| **Builder Pattern** | Chain of method calls to configure SparkSession | `.builder.appName().getOrCreate()` |
| **getOrCreate()** | Creates new SparkSession or returns existing one | Prevents duplicate sessions |

---

## DataFrame Creation

| Term | Definition | Context |
|------|------------|---------|
| **createDataFrame()** | Method to create DataFrame from Python data structures | `spark.createDataFrame(data, columns)` |
| **List of Tuples** | Python data format for manual DataFrame creation | `[("Alice", 25), ("Bob", 30)]` |
| **Dictionary** | Python key-value structure; keys become column names in Pandas | `{"Name": ["Alice", "Bob"], "Age": [25, 30]}` |
| **CSV (Comma-Separated Values)** | Text file format for tabular data | Most common data loading format in the course |
| **Header** | First row of CSV containing column names | `header=True` to treat first row as column names |
| **inferSchema** | Automatically detect data types when loading CSV | `inferSchema=True` avoids all columns being string |
| **Pandas DataFrame** | In-memory Python data structure from pandas library | Can convert to PySpark DataFrame via `spark.createDataFrame(pd_df)` |

---

## Data Display & Inspection

| Term | Definition | Context |
|------|------------|---------|
| **show()** | PySpark method to display DataFrame contents | `df.show()` or `df.show(5)` for first 5 rows |
| **head()** | Pandas method to display first n rows | PySpark equivalent is `df.show(n)` |
| **count()** | Returns number of rows in DataFrame | `df.count()` replaces Pandas `len(df)` |
| **columns** | Property returning list of column names | `df.columns` returns `['Name', 'Age', ...]` |
| **dtypes** | Property returning list of (column_name, type) tuples | `df.dtypes` shows `[('Age', 'int'), ...]` |
| **printSchema()** | Displays formatted tree of column names and types | More readable than `dtypes` |
| **describe()** | Returns statistical summary (count, mean, stddev, min, max) | `df.describe().show()` — note: returns a DataFrame |

---

## Data Filtering

| Term | Definition | Context |
|------|------------|---------|
| **filter()** | Select rows matching given condition | `df.filter(df.Age > 25)` |
| **where()** | Alias for filter, identical functionality | `df.where(df.Age > 25)` same as filter |
| **Comparison Operators** | `==`, `!=`, `<`, `>`, `<=`, `>=` for conditions | `df.Age <= 10` |
| **Logical AND (`&`)** | Combine conditions where both must be true | `(df.Age < 30) & (df.Salary > 50000)` |
| **Logical OR (`\|`)** | Combine conditions where either can be true | `(df.Age < 25) \| (df.Age > 50)` |
| **Logical NOT (`~`)** | Negate a condition | `~(df.City == "Toronto")` |
| **Operator Precedence** | `&` has higher priority than `<`/`>` in Python | Must use parentheses around each condition |

---

## Data Type Conversion

| Term | Definition | Context |
|------|------------|---------|
| **cast()** | Convert column to different data type | `df["Age"].cast(IntegerType())` |
| **withColumn()** | Add or replace a column in DataFrame | `df.withColumn("Age", df["Age"].cast(FloatType()))` |
| **FloatType** | 32-bit floating point data type | `from pyspark.sql.types import FloatType` |
| **IntegerType** | 32-bit integer data type | For whole numbers |
| **StringType** | Text/string data type | Default type when `inferSchema=False` |
| **DoubleType** | 64-bit floating point data type | Higher precision than FloatType |

---

## Column Operations

| Term | Definition | Context |
|------|------------|---------|
| **select()** | Choose specific columns from DataFrame | `df.select("Name", "Age").show()` |
| **withColumnRenamed()** | Rename a column | `df.withColumnRenamed("Salary", "Income")` |
| **Column** | Single named series of data in a DataFrame | Like a column in a database table |

---

## Data Cleaning

| Term | Definition | Context |
|------|------------|---------|
| **Data Cleaning** | Process of fixing or removing incorrect/inconsistent data | "First step before any analysis" |
| **trim()** | Remove leading/trailing whitespace from strings | `from pyspark.sql.functions import trim` |
| **regexp_replace()** | Replace string patterns using regex | Remove extra quotes, special characters |
| **Whitespace** | Extra spaces in data causing matching failures | Common issue when loading CSV files |
| **NULL / NaN** | Missing or undefined values | Need special handling (fillna, dropna) |

---

## Python Basics (Review)

| Term | Definition | Context |
|------|------------|---------|
| **import** | Load external library or module | `import pandas as pd` |
| **Alias (as)** | Shorthand name for imported module | `pd` for pandas, `spark` for SparkSession |
| **Tuple** | Immutable ordered collection | `("Alice", 25, "Engineer")` |
| **List** | Mutable ordered collection | `[1, 2, 3]` or `["a", "b", "c"]` |
| **Dictionary (dict)** | Key-value pair collection | `{"name": "Alice", "age": 25}` |
| **for loop** | Iterate over a collection | Used for batch type conversion |

---

## Environment & Tools

| Term | Definition | Context |
|------|------------|---------|
| **Google Colab** | Cloud-based Jupyter notebook environment | Used for classroom demonstrations |
| **HDFS** | Hadoop Distributed File System for big data storage | Production data source for PySpark |
| **Apache Spark** | Distributed computing framework for big data | PySpark is its Python interface |
| **Jupyter Notebook** | Interactive computing environment | `.ipynb` files for code + documentation |

---

## Professor's Key Phrases

| Phrase | Meaning |
|--------|---------|
| "If you don't create a session, you can't run any code" | SparkSession is mandatory first step |
| "Always use `.show()`, not `print()`" | PySpark display convention |
| "Clean your data first, then apply conditions" | Data quality before analysis |
| "Header equals true is necessary" | CSV loading requirement |
| "This one should be same as this" — about column lengths | Dictionary values must have equal length |
