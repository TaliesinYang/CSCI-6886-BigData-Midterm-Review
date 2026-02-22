# Week03 — K-means Clustering（无监督学习）

> 基于一段 27.3 分钟录音合并转录（共 286 segments）  
> 本周重点：**K-means 聚类算法**（距离度量、目标函数、最优 K 选择）

---

## 1) 无监督学习 vs 监督学习

### 定义
- **Unsupervised Learning（无监督学习）**：给定数据 X（features），无标签 y（labels），发现数据内在结构/模式
  - 例：聚类（Clustering）、降维（Dimensionality Reduction）
- **Supervised Learning（监督学习）**：给定数据 (X, y)，学习映射 f: X → y
  - 例：回归（Regression）、分类（Classification）

### 本周主题
- **K-means clustering**：无监督学习的核心算法之一
- 目标：将 N 个点分成 K 个簇（clusters）

---

## 2) K-means 算法：目标与步骤

### 目标函数
K-means 试图最小化簇内误差平方和（Sum of Squared Errors）：

\[
J = \sum_{i=1}^{K} \sum_{x \in C_i} ||x - \mu_i||^2
\]

其中：
- \(K\)：簇的数量
- \(C_i\)：第 i 个簇
- \(x\)：数据点
- \(\mu_i\)：第 i 个簇的中心（centroid）
- \(||\cdot||\)：欧几里得距离（Euclidean distance）

### K-means 算法步骤

#### 步骤 1: 随机初始化簇中心
- **方法**：从 N 个点中随机选择 K 个点作为初始中心
- **重要**：初始化方式影响收敛速度和最终结果
- **改进**：K-means++（使用优化初始化，避免局部最优）

#### 步骤 2: 分配点到最近的簇中心
对每个数据点：
- 计算到每个簇中心的距离
- 将点分配到距离最近的簇

#### 步骤 3: 更新簇中心
对每个簇：
- 计算簇内所有点的平均值
- 将平均值设为新的簇中心

#### 步骤 4: 重复步骤 2-3 直到收敛
- **收敛条件**：
  1. 簇中心不再变化（中心点移动 < 阈值）
  2. 达到最大迭代次数（如 100）
  3. 目标函数 J 的变化 < 阈值

---

## 3) 距离度量选择

### 欧几里得距离（Euclidean Distance）

最常用的距离度量（默认）：

\[
d(x, y) = \sqrt{\sum_{i=1}^{d} (x_i - y_i)^2}
\]

- **适用**：球形簇（如高斯分布）
- **优点**：计算简单、直观
- **缺点**：对噪声敏感

### 曼哈顿距离（Manhattan Distance）

\[
d(x, y) = \sum_{i=1}^{d} |x_i - y_i|
\]

- **适用**：网格状数据、城市街区距离
- **优点**：比欧几里得更稳健（对异常值）
- **缺点**：不是连续可导

### 其他度量
- 余弦相似度（Cosine Similarity）：文本分析、高维向量
- 马氏距离（Mahalanobis Distance）：考虑相关性

---

## 4) 如何选择最优 K 值？

### 方法 1: 肘部法
- 看数据分布，猜测 K（如 2、3、5）
- **缺点**：主观、不准确

### 方法 2: 肘法（Elbow Method）【推荐】

#### 原理
- 绘制 K vs. 误差平方和（SSE / Inertia）
- 找到"肘部"（拐点）：SSE 下降速度明显变慢的点
- 肘部对应的 K 值是最优的

#### 实现
```python
from sklearn.cluster import KMeans
from sklearn.metrics import silhouette_score
import matplotlib.pyplot as plt

# 测试不同 K 值
inertias = []
silhouette_scores = []
K_values = range(2, 11)

for k in K_values:
    kmeans = KMeans(n_clusters=k, random_state=42)
    kmeans.fit(X)
    inertias.append(kmeans.inertia_)
    silhouette_scores.append(silhouette_score(X, kmeans.labels_))

# 绘制肘部曲线
plt.plot(K_values, inertias, 'bo-')
plt.xlabel('K')
plt.ylabel('Inertia (SSE)')
plt.title('Elbow Method')
plt.show()
```

#### 肘部选择标准
- **拐点**：误差下降率从陡峭变平缓
- **轮廓系数（Silhouette Score）**：同时考虑簇内相似度和簇间分离（值越接近 1 越好）

---

## 5) 算法变体与改进

### 标准 K-means
- **初始化**：随机选择 K 个点
- **距离**：欧几里得（Euclidean）
- **速度**：快
- **缺点**：可能收敛到局部最优

### K-means++（优化初始化）
- **初始化**：K-means++（优化选择初始中心）
- **优点**：更可能找到全局最优
- **速度**：稍慢（第一次运行需 K-means 聚类）
- **推荐**：大数据集优先使用

### Mini-batch K-means
- **方法**：每次迭代使用数据的一个随机子集
- **优点**：更快，适合极大数据集
- **缺点**：收敛可能不稳定

### Kernel K-means（基于密度）
- **方法**：使用核函数（如 RBF）映射到高维空间
- **适用**：非凸数据集（如环形、新月形）

---

## 6) K-means 的局限性

### 局限性 1：K 值需要预先指定
- **问题**：K-means 需要知道簇的数量
- **解决**：使用肘部法或轮廓系数

### 局限性 2：对初始值敏感
- **问题**：随机初始化可能导致不同结果（局部最优）
- **解决**：多次运行取最优，或使用 K-means++

### 局限性 3：假设球形簇
- **问题**：K-means 使用欧几里得距离，假设簇是凸的
- **限制**：不适用于环形、新月形等数据
- **解决**：改用其他聚类算法（如 DBSCAN, GMM）

### 局限性 4：对异常值敏感
- **问题**：均值（mean）对异常值敏感
- **解决**：使用 K-medoids（中位数作为中心）

### 局限性 5：不同维度缩放敏感
- **问题**：特征需要标准化（zero-mean, unit-variance）
- **解决**：聚类前做特征缩放（如 Z-score）

---

## 7) 与其他聚类算法比较

| 算法 | 类型 | 需要 K 值 | 复杂度 | 数据形状假设 |
|------|------|----------|--------|-------------|
| K-means | 划分 | ✅ 是 | 低 | 球形 |
| K-means++ | 划分 | ✅ 是 | 低 | 球形 |
| DBSCAN | 基于密度 | ❌ 否 | 中 | 任意 |
| 层次聚类（Hierarchical）| 划分/密度 | ❌ 否 | 高 | 任意 |
| 高斯混合模型（GMM）| 概率 | ❌ 否 | 中 | 椭球 |

**何时选择 K-means**：
- 数据是凸的（球形簇）
- 大数据集（速度快）
- K 值大致已知

**何时避免 K-means**：
- 数据是环形、新月形
- 需要发现簇的数量（非监督）

---

## 8) 课堂讨论要点

### 关于"为什么不能用 3D 可视化高维数据？"
- **问题**：人类只能看到 3 个维度
- **解决方案**：使用降维技术（PCA, t-SNE, UMAP）将高维数据投影到 2D/3D
- **注意**：降维会丢失信息，但能保留主要特征

### 关于"多个点能拟合更多函数"
- **概念**：数据点越少 → 约束越少 → 能拟合更复杂的函数
- **权衡**：简单模型（欠拟合）vs 复杂模型（过拟合）
- **原则**：奥卡姆剃刀（Occam's Razor）

### 关于"随机 vs 均匀分布"
- **随机分布（Random Distribution）**：独立点
- **均匀分布（Uniform Distribution）**：点均匀分散
- **K-means 影响**：均匀分布收敛更稳定，但随机分布更可能找到全局最优

### 关于"为什么 X 的每条记录是特征？"
- **每条记录**：一个数据点（observation）
- **列**：特征（如年龄、性别、入院类型、住院天数）
- **目标**：预测某个连续值（如住院天数）
- **注意**：X 的维度 = 特征数量（列数）

---

## 9) K-means 的数学推导（闭式解）

### 目标：最小化 \(J = \sum ||x - \mu||^2\)

求偏导（对 \(\mu\)）并设为 0：

\[
\frac{\partial J}{\partial \mu} = \sum_{x \in C} 2(x - \mu) = 0
\]

解得：

\[
\mu = \frac{\sum_{x \in C} x}{|C|}
\]

**结论**：簇中心 \(\mu\) 是簇内所有点的**平均值**。

### 闭式解的矩阵形式

定义设计矩阵 \(H\)（indicator matrix）：

\[
H_{ij} = \begin{cases}
1, & \text{if point } x_i \text{ belongs to cluster } C_j \\
0, & \text{otherwise}
\end{cases}
\]

目标函数（向量化）：

\[
J(\mu) = \sum_{j=1}^{K} \sum_{i=1}^{n} H_{ij} ||x_i - \mu_j||^2
\]

求偏导：

\[
\nabla_\mu J = -2 \sum_{j=1}^{K} \sum_{i=1}^{n} H_{ij} (x_i - \mu_j) = -2 \sum_{j=1}^{K} N_j \mu_j - 2 \sum_{i=1}^{n} H_{ij} x_i
\]

设为 0 并解得 \(\mu_j\)：

\[
\mu_j = \frac{\sum_{i=1}^{n} H_{ij} x_i}{N_j}
\]

**与手动计算一致**：\(\mu_j\) 是第 \(j\) 个簇所有点的平均值。

---

## 10) K-means 算法实现概要

### Pseudo 代码
```python
def kmeans(X, K, max_iters=100, tol=1e-4):
    n_samples, n_features = X.shape
    centers = X[np.random.choice(n_samples, K, replace=False)]
    
    for iteration in range(max_iters):
        # Step 1: 分配点到最近的中心
        distances = np.linalg.norm(X[:, np.newaxis, :] - centers, axis=2)
        labels = np.argmin(distances, axis=1)
        
        # Step 2: 更新中心
        new_centers = np.array([X[labels == j].mean(axis=0) for j in range(K)])
        
        # Step 3: 检查收敛
        if np.linalg.norm(centers - new_centers) < tol:
            break
        
        centers = new_centers
    
    return centers, labels
```

### 复杂度分析
- **时间复杂度**：\(O(n \cdot K \cdot I \cdot d)\)
  - \(n\)：样本数
  - \(K\)：簇数
  - \(I\)：最大迭代次数
  - \(d\)：特征维度
- **空间复杂度**：\(O((n + K) \cdot d)\)

---

## 11) 评估聚类质量

### 轮廓系数（Silhouette Score）

\[
s(i) = \frac{b(i) - a(i)}{\max(a(i), b(i))}
\]

- \(a(i)\)：点 \(i\) 到同簇其他点的平均距离
- \(b(i)\)：点 \(i\) 到最近其他簇点的平均距离
- **范围**：\([-1, 1]\)
- **最佳**：接近 1（簇内紧密，簇间分离良好）

### 误差平方和（SSE / Inertia）

\[
J = \sum_{i=1}^{K} \sum_{x \in C_i} ||x - \mu_i||^2
\]

- **与轮廓系数的关系**：SSE 越小不一定代表聚类越好（需结合轮廓系数）

---

## 12) 实际应用场景

### 客户分群（Customer Segmentation）
- **数据**：年龄、性别、消费金额、购买频率
- **K 值**：3-5（高价值/中价值/低价值）
- **目标**：定制化营销策略

### 图像压缩
- **数据**：像素点的颜色值（RGB，高维向量）
- **K 值**：16 或 256
- **目标**：颜色量化（减少存储）

### 文档聚类
- **数据**：词嵌入（word embeddings，如 BERT, GloVe）
- **K 值**：10-50（主题数量）
- **目标**：文档自动分类、主题发现

---

## 13) 考试准备（下周）

### 要点
1. **K-means 算法步骤**（初始化 → 分配 → 更新 → 收敛）
2. **距离度量**（Euclidean vs Manhattan）
3. **目标函数**（SSE / Inertia）
4. **闭式解**（矩阵形式，求 \(\mu_j) = \frac{1}{N_j} \sum x_i\)）
5. **选择最优 K**（肘部法、轮廓系数）
6. **K-means 局限性**（球形簇、初始化敏感）
7. **复杂度**：\(O(n \cdot K \cdot I \cdot d)\)
