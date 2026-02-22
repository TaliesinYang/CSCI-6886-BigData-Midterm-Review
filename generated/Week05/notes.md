# Week05 — Decision Trees & Ensemble Methods（决策树与集成学习）

> 基于 3 段录音合并转录（共 2,044 segments）  
> 本周重点：**Decision Trees（决策树）**、**Entropy & Information Gain（熵与信息增益）**、**Ensemble Methods（集成方法：Bagging & Boosting）**

---

## 📢 Important Announcements

| Type | Details | Date |
|------|---------|------|
| **Reading Break** | No class next week | Feb 14-18 |
| **Midterm Exam** | 期中考试 | **Feb 23rd** |
| **Sample Questions** | Professor will send sample midterm questions via email | TBD |

⚠️ **Note**: Next class after reading break is the midterm!

---

## 1) Decision Trees 简介

### 定义
- **Decision Tree**：树形结构的分类/回归模型
  - **Classification**：预测离散类别（如 spam/not spam）
  - **Regression**：预测连续值（如房价）

### 决策树的组成
- **Root Node（根节点）**：第一个分裂条件（如 `x1 < b1`）
- **Internal Nodes（内部节点）**：分裂条件
- **Branches（分支）**：条件判断的路径
- **Leaf Nodes（叶节点）**：最终预测结果（类别或数值）

### 决策树的优势
1. **Interpretable（可解释性强）**：不是黑盒模型，可以看到规则
   - 例：金融行业喜欢用决策树（需要向客户解释决策理由）
2. **Easy to implement**：计算复杂度相对较低
3. **Handles both classification and regression**
4. **Works with categorical and numerical features**

### 决策树的缺点
1. **Prone to overfitting（容易过拟合）**
   - 如果树太深，会学习噪声数据
2. **Sensitive to feature scaling**：特征多时性能下降
3. **Greedy algorithm**：每次选择局部最优，不保证全局最优

---

## 2) Entropy（熵）— 衡量数据纯度

### 熵的定义
**Entropy** = 数据不纯度的度量（类似方差 variance）

#### 公式
\[
H(Y) = -\sum_{i=1}^{C} p_i \log_2(p_i)
\]

其中：
- \(C\)：类别数量（如二分类 C=2）
- \(p_i\)：第 i 类的概率
- \(\log_2\)：以 2 为底的对数

### 熵的取值范围
- **熵 = 0**：完全纯（所有样本属于同一类）
  - 例：100 个点都是 Positive → `p(+) = 1, p(-) = 0`
  - 计算：\(H = -1 \cdot \log_2(1) - 0 \cdot \log_2(0) = 0\)
- **熵 = 1**（二分类）：完全不纯（50-50 分布）
  - 例：50 个 Positive，50 个 Negative
  - 计算：\(H = -0.5 \cdot \log_2(0.5) - 0.5 \cdot \log_2(0.5) = 1\)
- **熵 > 1**：多分类时（如 3 类）熵可以 > 1

### 直观理解
| 数据分布 | 熵值 | 纯度 |
|---------|------|------|
| 100% 同一类 | 0 | 完全纯 |
| 80% / 20% | 0.72 | 较纯 |
| 50% / 50% | 1.0 | 完全不纯 |

**口诀**：**Entropy 越低 → 数据越纯 → 越好**

---

## 3) Conditional Entropy（条件熵）

### 定义
**Conditional Entropy** \(H(Y|X)\)：在已知特征 \(X\) 的情况下，\(Y\) 的熵

#### 公式
\[
H(Y|X) = \sum_{x} p(x) \cdot H(Y|X=x)
\]

### 示例（Email Spam Detection）

| Email | X1: Contains "Free" | X2: Has Attachment | X3: From Contact | Y: Spam |
|-------|---------------------|-------------------|------------------|---------|
| 1 | Yes | No | No | Yes |
| 2 | Yes | Yes | No | Yes |
| 3 | Yes | No | Yes | Yes |
| 4 | No | Yes | Yes | No |
| 5 | No | Yes | No | No |
| 6 | No | No | Yes | No |

#### 计算 \(H(Y|X_1)\)（基于 "Contains Free"）

**Step 1**：按 \(X_1\) 分组
- \(X_1 = \text{Yes}\)：Emails 1, 2, 3 → 全是 Spam（Y=Yes）
  - \(H(Y|X_1=\text{Yes}) = 0\)（纯）
- \(X_1 = \text{No}\)：Emails 4, 5, 6 → 全是 Not Spam（Y=No）
  - \(H(Y|X_1=\text{No}) = 0\)（纯）

**Step 2**：加权平均
\[
H(Y|X_1) = p(X_1=\text{Yes}) \cdot 0 + p(X_1=\text{No}) \cdot 0 = 0
\]

**结论**：\(X_1\) 完美分离了 Spam 和 Not Spam！

---

## 4) Information Gain（信息增益）— 选择最佳分裂特征

### 定义
**Information Gain** = 使用特征 \(X\) 后，熵的减少量

#### 公式
\[
IG(Y, X) = H(Y) - H(Y|X)
\]

### 直观理解
- **IG 越大** → 该特征越重要
- **IG = 0** → 该特征对预测 \(Y\) 无用

### 决策树构建算法

#### 步骤 1：计算初始熵
计算目标变量 \(Y\) 的熵 \(H(Y)\)

#### 步骤 2：计算每个特征的信息增益
对每个特征 \(X_i\)：
1. 计算 \(H(Y|X_i)\)（条件熵）
2. 计算 \(IG(Y, X_i) = H(Y) - H(Y|X_i)\)

#### 步骤 3：选择信息增益最大的特征
选择 \(IG\) 最大的特征作为根节点（或当前节点的分裂条件）

#### 步骤 4：递归分裂
- 对左子树和右子树，重复步骤 1-3
- **停止条件**：
  1. 子树中所有样本属于同一类（熵=0）
  2. 达到最大深度（hyperparameter）
  3. 样本数量 < 最小阈值

### 示例（Spam Detection）

#### 初始数据
- 6 封邮件：3 封 Spam，3 封 Not Spam
- \(H(Y) = 1.0\)（50-50 分布）

#### 计算各特征的信息增益

| Feature | \(H(Y\|X)\) | \(IG(Y, X)\) | 解释 |
|---------|-------------|--------------|------|
| \(X_1\): Contains "Free" | 0.0 | **1.0** | 完美分离 ✅ |
| \(X_2\): Has Attachment | 1.0 | **0.0** | 无用特征 ❌ |
| \(X_3\): From Contact | 0.0 | **1.0** | 完美分离 ✅ |

**结论**：选择 \(X_1\) 或 \(X_3\) 作为根节点（tie）

---

## 5) Regression Trees（回归树）— 用于预测连续值

### 与分类树的区别

| 特性 | Classification Tree | Regression Tree |
|------|---------------------|-----------------|
| 目标变量 | 离散类别 | 连续数值 |
| 分裂标准 | Information Gain (Entropy) | **Variance Reduction** |
| 叶节点输出 | 类别（多数投票） | 平均值 |

### 分裂标准：Variance Reduction

#### 公式
\[
VR(Y, X) = \text{Var}(Y) - \text{Var}(Y|X)
\]

其中：
- \(\text{Var}(Y)\)：目标变量的方差
- \(\text{Var}(Y|X)\)：按特征 \(X\) 分组后的加权方差

### 示例（House Price Prediction）

#### 数据
| Size (sqft) | Bedrooms | Location | Price ($k) |
|-------------|----------|----------|------------|
| 1000 | 2 | Urban | 200 |
| 1500 | 3 | Urban | 300 |
| 2000 | 3 | Suburban | 350 |
| 2500 | 4 | Suburban | 400 |

#### 目标：预测 Price

**Step 1**：计算 \(\text{Var}(\text{Price})\)

**Step 2**：计算各特征的 Variance Reduction
- \(VR(\text{Price}, \text{Size})\)
- \(VR(\text{Price}, \text{Bedrooms})\)
- \(VR(\text{Price}, \text{Location})\)

**Step 3**：选择 VR 最大的特征分裂

---

## 6) Overfitting in Decision Trees（过拟合问题）

### 过拟合的表现
- **训练集准确率很高**（如 99%）
- **测试集准确率很低**（如 60%）
- **树非常深**（depth > 20）

### 过拟合的原因
1. **Too many features**（特征太多）
   - 解决：Feature selection（特征选择）
2. **Too few samples**（样本太少）
   - 解决：Collect more data（收集更多数据）
3. **Tree too deep**（树太深）
   - 解决：设置 `max_depth` 参数

### 解决方法

#### 方法 1：Stopping Conditions（停止条件）
- **Max depth**：`max_depth=10`（最大深度）
- **Min samples split**：`min_samples_split=20`（分裂最小样本数）
- **Min samples leaf**：`min_samples_leaf=5`（叶节点最小样本数）

#### 方法 2：Feature Reduction（特征降维）
- 从 100 个特征降到 20 个
- 使用 PCA、Feature Importance 等方法

#### 方法 3：Pruning（剪枝）
- **Pre-pruning**：训练时提前停止
- **Post-pruning**：训练后剪掉不重要的分支

---

## 7) Ensemble Methods（集成学习）— 解决 Bias-Variance Tradeoff

### Bias-Variance Tradeoff

| Model Type | Bias | Variance | Problem |
|------------|------|----------|---------|
| **Simple model**（浅树） | High | Low | Underfitting（欠拟合） |
| **Complex model**（深树） | Low | High | Overfitting（过拟合） |
| **Ensemble**（集成） | Low | Low | **最优** ✅ |

### 集成学习的思想
> **"三个臭皮匠，胜过诸葛亮"**

- **单一复杂模型**：容易过拟合
- **多个简单模型**：每个从不同角度看问题 → 投票/平均 → 更稳健

---

## 8) Bagging（Bootstrap Aggregation）— 并行集成

### 代表算法
- **Random Forest**（随机森林）

### Bagging 的步骤

#### Step 1：Bootstrap Sampling（自助采样）
从原始数据集（N 个样本）中随机抽取 \(n_1\) 个样本（**有放回抽样**）

#### Step 2：训练多个模型
- 用 \(n_1\) 个样本训练模型 \(M_1\)
- 用 \(n_2\) 个样本训练模型 \(M_2\)
- ...
- 用 \(n_h\) 个样本训练模型 \(M_h\)

#### Step 3：聚合预测结果
- **Classification**：Majority Voting（多数投票）
  - 例：10 个模型，6 个预测 Spam → 最终预测 Spam
- **Regression**：Average（平均）
  - 例：10 个模型预测 [25, 20, 30, ...] → 平均值 = 25.2

### Random Forest 的额外技巧

#### Feature Sampling（特征采样）
- 不仅随机采样样本，还随机选择特征子集
- **经验法则**：选择 \(\sqrt{p}\) 个特征
  - 例：100 个特征 → 每棵树用 10 个特征

### Bagging 的特点
1. **Models are independent**（模型独立）
2. **Training is parallel**（并行训练）
3. **Reduces variance**（降低方差 → 防止过拟合）

### Hyperparameters（超参数）
1. **Number of models** (\(h\))：多少棵树？
2. **Max depth** of each tree：每棵树多深？
3. **Sample size** (\(n_i\))：每次采样多少样本？
4. **Number of features**：每棵树用多少特征？

---

## 9) Boosting（提升法）— 串行集成

### 代表算法
- **AdaBoost**（Adaptive Boosting）
- **XGBoost**（Extreme Gradient Boosting）
- **CatBoost**
- **Gradient Boosting Machines (GBM)**

### Boosting 的核心思想
> **"从错误中学习"**

- 每个模型专注于前一个模型的错误样本
- 模型是 **sequential**（串行）的

### AdaBoost 算法步骤

#### Step 1：初始化样本权重
- 所有样本的初始权重相等：\(w_i = \frac{1}{N}\)

#### Step 2：训练第一个弱学习器
- 使用 **weak learner**（弱学习器）：depth = 1 的决策树（称为 **stump**）
- 在加权样本上训练

#### Step 3：计算模型误差
\[
\epsilon_t = \frac{\sum_{i} w_i \cdot \mathbb{1}(y_i \neq \hat{y}_i)}{\sum_{i} w_i}
\]

#### Step 4：计算模型权重
\[
\alpha_t = \frac{1}{2} \ln\left(\frac{1 - \epsilon_t}{\epsilon_t}\right)
\]

- \(\alpha_t\) 越大 → 该模型越准确 → 投票权重越高

#### Step 5：更新样本权重
- **错误分类的样本**：权重增加
- **正确分类的样本**：权重减少

\[
w_i^{(t+1)} = w_i^{(t)} \cdot \exp(\alpha_t \cdot \mathbb{1}(\text{错误}))
\]

#### Step 6：重复 Step 2-5
训练 \(T\) 个弱学习器

#### Step 7：最终预测
\[
\hat{y} = \text{sign}\left(\sum_{t=1}^{T} \alpha_t \cdot h_t(x)\right)
\]

### Boosting vs Bagging

| 特性 | Bagging | Boosting |
|------|---------|----------|
| **模型关系** | Independent（独立） | Dependent（依赖） |
| **训练方式** | Parallel（并行） | Sequential（串行） |
| **模型复杂度** | Moderate depth trees | Weak learners (stumps) |
| **解决问题** | Reduces variance | Reduces bias |
| **代表算法** | Random Forest | AdaBoost, XGBoost |
| **训练速度** | 快（并行） | 慢（串行） |

---

## 10) Summary（总结）

### Decision Trees
- **优点**：可解释、易实现、适用分类和回归
- **缺点**：容易过拟合、对特征数量敏感

### Entropy & Information Gain
- **Entropy**：衡量数据纯度（越低越纯）
- **Information Gain**：选择最佳分裂特征的标准

### Ensemble Methods
- **Bagging（随机森林）**：
  - 并行训练多个独立模型
  - 降低方差（防止过拟合）
- **Boosting（AdaBoost）**：
  - 串行训练，每个模型学习前一个的错误
  - 降低偏差（提高准确率）

### Key Takeaway
> **在实际应用中，很少单独使用决策树，而是使用集成方法（Random Forest 或 XGBoost）**

---

## 11) Code Examples

### Decision Tree (Classification)

```python
from sklearn.tree import DecisionTreeClassifier
from sklearn.model_selection import train_test_split
from sklearn.metrics import accuracy_score

# Load data
X, y = load_spam_data()  # Features: [contains_free, has_attachment, from_contact]
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2)

# Train decision tree
dt = DecisionTreeClassifier(
    max_depth=10,               # 最大深度
    min_samples_split=20,       # 分裂最小样本数
    min_samples_leaf=5,         # 叶节点最小样本数
    criterion='entropy'         # 使用 Entropy（默认是 Gini）
)
dt.fit(X_train, y_train)

# Predict
y_pred = dt.predict(X_test)
print(f"Accuracy: {accuracy_score(y_test, y_pred):.2f}")
```

### Random Forest (Bagging)

```python
from sklearn.ensemble import RandomForestClassifier

# Train Random Forest
rf = RandomForestClassifier(
    n_estimators=100,           # 100 棵树
    max_depth=10,               # 每棵树最大深度
    max_features='sqrt',        # 每棵树用 sqrt(p) 个特征
    bootstrap=True,             # 使用 Bootstrap 采样
    random_state=42
)
rf.fit(X_train, y_train)

# Predict
y_pred = rf.predict(X_test)
print(f"Accuracy: {accuracy_score(y_test, y_pred):.2f}")

# Feature importance
import pandas as pd
feature_importance = pd.DataFrame({
    'feature': ['contains_free', 'has_attachment', 'from_contact'],
    'importance': rf.feature_importances_
}).sort_values('importance', ascending=False)
print(feature_importance)
```

### AdaBoost (Boosting)

```python
from sklearn.ensemble import AdaBoostClassifier
from sklearn.tree import DecisionTreeClassifier

# Train AdaBoost
ada = AdaBoostClassifier(
    base_estimator=DecisionTreeClassifier(max_depth=1),  # Weak learner (stump)
    n_estimators=50,            # 50 个弱学习器
    learning_rate=1.0,          # 学习率
    random_state=42
)
ada.fit(X_train, y_train)

# Predict
y_pred = ada.predict(X_test)
print(f"Accuracy: {accuracy_score(y_test, y_pred):.2f}")
```

### Regression Tree

```python
from sklearn.tree import DecisionTreeRegressor

# Train regression tree
dt_reg = DecisionTreeRegressor(
    max_depth=5,
    min_samples_split=20,
    criterion='mse'             # Mean Squared Error
)
dt_reg.fit(X_train, y_train)

# Predict
y_pred = dt_reg.predict(X_test)
from sklearn.metrics import mean_squared_error
print(f"MSE: {mean_squared_error(y_test, y_pred):.2f}")
```

---

## 12) Q&A from Class

### Q1: 为什么决策树容易过拟合？
**A**: 决策树会尽可能拟合训练数据，如果不限制深度，它会为每个样本（包括噪声）创建规则，导致模型过于复杂。

### Q2: Random Forest 中每棵树用多少特征？
**A**: **经验法则**：\(\sqrt{p}\)（\(p\) 是总特征数）
- 例：100 个特征 → 每棵树用 10 个特征
- 1000 个特征 → 每棵树用 31 个特征

### Q3: Bagging 和 Boosting 哪个更好？
**A**: 
- **Bagging（Random Forest）**：适合高方差模型（容易过拟合）
- **Boosting（XGBoost）**：适合高偏差模型（欠拟合）
- **实际应用**：XGBoost 在 Kaggle 竞赛中表现更好

### Q4: 决策树可以处理缺失值吗？
**A**: 标准决策树不能直接处理缺失值，需要预处理（填充或删除）。但 XGBoost 和 CatBoost 可以自动处理缺失值。

---

## Action Items（待办事项）

- [ ] 复习 Entropy 和 Information Gain 的公式
- [ ] 手动计算一个小数据集的信息增益
- [ ] 实现一个简单的决策树（不用库）
- [ ] 准备期中考试（Feb 23rd）
- [ ] 阅读 Random Forest 和 XGBoost 的论文（可选）

---

## 考点预测（Midterm Preparation）

### 高频考点
1. **Entropy 和 Information Gain 的计算**（手算）
2. **决策树构建过程**（给定数据集，画出决策树）
3. **Bagging vs Boosting 的区别**（概念题）
4. **Overfitting 的识别和解决方法**（简答题）

### 复习重点
- 熵的公式和物理意义
- 信息增益的计算步骤
- Random Forest 的超参数
- AdaBoost 的权重更新规则
