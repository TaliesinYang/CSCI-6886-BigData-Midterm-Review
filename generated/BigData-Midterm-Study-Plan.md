# CSCI 6886 Big Data Analytics — Midterm 复习计划 + AI 提示词

> **考试日期**: 2026-02-23 (周日)
> **覆盖范围**: Week01–Week05
> **格式**: TBD（教授会通过邮件发送样题）

---

## 一、复习计划（按优先级排序）

### Step 1: Entropy & Information Gain 手算 (最高优先级 — 教授反复强调)

**看什么**:
- `materials/slides/Decision tree_Examples.pdf` — 决策树例题 PDF
- `materials/slides/Lecture 03-Decision Trees.pptx` — 决策树完整幻灯片
- `materials/handouts/Decision_Tree_example.ipynb` — 决策树代码示例
- `generated/Week05/notes.md` — 决策树与集成学习完整笔记
- `generated/Week05/Reminders.md` — 考试重点 + 常见错误

**做什么**:
1. 背公式：H(Y) = -Σpᵢlog₂(pᵢ)，IG(Y,X) = H(Y) - H(Y|X)
2. 做 4-8 个样本的 Entropy 手算练习（5分钟内完成）
3. 做 Information Gain 计算（确定 root node）
4. 记住 log 值：log₂(1)=0, log₂(0.5)=-1, log₂(0.25)=-2
5. 用 AI 生成新题练习（复制下面的 Prompt 1）

**常见陷阱**:
- Entropy ≥ 0（结果不可能是负数）
- 二分类最大 Entropy = 1（50-50），三分类最大 ≈ 1.58
- 分类用 Entropy，回归用 Variance Reduction（别搞混）

---

### Step 2: Decision Tree 构建 + Bagging vs Boosting

**看什么**:
- `generated/Week05/notes.md` — Bagging vs Boosting 详细对比
- `generated/Week05/Reminders.md` — 常见错误 #3-#7

**做什么**:
1. 给定 IG 值，画出决策树（选最高 IG 的特征作为 root）
2. 默写 Bagging vs Boosting 对比表（并行/串行、独立/依赖、减方差/减偏差）
3. 记住：Random Forest 每棵树用 √p 个特征
4. 记住：AdaBoost 弱学习器 depth=1（stump）
5. 理解过拟合识别：Train高+Test低 = Overfitting

**必背对比表**:

| | Bagging | Boosting |
|---|---------|----------|
| 训练顺序 | 并行 (Parallel) | 串行 (Sequential) |
| 模型独立? | 是 | 否 |
| 采样方式 | Bootstrap 随机 | 加权（关注错误） |
| 模型复杂度 | 中等深度 | 弱学习器 (depth=1) |
| 主要优势 | 降低方差 (Variance) | 降低偏差 (Bias) |
| 代表算法 | Random Forest | AdaBoost, XGBoost |

---

### Step 3: K-means 聚类

**看什么**:
- `materials/slides/Lecture 02-clustering(1).pptx` — 聚类幻灯片
- `materials/handouts/hierarchical_vs_kmeans.ipynb` — 聚类对比（含图表）
- `generated/Week03/notes.md` — K-means 完整笔记
- `generated/Week03/Reminders.md` — 关键概念 + 练习题

**做什么**:
1. 默写 K-means 三步：初始化 → 分配 → 更新中心 → 重复直到收敛
2. 理解 Elbow Method：SSE vs K 图，找拐点
3. 理解 K-means++ 为什么比随机初始化好
4. 记住 K-means 局限：只适合凸形（圆形）簇，嵌套/月牙形数据失败
5. K-means vs 层次聚类的适用场景

**关键公式**:
```
SSE = ΣΣ ||xᵢ - centerⱼ||²
Euclidean Distance: d(x,y) = √(Σ(xₖ-yₖ)²)
Centroid Update: new_center = (1/|C|) Σxᵢ
```

---

### Step 4: PySpark 操作

**看什么**:
- `materials/handouts/PySpark_Fundamentals.ipynb` — PySpark 入门
- `materials/handouts/Pyspark_Fundamentals_2.ipynb` — PySpark 进阶
- `generated/Week02/notes.md` — PySpark 基础笔记
- `generated/Week04/notes.md` — PySpark 操作复习
- `generated/Week02/Reminders.md` — 常见错误清单
- `generated/Week04/Reminders.md` — 常见错误清单（进阶）

**做什么**:
1. 能默写 SparkSession 创建代码
2. 能写多条件过滤（括号 + `&`/`|`/`~`）
3. 能写 fillna（固定值 + 均值）
4. 能写 Join（四种）+ GroupBy + Agg + alias
5. 知道 `and` vs `&` 的区别（PySpark 不支持 `and`）

**PySpark 速查**:
```python
# SparkSession
spark = SparkSession.builder.appName("App").getOrCreate()

# 加载 CSV
df = spark.read.csv("file.csv", header=True, inferSchema=True)

# 多条件过滤（必须加括号！）
df.filter((df["A"] > 5) & (df["B"] < 10))

# 缺失值填充
df.fillna({"col1": val1, "col2": val2})

# Join
df1.join(df2, on="key", how="inner")  # inner/left/right/outer

# GroupBy + Agg
df.groupBy("col").agg(avg("val").alias("avg_val"))
```

---

### Step 5: Big Data 基础概念

**看什么**:
- `materials/slides/Lecture 01-intro.pdf` — 大数据入门
- `materials/slides/CSCI 6886 V1_1 -Big Data analytics.pdf` — 课程概览
- `generated/Week01/Week01-MindMap.md` — 思维导图

**做什么**:
1. 3V：Volume, Velocity, Variety
2. Hadoop 生态：HDFS（存储）、MapReduce（计算）、YARN（资源管理）
3. Spark vs MapReduce：Spark 内存计算，快 100 倍
4. MapReduce 模型：Map → Shuffle → Reduce
5. 看 `MRTest/` 目录的 WordCount 代码理解 MapReduce

---

### Step 6: 对照思维导图扫盲

**看什么**:
- 每周 `generated/WeekXX/WeekXX-MindMap.md` — 各周思维导图
- 每周 `generated/WeekXX/Reminders.md` — 考试重点清单
- 每周 `generated/WeekXX/vocabulary.md` — 术语对照

**做什么**:
1. 逐周过思维导图，心虚的标红
2. 对心虚的内容回去看对应 notes.md
3. 重点看各周 "Common Mistakes" 部分

---

## 二、文件索引

### 课程幻灯片

| 文件 | 内容 |
|------|------|
| `materials/slides/Lecture 01-intro.pdf` | Week01：大数据入门 + Hadoop + Spark |
| `materials/slides/CSCI 6886 V1_1 -Big Data analytics.pdf` | 课程概览 |
| `materials/slides/Lecture 02-clustering(1).pptx` | Week03：K-means 聚类 |
| `materials/slides/Lecture 03-Decision Trees.pptx` | Week05：决策树 + 集成学习 |
| `materials/slides/Decision tree_Examples.pdf` | Week05：决策树例题 |

### Jupyter Notebooks (动手实验)

| 文件 | 内容 |
|------|------|
| `materials/handouts/Python_Fundamentals_for_AI (2).ipynb` | Python 基础复习 |
| `materials/handouts/PySpark_Fundamentals.ipynb` | PySpark 入门 |
| `materials/handouts/Pyspark_Fundamentals_2.ipynb` | PySpark 进阶操作 |
| `materials/handouts/hierarchical_vs_kmeans.ipynb` | 层次聚类 vs K-means（含图表） |
| `materials/handouts/Decision_Tree_example.ipynb` | 决策树代码示例 |

### 课堂笔记（AI 生成）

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
| `generated/Week05/Reminders.md` | **最重要**：Entropy + IG + Bagging/Boosting + 所有公式 |

### 思维导图 & 术语

| 文件 | 内容 |
|------|------|
| `generated/WeekXX/WeekXX-MindMap.md` | 每周思维导图（Obsidian 格式） |
| `generated/WeekXX/WeekXX-Canvas.canvas` | 每周画布（Obsidian Canvas） |
| `generated/WeekXX/vocabulary.md` | 每周术语表（英中对照） |
| `generated/WeekXX/qa-summary.md` | 每周课堂 Q&A 总结 |

### 作业

| 文件 | 内容 |
|------|------|
| `assignment/assignment2.ipynb` | PySpark 作业（加载 CSV + 过滤 + 缺失值处理） |
| `assignment/data/customer_orders.csv` | 作业数据集（100行订单） |

### MapReduce 项目

| 文件 | 内容 |
|------|------|
| `MRTest/src/main/java/.../WordCount.java` | MapReduce WordCount 示例代码 |
| `MRTest/README.md` | 运行说明（中英文） |

---

## 三、AI 提示词（最重要 — 直接复制给 AI）

### Prompt 0: 初始化（先喂这个）

```
我正在准备 CSCI 6886 Big Data Analytics 的期中考试。

考试覆盖 5 周：
1. Week01: Big Data 简介 (3V: Volume/Velocity/Variety, Hadoop, Spark vs MapReduce)
2. Week02: Python & PySpark 基础 (SparkSession, DataFrame, 过滤, 类型转换)
3. Week03: K-means 聚类 (SSE, Elbow Method, K-means++, 层次聚类对比)
4. Week04: PySpark DataFrame 操作 (多条件过滤, fillna, Join, GroupBy+Agg)
5. Week05: 决策树 & 集成学习 (Entropy, Information Gain, Bagging/Random Forest, Boosting/AdaBoost)

高频考点（教授反复强调）：
- Entropy & Information Gain 手算（最高优先级）
- 决策树构建过程（选 root node、停止条件）
- Bagging vs Boosting 对比（并行/串行、方差/偏差）
- K-means 算法步骤 + Elbow Method 选最优 K
- PySpark 过滤语法（括号规则、& 不是 and）
- 过拟合识别与解决方案

请用苏格拉底式提问法帮我复习。规则：
1. 一次只问一个问题
2. 不要直接给答案，通过提示引导我思考
3. 如果我答错了，告诉我哪里错了，再给我一次机会
4. 如果我答对了，追问一个更深的相关问题
5. 每答完一组问题，给我打分并指出薄弱点
```

---

### Prompt 1: Entropy & Information Gain 苏格拉底复习

```
现在复习 Entropy 和 Information Gain。请基于以下考试模式考我：

考试要求：给定一个小数据集（6-8个样本），每个样本有若干特征和一个分类标签。需要：
(a) 计算总 Entropy H(Y)
(b) 对每个特征计算条件 Entropy H(Y|X)
(c) 计算每个特征的 Information Gain
(d) 确定哪个特征作为 root node（最高 IG）

请给我出一道新题（6个样本，2个特征，二分类），一步步引导我做。每一步让我先算，你再检查。

关键公式供参考：
- H(Y) = -Σ pᵢ log₂(pᵢ)
- H(Y|X) = Σ p(x) · H(Y|X=x)
- IG(Y, X) = H(Y) - H(Y|X)
- 选 root: argmax IG

常用 log 值：
- log₂(1) = 0
- log₂(1/2) = -1
- log₂(1/3) ≈ -1.585
- log₂(1/4) = -2
- log₂(2/3) ≈ -0.585
- log₂(3/4) ≈ -0.415

常见陷阱（帮我注意）：
- Entropy 结果必须 ≥ 0
- 别忘了前面的负号：-Σ pᵢ log₂(pᵢ)
- 条件 Entropy 要按各子集的比例加权
- 二分类最大 Entropy = 1（当 50-50）
```

---

### Prompt 2: Decision Tree 构建练习

```
请给我出一道决策树构建题：

题目要求：
- 给定一个数据集（8-10个样本，3个特征，二分类）
- 要求我：
  1. 计算总 Entropy
  2. 对每个特征计算 Information Gain
  3. 选择 root node
  4. 对子集递归分裂
  5. 画出完整决策树

一步步引导我做，每步让我先算你再检查。

额外考我：
- 什么时候停止分裂？（纯节点、最大深度、最小样本数）
- 如果是回归问题，用什么指标代替 Entropy？（Variance Reduction）
- 过拟合怎么处理？（限制 max_depth, min_samples_split, pruning）

关键公式：
- 分类树分裂：IG(Y, X) = H(Y) - H(Y|X)
- 回归树分裂：VR(Y, X) = Var(Y) - Var(Y|X)
```

---

### Prompt 3: Bagging vs Boosting 对比复习

```
现在复习 Bagging 和 Boosting。请用苏格拉底式提问考我：

考试可能的题型：
1. 填表：Bagging vs Boosting 在训练方式/采样/模型复杂度/优势等方面的区别
2. 简答：为什么 Boosting 必须是串行的而 Bagging 可以并行？
3. 判断正误：给出关于 Random Forest 和 AdaBoost 的描述，判断对错

请先出 5 个判断题（True/False），然后 2 个简答题。

必须覆盖的知识点：
- Random Forest: √p 特征规则、100-500 棵树、并行训练
- AdaBoost: depth=1 stump、串行训练、权重更新 αt = ½ln((1-εt)/εt)
- Bagging 降低方差，Boosting 降低偏差
- 过拟合识别：Train高+Test低

常见陷阱：
- ❌ "Bagging 的模型会学习彼此的错误" → 那是 Boosting
- ❌ "Boosting 可以并行" → 不行，必须串行
- ❌ "Random Forest 用所有特征" → 只用 √p 个
- ❌ "AdaBoost 的弱学习器用深树" → 只用 depth=1
```

---

### Prompt 4: K-means 聚类复习

```
现在复习 K-means 聚类。请基于以下知识考我：

需要我掌握的内容：
1. K-means 算法步骤（初始化 → 分配 → 更新 → 收敛）
2. 目标函数：最小化 SSE = Σ||xᵢ - centerⱼ||²
3. Elbow Method 选最优 K
4. K-means++ 初始化 vs 随机初始化
5. K-means 局限性（只适合凸形簇）
6. K-means vs 层次聚类的适用场景
7. 距离度量：Euclidean vs Manhattan

请给我：
1. 一道 K-means 手算题（4个二维数据点，K=2，手算一次迭代）
2. 一道 Elbow Method 分析题（给 SSE 值，选最优 K）
3. 3 个判断题（K-means 适用场景）

一步步引导我做。

关键公式：
- SSE = Σ Σ ||xᵢ - centerⱼ||²
- Euclidean: d(x,y) = √(Σ(xₖ-yₖ)²)
- Manhattan: d(x,y) = Σ|xₖ-yₖ|
- Centroid: (1/|C|) Σxᵢ

K-means 步骤：
1. 随机选 K 个初始中心
2. 每个数据点分配到最近的中心
3. 重新计算每个簇的中心（均值）
4. 重复 2-3 直到中心不再变化
```

---

### Prompt 5: PySpark 代码复习

```
现在复习 PySpark DataFrame 操作。请出 10 道代码填空/改错题：

覆盖以下操作（每个至少 1 题）：
1. SparkSession 创建
2. CSV 加载（header, inferSchema）
3. 多条件过滤（& | ~ + 括号）
4. 缺失值处理（fillna 固定值 + 均值）
5. DataFrame Join（inner/left/right/outer）
6. GroupBy + Aggregation + alias
7. 常见错误修正（and→&, 缺括号, 忘 header）

题目格式：
- 给出有 bug 的代码，让我找出并修正
- 或者给出需求描述，让我写代码

规则：
- 先出所有 10 题，让我做完
- 我交卷后再公布答案
- 每题给出详细解释
- 最后给总分和薄弱点分析

重要的 PySpark 规则：
- 用 & | ~ 代替 and or not
- 每个条件必须加括号
- 用 .alias() 命名聚合列
- 用 header=True, inferSchema=True 加载 CSV
- fillna 推荐用字典指定列
```

---

### Prompt 6: MCQ 模拟测试

```
请给我出 15 道 MCQ 选择题，模拟 Big Data Analytics 期中考试。每题 4 个选项，覆盖以下主题：

1. Big Data 3V — 哪个V代表什么？
2. Hadoop vs Spark — 速度差异？内存 vs 磁盘？
3. MapReduce — Map 和 Reduce 各做什么？
4. SparkSession — 为什么是入口点？
5. DataFrame 过滤 — and vs & 的区别？
6. Entropy — 最大值是多少？什么时候为0？
7. Information Gain — 选 root node 的标准？
8. 分类树 vs 回归树 — 分裂准则区别？
9. Bagging vs Boosting — 并行 vs 串行？
10. Random Forest — √p 规则？默认树数？
11. AdaBoost — 弱学习器深度？权重公式？
12. K-means — 收敛条件？初始化方法？
13. Elbow Method — 如何选 K？
14. 过拟合 — Train高Test低？解决方案？
15. K-means 局限 — 什么形状的数据不行？

规则：
- 先出所有 15 题，让我做完
- 我交卷后再公布答案
- 每题解释为什么对/错
- 最后给总分 + 薄弱点分析
```

---

### Prompt 7: 薄弱点诊断 + 针对性出题

```
我刚做完了 CSCI 6886 Big Data Analytics 的复习，以下是我的自测结果：

[在这里填写你的情况，例如：]
- Entropy 手算：公式能记住，但条件 Entropy 的加权容易算错
- Decision Tree：能选 root node，但递归分裂的过程不太熟
- Bagging vs Boosting：总是记混谁降方差谁降偏差
- K-means：算法步骤能背，但 Elbow Method 判断拐点没信心
- PySpark：基本操作会写，但 Join 的四种类型容易混
- Big Data 概念：3V 知道，但 Hadoop 生态细节不太清楚

请根据我的薄弱点：
1. 用最简洁的方式帮我理清这些概念（表格或类比）
2. 针对每个薄弱点出 2 道练习题
3. 用苏格拉底式提问引导我做
```

---

### Prompt 8: 考前最后冲刺

```
CSCI 6886 Big Data Analytics 期中考试快到了。请帮我做考前最后冲刺：

1. 列出所有必须记住的公式（不要解释，直接列）
2. 列出 5 个最容易犯的错误
3. 给我出一道 "闪电轮" 快速问答（20个概念题，每题用一句话回答）
4. 最后给我考试策略建议（时间分配、做题顺序）

要覆盖的公式领域：
- Entropy & Information Gain
- Variance Reduction
- AdaBoost 权重公式
- K-means SSE
- Euclidean Distance
- PySpark 核心语法

格式要求：简洁、直接、不废话。
```

---

## 四、常见错误速查（考前必看）

### Entropy & Information Gain
- Entropy **≥ 0**（不可能为负数）
- 二分类最大 Entropy = **1**（50-50），三分类 = **log₂(3) ≈ 1.58**
- 纯数据 Entropy = **0**
- 条件 Entropy 要用 **子集比例加权**：H(Y|X) = Σ p(x) · H(Y|X=x)
- 选 root node: **最高 IG**（不是最低）
- 分类用 **Entropy**，回归用 **Variance Reduction**（别搞混！）

### Decision Tree
- 停止分裂：叶子**纯了** / 达到 **max_depth** / 样本数 < **min_samples_split**
- 过拟合 = 树**太深**（Train高, Test低）
- 不限深度的树 → **一定过拟合**

### Bagging vs Boosting
- Bagging **并行**，Boosting **串行**（最常考）
- Bagging 降 **Variance**，Boosting 降 **Bias**
- Random Forest 每棵树用 **√p** 个特征（不是全部）
- AdaBoost 弱学习器 depth = **1**（stump，不是深树）
- AdaBoost 最终投票用 **αₜ 加权**（不是等权）

### K-means
- 收敛 = 中心**不再变化**
- K-means 只适合**凸形**（圆形）簇
- 嵌套/月牙形数据 → K-means **失败** → 用层次聚类
- Elbow = SSE 曲线的**拐点**
- K-means++ > 随机初始化

### PySpark
- 用 **`&`/`|`/`~`**（不是 `and`/`or`/`not`）
- 每个条件**必须加括号**：`(df["A"] > 5) & (df["B"] < 10)`
- **`header=True`** + **`inferSchema=True`** 加载 CSV
- 聚合结果用 **`.alias()`** 命名
- `fillna` 推荐用**字典**指定列和值

---

## 五、必背公式清单

```
Entropy:              H(Y) = -Σ pᵢ log₂(pᵢ)
Conditional Entropy:  H(Y|X) = Σ p(x) · H(Y|X=x)
Information Gain:     IG(Y, X) = H(Y) - H(Y|X)
Variance Reduction:   VR(Y, X) = Var(Y) - Var(Y|X)

AdaBoost Weight:      αₜ = ½ ln((1-εₜ)/εₜ)
AdaBoost Update:      wᵢ⁽ᵗ⁺¹⁾ = wᵢ⁽ᵗ⁾ · exp(αₜ · 𝟙(yᵢ≠ŷᵢ))

K-means SSE:          SSE = Σ Σ ||xᵢ - centerⱼ||²
Euclidean Distance:   d(x,y) = √(Σ(xₖ-yₖ)²)
Manhattan Distance:   d(x,y) = Σ|xₖ-yₖ|
Centroid Update:      center = (1/|C|) Σxᵢ

Random Forest:        features_per_tree = √p
Binary Max Entropy:   H_max = 1 (when p=0.5)
```
