# CSCI 6886 Big Data Analytics — 全程复习计划 + AI 提示词

> **课程**: CSCI 6886 V1 — Big Data Analytics (Spring 2026)
> **覆盖范围**: Week01–Week05（后续内容持续更新）
>
> **考试安排（基于 Fall 2025 往届经验）**:
> | 考试 | 格式 | 重点 |
> |------|------|------|
> | **Midterm** (Feb 23) | ~25 道 MCQ | 所有已学内容 |
> | **Quiz#1** | PySpark 代码 (25分) + K-means/层次聚类手算 (25分) | 手写代码 + 距离计算 |
> | **Quiz#2** | 神经网络前向/反向传播 (45分!) + SVD MCQ (5分) | 需要计算器！ |
> | **Final** | MCQ (全部内容+Spark代码) + 4道计算题 | **Dimensionality Reduction / SVD / CUR 是重点** |

---

## 一、复习计划（按考试权重排序）

### Step 1: Neural Network 前向传播 + 反向传播 (Quiz#2 = 45/50分 — 最高分值!)

**看什么**:
- `materials/quizzes/Quiz2-Big data _Fall 2025_G1.pdf` — Quiz#2 真题 G1
- `materials/quizzes/Quiz2-Big data _Fall 2025_G2.pdf` — Quiz#2 真题 G2
- 课堂内容（教授可能未给专门幻灯片，但考试考了）

**真题格式** (Quiz#2, 45分):
- 3层全连接网络：输入层(3) → 隐藏层(3, Sigmoid) → 输出层(1, 无激活)
- 给定权重矩阵 W⁽¹⁾(3×3), b⁽¹⁾(3×1), W⁽²⁾(1×3), b⁽²⁾(1×1)
- (i) **前向传播**：算出最终输出 ŷ
- (ii) **反向传播**：MSE 损失，只更新最后一层权重

**做什么**:
1. 做 G1 真题：x=[1,0,1]，手算前向传播每一步
2. 做 G2 真题：同样结构不同权重
3. 用 AI 生成新权重再做一遍（复制 Prompt 1）
4. **带计算器**！需要算 Sigmoid 和 exp

**前向传播步骤** (必须默写):
```
Step 1: 隐藏层加权和  z⁽¹⁾ = W⁽¹⁾ · x + b⁽¹⁾
Step 2: 隐藏层激活    a⁽¹⁾ = σ(z⁽¹⁾) = 1/(1+e^(-z⁽¹⁾))
Step 3: 输出层加权和  z⁽²⁾ = W⁽²⁾ · a⁽¹⁾ + b⁽²⁾
Step 4: 最终输出      ŷ = z⁽²⁾ (无激活函数)
```

**反向传播步骤** (只更新最后一层):
```
Loss:     L = ½(y - ŷ)²
∂L/∂ŷ  = -(y - ŷ) = ŷ - y
∂L/∂W⁽²⁾ = ∂L/∂ŷ · a⁽¹⁾ᵀ    (每个权重 = 误差 × 对应隐藏层输出)
∂L/∂b⁽²⁾ = ∂L/∂ŷ
更新:   W⁽²⁾_new = W⁽²⁾_old - η · ∂L/∂W⁽²⁾
        b⁽²⁾_new = b⁽²⁾_old - η · ∂L/∂b⁽²⁾
```

---

### Step 2: PySpark 手写代码 (Quiz#1 Q1 = 25分 + 期末MCQ)

**看什么**:
- `materials/quizzes/Quiz-Big data _Fall 2025_G1-Solutions.pdf` — Quiz#1 真题+答案
- `materials/quizzes/Quiz-Big data _Fall 2025_G2 - Solutions.pdf` — Quiz#1 G2+答案
- `materials/handouts/PySpark_Fundamentals.ipynb`
- `materials/handouts/Pyspark_Fundamentals_2.ipynb`

**真题格式** (Quiz#1 Q1, 25分):
- (a) 从给定数据创建 DataFrame（SparkSession + createDataFrame）
- (b) 多条件过滤（amount > 100 AND category != 'Grocery'）
- (c) groupBy + agg 计算 avg / max

**必须默写的代码模板**:
```python
# (a) 创建 DataFrame
from pyspark.sql import SparkSession
spark = SparkSession.builder.appName("App").getOrCreate()
data = [("Alice", "Electronics", 500), ("Bob", "Grocery", 80)]
columns = ["customer", "category", "amount"]
df = spark.createDataFrame(data, columns)
df.show()

# (b) 多条件过滤（括号 + & 必须！）
filtered_df = df.filter((df.amount > 100) & (df.category != "Grocery"))
filtered_df.show()

# (c) GroupBy + Agg
from pyspark.sql.functions import avg, max
agg_df = filtered_df.groupBy("category").agg(
    avg("amount").alias("avg_amount"),
    max("amount").alias("max_amount")
)
agg_df.show()
```

---

### Step 3: K-means + 层次聚类手算 (Quiz#1 Q2 = 25分)

**看什么**:
- `materials/quizzes/Quiz-Big data _Fall 2025_G1-Solutions.pdf` — K-means 真题+解答
- `materials/slides/Lecture 02-clustering(1).pptx`
- `materials/handouts/hierarchical_vs_kmeans.ipynb`
- `generated/Week03/notes.md`

**真题格式** (Quiz#1 Q2, 25分):
- (i) K-means 一次迭代：给 3 个二维点 + 2 个初始质心 → 算欧式距离 → 分配簇 → 新质心
- (ii) 层次聚类 Centroid Linkage：给距离矩阵 → 逐步合并 → 画 Dendrogram

**K-means 手算流程** (真题示例):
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

**层次聚类手算流程**:
```
距离: A-B=1, A-C=6, B-C=5
Step 1: 合并最近的 A,B (距离=1) → 新质心 (2.5, 3)
Step 2: 计算 (AB) 到 C: √((2.5-8)²+(3-7)²) ≈ 6.8 → 合并
Dendrogram: A─B 在 d=1 合并，(AB)─C 在 d≈6.8 合并
```

---

### Step 4: Entropy & Information Gain 手算 (Midterm MCQ + 期末计算)

**看什么**:
- `materials/slides/Decision tree_Examples.pdf` — 决策树例题
- `materials/slides/Lecture 03-Decision Trees.pptx`
- `generated/Week05/notes.md`
- `generated/Week05/Reminders.md` — 公式 + 常见错误

**做什么**:
1. 背公式：H(Y) = -Σpᵢlog₂(pᵢ)，IG(Y,X) = H(Y) - H(Y|X)
2. 做 4-8 个样本的 Entropy 手算练习
3. 记住 log 值：log₂(1)=0, log₂(0.5)=-1, log₂(0.25)=-2
4. 用 AI 生成新题练习（Prompt 4）

---

### Step 5: Decision Tree + Bagging vs Boosting (Midterm MCQ)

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

---

### Step 6: SVD / CUR / Dimensionality Reduction (Quiz#2 MCQ + 期末重点!)

**看什么**:
- `materials/quizzes/Quiz2-Big data _Fall 2025_G1.pdf` — SVD 选择题
- `materials/quizzes/Quiz2-Big data _Fall 2025_G2.pdf` — 矩阵分解选择题

**同学反馈**: 期末考试 Dimensionality Reduction 是重点，SVD 和 CUR 是计算题

**必须掌握的概念**:
```
SVD: A = UΣVᵀ
- U: 左奇异向量 (m×k) — 代表"用户"潜在特征
- Σ: 奇异值对角矩阵 (k×k) — 代表特征重要性
- Vᵀ: 右奇异向量 (k×n) — 代表"物品"潜在特征
- k: 潜在特征数 (latent features)，不是缺失数/簇数/评分数

CUR: A ≈ C × U × R
- C: 从原矩阵选的列 (Columns)
- R: 从原矩阵选的行 (Rows)
- U: 连接矩阵
- 优点: 比 SVD 更可解释（保留原始数据）

降维目的: 去噪、压缩、可视化、缓解维度灾难
```

**Quiz#2 真题**: R≈UₖΣₖVₖᵀ 中 k 代表什么？→ **C. 潜在特征数量 (latent features)**

---

### Step 7: Big Data 基础概念 (Midterm MCQ)

- 3V：Volume, Velocity, Variety
- Hadoop 生态：HDFS（存储）、MapReduce（计算）、YARN（资源管理）
- Spark vs MapReduce：Spark 内存计算，快 100 倍
- MapReduce 模型：Map → Shuffle → Reduce

---

## 二、文件索引

### 真题（最重要!）

| 文件 | 内容 |
|------|------|
| `materials/quizzes/Quiz-Big data _Fall 2025_G1-Solutions.pdf` | **Quiz#1 G1 + 答案**: PySpark代码 + K-means手算 + 层次聚类 |
| `materials/quizzes/Quiz-Big data _Fall 2025_G2 - Solutions.pdf` | **Quiz#1 G2 + 答案**: 同上，不同数据 |
| `materials/quizzes/Quiz2-Big data _Fall 2025_G1.pdf` | **Quiz#2 G1 (无答案)**: 神经网络前向/反向传播(45分) + SVD MCQ(5分) |
| `materials/quizzes/Quiz2-Big data _Fall 2025_G2.pdf` | **Quiz#2 G2 (无答案)**: 同上，不同权重矩阵 |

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
| `generated/Week05/Reminders.md` | Entropy + IG + Bagging/Boosting + 所有公式 |

---

## 三、AI 提示词（最重要 — 直接复制给 AI）

### Prompt 0: 初始化（先喂这个）

```
我正在准备 CSCI 6886 Big Data Analytics 的考试。

课程内容覆盖：
1. Week01: Big Data 简介 (3V, Hadoop, Spark vs MapReduce)
2. Week02: Python & PySpark 基础 (SparkSession, DataFrame, 过滤, 类型转换)
3. Week03: K-means 聚类 (SSE, Elbow Method, K-means++, 层次聚类)
4. Week04: PySpark DataFrame 操作 (多条件过滤, fillna, Join, GroupBy+Agg)
5. Week05: 决策树 & 集成学习 (Entropy, Information Gain, Bagging/Boosting)
6. 神经网络: 前向传播 (Feedforward) + 反向传播 (Backpropagation)
7. SVD / CUR 矩阵分解 + Dimensionality Reduction

考试格式（基于往届经验）：
- Midterm: ~25 道 MCQ 覆盖所有内容
- Quiz#1: PySpark 手写代码(25分) + K-means/层次聚类手算(25分)
- Quiz#2: 神经网络前向/反向传播手算(45分!) + SVD选择题(5分)
- Final: MCQ + 4道计算题 (SVD/CUR 是重点)

请用苏格拉底式提问法帮我复习。规则：
1. 一次只问一个问题
2. 不要直接给答案，通过提示引导我思考
3. 如果我答错了，告诉我哪里错了，再给我一次机会
4. 如果我答对了，追问一个更深的相关问题
5. 每答完一组问题，给我打分并指出薄弱点
```

---

### Prompt 1: Neural Network 前向 + 反向传播 (Quiz#2 真题级 — 45分!)

```
现在复习神经网络的前向传播和反向传播。这是考试最高分值的题目（45/50分）。

请基于以下真题格式考我：

网络结构：
- 输入层: 3 个输入
- 隐藏层: 3 个神经元, Sigmoid 激活 σ(z)=1/(1+e^(-z))
- 输出层: 1 个神经元, 无激活函数

请给我出一道新题（不要用真题原题的数字），包含：
- 输入向量 x（3维）
- 权重矩阵 W⁽¹⁾(3×3), 偏置 b⁽¹⁾(3×1)
- 权重向量 W⁽²⁾(1×3), 偏置 b⁽²⁾(标量)

Part (i) 前向传播，要求我：
1. 计算隐藏层加权和 z⁽¹⁾ = W⁽¹⁾·x + b⁽¹⁾
2. 计算 Sigmoid 激活 a⁽¹⁾ = σ(z⁽¹⁾)
3. 计算输出 ŷ = W⁽²⁾·a⁽¹⁾ + b⁽²⁾

Part (ii) 反向传播（只更新最后一层），给定 y=1, η=0.1：
1. 计算 MSE 损失 L = ½(y-ŷ)²
2. 计算 ∂L/∂W⁽²⁾ 和 ∂L/∂b⁽²⁾
3. 更新 W⁽²⁾ 和 b⁽²⁾

一步步引导我做，每步让我先算你再检查。

关键公式：
- σ(z) = 1/(1+e^(-z))
- L = ½(y-ŷ)²
- ∂L/∂ŷ = -(y-ŷ) = ŷ-y
- ∂L/∂wⱼ⁽²⁾ = (ŷ-y) · aⱼ⁽¹⁾
- ∂L/∂b⁽²⁾ = ŷ-y
- w_new = w_old - η · ∂L/∂w

常见陷阱：
- 矩阵乘法维度要对: (3×3)·(3×1) = (3×1)
- Sigmoid 算完别忘了是每个元素单独算
- 反向传播的误差符号: ŷ-y (不是 y-ŷ，因为 MSE 求导)
- 只更新最后一层! 不需要链式法则到隐藏层
```

---

### Prompt 2: PySpark 手写代码 (Quiz#1 真题级 — 25分)

```
现在复习 PySpark，模拟 Quiz 手写代码。请出 3 道题，完全模拟真题格式：

真题格式：给定一个小数据表（4-5行），要求：
(a) 写 PySpark 代码创建 DataFrame（从 SparkSession 开始）
(b) 写过滤代码（多条件，含 AND/NOT）
(c) 写 groupBy + agg 计算均值/最大值

请给我一个全新的场景（不要用真题的 sales 数据），让我从零手写完整代码。

评分标准（模拟真实评分）：
- SparkSession 创建: 3分
- createDataFrame: 5分
- filter 多条件: 7分（括号和 & 各扣分点）
- groupBy + agg: 10分（alias 也算分）

代码规则（必须遵守，否则扣分）：
- 用 & 不是 and
- 每个条件加括号
- 用 .alias() 命名聚合列
- 记得 .show() 显示结果
```

---

### Prompt 3: K-means + 层次聚类手算 (Quiz#1 真题级 — 25分)

```
现在复习聚类手算。请出一道模拟 Quiz#1 Q2 的题目：

Part (i) K-means 一次迭代:
- 给我 3-4 个二维数据点和 2 个初始质心
- 要求: 算欧式距离 → 分配簇 → 算新质心

Part (ii) 层次聚类 Centroid Linkage:
- 给我 3 个数据点的距离矩阵
- 要求: 逐步合并最近的簇 → 更新距离 → 画 Dendrogram

一步步引导我做，每步让我先算你再检查。

关键公式：
- Euclidean: d(x,y) = √((x₁-y₁)² + (x₂-y₂)²)
- Centroid: 合并后新质心 = 所有点的均值
- Centroid Linkage: 簇间距离 = 质心之间的距离

常见陷阱：
- 距离计算别忘了开根号
- 层次聚类 Centroid Linkage 合并后要重新算质心再算距离
- Dendrogram 的高度 = 合并时的距离
```

---

### Prompt 4: Entropy & Information Gain 手算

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

### Prompt 5: SVD / CUR / Dimensionality Reduction (期末重点!)

```
现在复习 SVD 和 CUR 矩阵分解，这是期末考试重点（4道计算题之一）。

请帮我复习以下内容：

1. SVD 基础：
   - A = UΣVᵀ 中 U、Σ、V 各代表什么？维度是什么？
   - k (truncated SVD) 代表什么？如何选择 k？
   - SVD 在推荐系统中的应用

2. CUR 分解：
   - A ≈ C × U × R，C/U/R 各是什么？
   - CUR vs SVD 的优劣对比

3. Dimensionality Reduction：
   - 为什么要降维？（维度灾难、噪声、计算成本）
   - PCA 和 SVD 的关系

请先用 5 个概念题快速测试我的理解，然后给我出一道小矩阵的 SVD 手算题。

Quiz#2 真题参考：
- R≈UₖΣₖVₖᵀ 中 k 代表什么？→ 潜在特征数量 (latent features)
- 矩阵分解的潜在特征可以捕获隐藏模式（如用户偏好），预测未评分项目
```

---

### Prompt 6: Bagging vs Boosting 对比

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

### Prompt 7: MCQ 模拟测试 (25题 — 模拟 Midterm)

```
请给我出 25 道 MCQ，模拟 Big Data Analytics Midterm。每题 4 个选项，覆盖：

Big Data (3题): 3V、Hadoop vs Spark、MapReduce
PySpark (5题): SparkSession、filter语法、& vs and、header/inferSchema、Join/GroupBy
K-means (4题): 算法步骤、Elbow Method、K-means++、凸形限制、层次聚类
Decision Tree (4题): Entropy计算、IG选root、分类vs回归、停止条件
Ensemble (4题): Bagging vs Boosting、Random Forest √p、AdaBoost stump、过拟合
Neural Network (3题): Sigmoid函数、前向传播流程、MSE损失
SVD (2题): k的含义、潜在特征、推荐系统应用

规则：先出全部 25 题 → 我做完 → 你批改 + 解释 + 薄弱点分析
```

---

### Prompt 8: 薄弱点诊断 + 针对性出题

```
我刚做完了 CSCI 6886 Big Data Analytics 的复习，以下是我的自测结果：

[在这里填写你的情况，例如：]
- Neural Network: 前向传播能做，反向传播的梯度公式记不住
- PySpark: 基本操作会写，但手写代码容易漏 SparkSession
- K-means: 欧式距离算对，但层次聚类更新质心后重算距离容易错
- Entropy: 公式能记住，但条件 Entropy 的加权容易算错
- SVD/CUR: 概念模糊，不会手算
- Bagging vs Boosting: 总是记混谁降方差谁降偏差

请根据薄弱点：
1. 用最简洁的方式理清概念
2. 针对每个薄弱点出 2 道练习题
3. 苏格拉底式引导
```

---

### Prompt 9: 考前最后冲刺

```
CSCI 6886 Big Data Analytics 考试快到了。请帮我做考前冲刺：

1. 列出所有必须记住的公式（不要解释，直接列）
2. 列出 5 个最容易犯的错误
3. 出 20 个闪电问答（每题一句话回答）
4. 考试策略建议（时间分配、做题顺序、要带什么）

要覆盖：
- Neural Network (Sigmoid, 前向/反向传播, MSE)
- PySpark (SparkSession, filter, groupBy, agg)
- K-means (Euclidean, centroid update)
- Entropy / Information Gain
- Bagging vs Boosting
- SVD / CUR

格式要求：简洁、直接、不废话。记得提醒带计算器！
```

---

## 四、常见错误速查（考前必看）

### Neural Network (Quiz#2 最高分值!)
- 矩阵乘法维度: W⁽¹⁾(3×3) · x(3×1) = z(3×1)，**维度必须对**
- Sigmoid **每个元素单独算**: σ([0.7, -1.0, 0.85]) → 分别算三个
- 反向传播误差符号: **ŷ - y**（不是 y - ŷ）
- **只更新最后一层**时不需要链式法则到隐藏层
- ∂L/∂wⱼ = (ŷ-y) · aⱼ⁽¹⁾，别忘了乘**隐藏层输出**
- **带计算器**！需要算 e^(-z) 和除法

### PySpark (Quiz#1 手写代码)
- **第一行**: `from pyspark.sql import SparkSession` 别忘
- 用 **`&`/`|`/`~`**（不是 `and`/`or`/`not`）
- 每个条件**必须加括号**: `(df.amount > 100) & (df.category != "Grocery")`
- **`.show()`** 别忘！不写不显示
- agg 用 **`.alias()`** 命名

### K-means + 层次聚类
- 欧式距离**别忘开根号**: d = √(Σ(xₖ-yₖ)²)
- 质心更新 = **所有点的均值**
- 层次聚类 Centroid Linkage: 合并后**重新算质心**再算距离
- Dendrogram 高度 = **合并时的距离**

### Entropy & Information Gain
- Entropy **≥ 0**, 二分类最大 = **1**, 纯数据 = **0**
- 条件 Entropy 要**按子集比例加权**
- 选 root: **最高 IG**
- 分类用 **Entropy**，回归用 **Variance Reduction**

### Bagging vs Boosting
- Bagging **并行**, Boosting **串行**
- Bagging 降 **Variance**, Boosting 降 **Bias**
- Random Forest: **√p** 个特征, AdaBoost: **depth=1**

### SVD / CUR
- R ≈ UₖΣₖVₖᵀ 中 k = **潜在特征数** (latent features)
- **不是**缺失数、簇数、评分数
- 潜在特征可以是**抽象的**，不必对应已知类别

---

## 五、必背公式清单

```
=== Neural Network ===
Hidden layer:         z⁽¹⁾ = W⁽¹⁾·x + b⁽¹⁾
Sigmoid:              σ(z) = 1/(1+e^(-z))
Output (no activation): ŷ = W⁽²⁾·a⁽¹⁾ + b⁽²⁾
MSE Loss:             L = ½(y - ŷ)²
Gradient (last layer): ∂L/∂wⱼ = (ŷ-y)·aⱼ⁽¹⁾,  ∂L/∂b = ŷ-y
Weight update:        w_new = w_old - η · ∂L/∂w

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

=== SVD ===
Full SVD:             A = UΣVᵀ
Truncated SVD:        A ≈ UₖΣₖVₖᵀ  (k = latent features)
CUR:                  A ≈ C × U × R
```
