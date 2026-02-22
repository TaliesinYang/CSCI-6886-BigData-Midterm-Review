# Week 04 PySpark DataFrame Operations

## DataFrame 创建

### 从 CSV 加载
- spark.read.csv()
- header=True（必须）
- inferSchema=True

### 手动创建
- list of tuples + columns
- spark.createDataFrame()

## 数据过滤

### 单条件
- filter() 或 where()
- 比较运算符：== != < > <= >=

### 多条件
- AND：(cond1) & (cond2)
- OR：(cond1) | (cond2)
- NOT：~(cond)
- 每个条件必须加括号

### 常见错误
- 不加括号 → 优先级错误
- 用 and/or → 不支持 Column
- 类型不匹配 → 先 cast

## 缺失值处理

### fillna 方法
- 固定值：fillna(0)
- 字典：fillna({"col": val})
- 均值：先 avg() 再 fillna

### 选择策略
- 分布对称 → 均值
- 有异常值 → 中位数
- 类别列 → 众数

## DataFrame 合并

### Join 类型
- inner：只保留匹配
- left：保留左表全部
- right：保留右表全部
- outer：保留全部

### 使用场景
- inner：只要交集
- left：以主表为准（最常用）
- outer：完整视图

## 分组聚合

### groupBy + agg
- 单列 / 多列分组
- 多个聚合函数

### 常用函数
- avg()：平均值
- sum()：求和
- count()：计数
- max() / min()：最大/最小

### alias
- 必须给聚合结果命名
- .alias("ColumnName")

## 课程资源

### 笔记
- [[Week04/notes|完整笔记]]
- [[Week04/vocabulary|术语表]]
- [[Week04/qa-summary|QA总结]]
- [[Week04/Reminders|重点提醒]]
