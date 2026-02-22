# CSCI 6886 Big Data Analytics — Midterm 复习计划 + AI 提示词

> **课程**: CSCI 6886 V1 — Big Data Analytics (Spring 2026)
> **覆盖范围**: Week01–Week05（Midterm 考试范围）
>
> **Midterm 考试信息**:
> | 项目 | 详情 |
> |------|------|
> | **日期** | Feb 23, 2026 |
> | **格式** | ~25 道 MCQ |
> | **范围** | Week01–Week05 所有授课内容 |
>
> **Week01-05 实际授课内容**:
> | Week | 内容 |
> |------|------|
> | Week01 | Big Data 概论 (3V, Hadoop, Spark) |
> | Week02 | PySpark 基础 (SparkSession, DataFrame, filter) |
> | Week03 | K-means 聚类 (SSE, Elbow, 层次聚类) |
> | Week04 | PySpark 操作复习 (fillna, Join, GroupBy) |
> | Week05 | Decision Trees + Ensemble (Entropy, IG, Bagging/Boosting) |

---

## 一、复习计划（按 Midterm MCQ 优先级排序）

### Step 1: Entropy & Information Gain 手算（教授反复强调 — MCQ 必考!）

**看什么**:
- `materials/slides/Decision tree_Examples.pdf` — 决策树例题
- `materials/slides/Lecture 03-Decision Trees.pptx`
- `generated/Week05/notes.md`
- `generated/Week05/Reminders.md` — 公式 + 常见错误

**做什么**:
1. 背公式：H(Y) = -Σpᵢlog₂(pᵢ)，IG(Y,X) = H(Y) - H(Y|X)
2. 做 4-8 个样本的 Entropy 手算练习
3. 记住 log 值：log₂(1)=0, log₂(0.5)=-1, log₂(0.25)=-2
4. 用 AI 生成新题练习（Prompt 2）

**关键公式**:
```
Entropy:              H(Y) = -Σ pᵢ log₂(pᵢ)
Conditional Entropy:  H(Y|X) = Σ p(x) · H(Y|X=x)
Information Gain:     IG(Y, X) = H(Y) - H(Y|X)
Variance Reduction:   VR(Y, X) = Var(Y) - Var(Y|X)  (回归树)
```

**MCQ 常考陷阱**:
- Entropy ≥ 0，二分类最大 = 1，纯数据 = 0
- 条件 Entropy 要按子集比例加权
- 选 root node: 最高 IG
- 分类用 Entropy，回归用 Variance Reduction

---

### Step 2: Bagging vs Boosting 对比（MCQ 高频!）

**看什么**:
- `generated/Week05/notes.md`
- `generated/Week05/Reminders.md`

**必背对比表**:

| | Bagging | Boosting |
|---|---------|----------|
| 训练顺序 | 并行 (Parallel) | 串行 (Sequential) |
| 模型独立? | 是 | 否 |
| 采样方式 | Bootstrap 随机 | 加权（关注错误） |
| 模型复杂度 | 中等深度 | 弱学习器 (depth=1) |
| 主要优势 | 降低方差 (Variance) | 降低偏差 (Bias) |
| 代表算法 | Random Forest | AdaBoost, XGBoost |

**关键数字**: Random Forest 每棵树用 **√p** 个特征，AdaBoost 弱学习器 **depth=1**

**MCQ 常考**:
- 过拟合识别: Train 高 + Test 低
- Bagging 降 Variance, Boosting 降 Bias（这个最容易记混!）
- αₜ = ½ ln((1-εₜ)/εₜ) — AdaBoost 权重公式

---

### Step 3: K-means + 层次聚类（Quiz#1 真题同类型 — MCQ 必考!）

**看什么**:
- `materials/quizzes/Quiz-Big data _Fall 2025_G1-Solutions.pdf` — Quiz#1 真题+解答
- `materials/slides/Lecture 02-clustering(1).pptx`
- `materials/handouts/hierarchical_vs_kmeans.ipynb`
- `generated/Week03/notes.md`

**K-means 核心概念**（MCQ 必考）:
- 算法流程：初始化质心 → 分配数据点 → 更新质心 → 重复直到收敛
- SSE (Sum of Squared Errors)：评估聚类质量
- Elbow Method：选择最佳 K 值
- K-means++：更好的初始化（避免局部最优）
- **凸形限制**：K-means 对非凸形簇效果差

**K-means 手算流程** (MCQ 可能考概念):
```
数据: A(2,3), B(3,3), C(8,7)   初始质心: C₁=(2,3), C₂=(8,7)

Step 1: 计算距离
  d(A,C₁) = √((2-2)²+(3-3)²) = 0
  d(A,C₂) = √((2-8)²+(3-7)²) = √(36+16) = √52 ≈ 7.21
  → A 分到 C₁

Step 2: 分配结果
  C₁ = {A, B},  C₂ = {C}

Step 3: 更新质心
  C₁_new = ((2+3)/2, (3+3)/2) = (2.5, 3)
  C₂_new = (8, 7)
```

**层次聚类关键概念**:
- Linkage 类型：Single / Complete / Average / **Centroid**
- Dendrogram：合并过程的树状图，高度 = 合并时的距离
- 合并后 Centroid Linkage：重新算质心再算距离

---

### Step 4: PySpark 操作概念题（MCQ 必考!）

**看什么**:
- `materials/handouts/PySpark_Fundamentals.ipynb`
- `materials/handouts/Pyspark_Fundamentals_2.ipynb`
- `generated/Week02/notes.md`
- `generated/Week04/notes.md`

**MCQ 重点概念**:
- `SparkSession` 是入口点（不是 SparkContext）
- `filter` 多条件用 `&` / `|`（不是 `and` / `or`），每个条件加括号
- `header=True`, `inferSchema=True` 读 CSV 的参数
- `fillna()` 处理缺失值
- Join 类型：inner, left, right, full（MCQ 考语义区别）
- `groupBy().agg()` 聚合操作

**代码模板**（理解概念，MCQ 可能考输出）:
```python
# SparkSession 创建
from pyspark.sql import SparkSession
spark = SparkSession.builder.appName("App").getOrCreate()

# 多条件过滤（括号 + & 必须!）
filtered_df = df.filter((df.amount > 100) & (df.category != "Grocery"))

# GroupBy + Agg
from pyspark.sql.functions import avg, max
agg_df = df.groupBy("category").agg(
    avg("amount").alias("avg_amount"),
    max("amount").alias("max_amount")
)
```

---

### Step 5: Big Data 基础概念（MCQ 基础分!）

**看什么**:
- `materials/slides/Lecture 01-intro.pdf`
- `generated/Week01/Week01-MindMap.md`

**必记概念**:
- **3V**：Volume（量大）, Velocity（速度快）, Variety（类型多）
- **Hadoop 生态**：HDFS（存储）、MapReduce（计算）、YARN（资源管理）
- **Spark vs MapReduce**：Spark 内存计算，快 ~100 倍；Lazy evaluation
- **MapReduce 模型**：Map → Shuffle → Reduce
- **RDD vs DataFrame**：DataFrame 有 schema，优化更好
- **Spark 组件**：SparkSQL, MLlib, Streaming, GraphX

---

## 二、文件索引

### Midterm 相关资料

| 文件 | 内容 |
|------|------|
| `generated/Week01/Week01-MindMap.md` | Big Data 概念思维导图 |
| `generated/Week02/notes.md` | PySpark 基础：SparkSession + DataFrame + 过滤 |
| `generated/Week03/notes.md` | K-means 聚类：SSE + Elbow + K-means++ + 层次聚类 |
| `generated/Week04/notes.md` | PySpark 操作复习：过滤 + fillna + Join + GroupBy |
| `generated/Week05/notes.md` | 决策树 + Entropy + IG + Random Forest + AdaBoost |

### 考试重点 & 常见错误

| 文件 | 内容 |
|------|------|
| `generated/Week02/Reminders.md` | PySpark 常见错误（括号、&/and、header） |
| `generated/Week03/Reminders.md` | K-means 关键概念（Elbow、凸/非凸、收敛） |
| `generated/Week04/Reminders.md` | PySpark 进阶错误（fillna、Join、alias） |
| `generated/Week05/Reminders.md` | Entropy + IG + Bagging/Boosting + 所有公式 |

### 课程幻灯片

| 文件 | 内容 |
|------|------|
| `materials/slides/Lecture 01-intro.pdf` | Week01：大数据入门 + Hadoop + Spark |
| `materials/slides/CSCI 6886 V1_1 -Big Data analytics.pdf` | 课程概览 |
| `materials/slides/Lecture 02-clustering(1).pptx` | Week03：K-means 聚类 |
| `materials/slides/Lecture 03-Decision Trees.pptx` | Week05：决策树 + 集成学习 |
| `materials/slides/Decision tree_Examples.pdf` | Week05：决策树例题 |

### Jupyter Notebooks

| 文件 | 内容 |
|------|------|
| `materials/handouts/Python_Fundamentals_for_AI (2).ipynb` | Python 基础复习 |
| `materials/handouts/PySpark_Fundamentals.ipynb` | PySpark 入门 |
| `materials/handouts/Pyspark_Fundamentals_2.ipynb` | PySpark 进阶操作 |
| `materials/handouts/hierarchical_vs_kmeans.ipynb` | 层次聚类 vs K-means（含图表） |
| `materials/handouts/Decision_Tree_example.ipynb` | 决策树代码示例 |

### 往年真题（参考，非 Midterm 范围）

> **注意**: 以下 Quiz 是往届 Fall 2025 的考试。Quiz#1 的题型（PySpark + K-means 手算）与 Midterm MCQ 内容有重叠，可参考概念。Quiz#2 是 Neural Network + SVD，**不在 Midterm 范围内**。

| 文件 | 内容 | Midterm 相关? |
|------|------|:---:|
| `materials/quizzes/Quiz-Big data _Fall 2025_G1-Solutions.pdf` | Quiz#1 G1 + 答案: PySpark 代码 + K-means 手算 | 概念相关 |
| `materials/quizzes/Quiz-Big data _Fall 2025_G2 - Solutions.pdf` | Quiz#1 G2 + 答案: 同上，不同数据 | 概念相关 |
| `materials/quizzes/Quiz2-Big data _Fall 2025_G1.pdf` | Quiz#2 G1: 神经网络前向/反向传播 + SVD MCQ | **不相关** |
| `materials/quizzes/Quiz2-Big data _Fall 2025_G2.pdf` | Quiz#2 G2: 同上，不同权重矩阵 | **不相关** |

---

## 三、AI 提示词（直接复制给 AI）

### Prompt 0: 初始化（先喂这个）

```
我正在准备 CSCI 6886 Big Data Analytics 的 Midterm 考试（Feb 23, ~25道MCQ）。

Midterm 考试范围（Week01-05 授课内容）:
1. Week01: Big Data 简介 (3V, Hadoop, Spark vs MapReduce)
2. Week02: Python & PySpark 基础 (SparkSession, DataFrame, 过滤, 类型转换)
3. Week03: K-means 聚类 (SSE, Elbow Method, K-means++, 层次聚类)
4. Week04: PySpark DataFrame 操作 (多条件过滤, fillna, Join, GroupBy+Agg)
5. Week05: 决策树 & 集成学习 (Entropy, Information Gain, Bagging/Boosting)

注意: Neural Networks, SVD, CUR, Gradient Descent 等内容不在 Midterm 范围内。

请用苏格拉底式提问法帮我复习。规则：
1. 一次只问一个问题
2. 不要直接给答案，通过提示引导我思考
3. 如果我答错了，告诉我哪里错了，再给我一次机会
4. 如果我答对了，追问一个更深的相关问题
5. 每答完一组问题，给我打分并指出薄弱点
```

---

### Prompt 1: Entropy & Information Gain 手算

```
现在复习 Entropy 和 Information Gain。请出一道题：

给定一个小数据集（6个样本，2个特征，二分类），要求：
(a) 计算总 Entropy H(Y)
(b) 对每个特征计算条件 Entropy H(Y|X)
(c) 计算 Information Gain
(d) 确定 root node（最高 IG）

一步步引导我做。

关键公式：
- H(Y) = -Σ pᵢ log₂(pᵢ)
- H(Y|X) = Σ p(x) · H(Y|X=x)
- IG(Y, X) = H(Y) - H(Y|X)

常用 log 值：log₂(0.5)=-1, log₂(0.25)=-2, log₂(1/3)≈-1.585, log₂(2/3)≈-0.585
```

---

### Prompt 2: Bagging vs Boosting 对比

```
请用苏格拉底式提问考我 Bagging vs Boosting。出 5 个判断题 + 2 个简答题。

必须覆盖：
- 并行 vs 串行
- 降方差 vs 降偏差
- Random Forest: √p 特征规则
- AdaBoost: depth=1, 权重公式 αₜ = ½ln((1-εₜ)/εₜ)
- 过拟合识别: Train高+Test低
```

---

### Prompt 3: K-means + 层次聚类概念

```
现在复习聚类算法概念。请出 10 个 MCQ，覆盖：

K-means 相关 (6题):
- 算法步骤顺序
- K-means 对什么形状的簇最有效？(凸形)
- Elbow Method 的目标（SSE vs K 的拐点）
- K-means++ 解决什么问题？（初始化敏感性）
- 什么时候 K-means 收敛？
- SSE 随着 K 增大的变化趋势

层次聚类 (4题):
- Centroid Linkage vs Single Linkage 区别
- Dendrogram 怎么读
- 自底向上 (Agglomerative) vs 自顶向下 (Divisive)
- 合并后需要重新计算什么？

先出全部 10 题 → 我做完 → 你批改 + 解释
```

---

### Prompt 4: PySpark 概念题

```
现在复习 PySpark。请出 8 个 MCQ 模拟 Midterm，覆盖：

基础 (3题):
- SparkSession vs SparkContext
- DataFrame vs RDD
- header=True 和 inferSchema=True 的作用

操作 (5题):
- filter 中 & vs and 的区别
- 什么时候需要括号？
- fillna() 的参数
- Join 类型的语义区别 (inner/left/right/full)
- groupBy().agg() 的用法

先出全部 8 题 → 我做完 → 你批改 + 解释
```

---

### Prompt 5: MCQ 模拟测试（25 题 — 模拟 Midterm!）

```
请给我出 25 道 MCQ，完全模拟 Big Data Analytics Midterm。每题 4 个选项。

题目分配（只覆盖 Week01-05 授课内容）：
- Big Data 基础 (4题): 3V、Hadoop vs Spark、MapReduce、RDD vs DataFrame
- PySpark (6题): SparkSession、filter语法、& vs and、header/inferSchema、Join类型、GroupBy/Agg
- K-means 聚类 (5题): 算法步骤、Elbow Method、K-means++、凸形限制、SSE
- 层次聚类 (2题): Linkage 类型、Dendrogram
- Decision Tree (4题): Entropy 计算概念、IG 选 root、分类 vs 回归树、停止条件
- Ensemble (4题): Bagging vs Boosting、Random Forest √p、AdaBoost stump、降方差 vs 降偏差

注意: 不要出 Neural Network、SVD、CUR、Gradient Descent 的题目!

规则：先出全部 25 题 → 我做完 → 你批改 + 解释 + 薄弱点分析
```

---

### Prompt 6: 薄弱点诊断 + 针对性出题

```
我刚做完了 CSCI 6886 Big Data Analytics Midterm 的复习，以下是我的自测结果：

[在这里填写你的情况，例如：]
- Entropy: 公式能记住，但条件 Entropy 的加权容易算错
- Bagging vs Boosting: 总是记混谁降方差谁降偏差
- K-means: 概念清楚，但 K-means++ 和普通 K-means 区别不够清晰
- PySpark: 基本操作会，但 Join 类型语义容易混
- Big Data: 3V 记得，但 Hadoop 各组件功能分不清

请根据薄弱点：
1. 用最简洁的方式理清概念
2. 针对每个薄弱点出 2 道 MCQ
3. 苏格拉底式引导
```

---

### Prompt 7: 考前最后冲刺

```
CSCI 6886 Big Data Analytics Midterm 明天考了（~25道MCQ，Week01-05）。请帮我做考前冲刺：

1. 列出所有必须记住的公式（不要解释，直接列）
2. 列出 5 个最容易犯的错误
3. 出 20 个闪电问答（每题一句话回答）
4. 考试策略建议（时间分配、做题顺序）

要覆盖：
- Big Data 基础 (3V, Hadoop, Spark)
- PySpark (SparkSession, filter, groupBy, agg, Join)
- K-means (Euclidean, centroid update, Elbow, K-means++)
- 层次聚类 (Linkage, Dendrogram)
- Entropy / Information Gain
- Bagging vs Boosting (Random Forest, AdaBoost)

注意: 不要出 Neural Network、SVD、CUR 的内容!

格式要求：简洁、直接、不废话。
```

---

## 四、常见错误速查（考前必看）

### Entropy & Information Gain
- Entropy **≥ 0**, 二分类最大 = **1**, 纯数据 = **0**
- 条件 Entropy 要**按子集比例加权**: H(Y|X) = Σ (|Sₓ|/|S|) · H(Y|X=x)
- 选 root: **最高 IG**（不是最低 Entropy）
- 分类用 **Entropy**，回归用 **Variance Reduction**
- log₂(0) 不存在 — 0·log₂(0) 定义为 0

### Bagging vs Boosting
- Bagging **并行**, Boosting **串行**（最基础的区分!）
- Bagging 降 **Variance**, Boosting 降 **Bias**（记忆: Ba**g** = Variance, Boo**s**t = Bias）
- Random Forest: **√p** 个特征, AdaBoost: **depth=1** (decision stump)
- 过拟合 = Train accuracy 高但 Test accuracy 低

### K-means + 层次聚类
- 欧式距离**别忘开根号**: d = √(Σ(xₖ-yₖ)²)
- 质心更新 = **所有点的均值**
- K-means 对**凸形簇**效果好，非凸形（如月牙）效果差
- K-means++ 解决**初始化敏感性**问题
- Elbow Method: SSE 下降变缓的拐点
- 层次聚类 Centroid Linkage: 合并后**重新算质心**再算距离
- Dendrogram 高度 = **合并时的距离**

### PySpark
- **第一行**: `from pyspark.sql import SparkSession` 别忘
- 用 **`&`/`|`/`~`**（不是 `and`/`or`/`not`）
- 每个条件**必须加括号**: `(df.amount > 100) & (df.category != "Grocery")`
- **`.show()`** 别忘！不写不显示
- agg 用 **`.alias()`** 命名
- `header=True` 和 `inferSchema=True` 读 CSV 时常用参数
- Join 默认是 **inner join**

### Big Data 基础
- 3V: **Volume** (大量), **Velocity** (快速), **Variety** (多样)
- HDFS 是**存储**, MapReduce 是**计算**, YARN 是**资源管理**
- Spark **内存计算** vs MapReduce **磁盘计算**
- Spark 使用 **Lazy Evaluation**（transformation 不立即执行）

---

## 五、必背公式清单

```
=== Decision Tree ===
Entropy:              H(Y) = -Σ pᵢ log₂(pᵢ)
Conditional Entropy:  H(Y|X) = Σ p(x) · H(Y|X=x)
Information Gain:     IG(Y, X) = H(Y) - H(Y|X)
Variance Reduction:   VR(Y, X) = Var(Y) - Var(Y|X)

=== Ensemble ===
AdaBoost Weight:      αₜ = ½ ln((1-εₜ)/εₜ)
Random Forest:        features_per_tree = √p

=== Clustering ===
K-means SSE:          SSE = Σ Σ ||xᵢ - centerⱼ||²
Euclidean Distance:   d(x,y) = √(Σ(xₖ-yₖ)²)
Centroid Update:      center = (1/|C|) Σxᵢ

=== PySpark ===
filter:               df.filter((col1 > val) & (col2 != val))
groupBy:              df.groupBy("col").agg(avg("val").alias("name"))
```

---

## 附录：后续考试预告

> 以下内容**不在 Midterm 范围内**，将在后续 Quiz#2 和 Final 考试中出现：
>
> | 主题 | 预期考试 | 分值参考 (Fall 2025) |
> |------|---------|---------------------|
> | Neural Network 前向/反向传播 | Quiz#2 | 45/50 分 |
> | SVD / CUR 矩阵分解 | Quiz#2 MCQ + Final 计算题 | 重点 |
> | Dimensionality Reduction | Final | 4 道计算题之一 |
>
> 往年 Quiz#2 真题在 `materials/quizzes/Quiz2-*.pdf`，可提前了解题型但 Midterm 不考。
