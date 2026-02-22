# Week 05 Decision Trees & Ensemble Methods

## Decision Trees

### 定义
- 树形分类/回归模型
- 可解释性强（非黑盒）

### 组成部分
- Root Node（根节点）
- Internal Nodes（内部节点）
- Leaf Nodes（叶节点）
- Branches（分支）

### 优缺点
- 优：可解释、易实现
- 缺：容易过拟合、贪心算法

## Entropy（熵）

### 定义
- 数据不纯度的度量
- H(Y) = -Σ pi log₂(pi)

### 取值
- 0：完全纯（同一类）
- 1：完全不纯（二分类 50-50）
- 口诀：Entropy 越低越好

## Information Gain（信息增益）

### 定义
- 分裂后 Entropy 的减少量
- IG(Y,X) = H(Y) - H(Y|X)

### 使用
- 选择 IG 最大的特征分裂
- 贪心策略（局部最优）

## Ensemble Methods

### Bagging（并行）
- Bootstrap 采样 + 投票
- Random Forest 是典型代表
- 减少 variance

### Boosting（串行）
- 每轮关注上轮错误
- AdaBoost, Gradient Boosting
- 减少 bias

### 对比
- Bagging：民主投票
- Boosting：从错误中学习
- Bagging 并行，Boosting 串行

## Random Forest

### 特点
- 多棵决策树 + 投票
- 每棵树用随机特征子集
- √p 特征（经验法则）

### 优势
- 减少过拟合
- 不需要特征缩放
- 处理高维数据

## 过拟合与正则化

### 过拟合
- 训练准确率高，测试低
- 树太深 → 学习噪声

### 防止方法
- Max depth：限制深度
- Min samples：最少样本数
- Pruning：剪枝
- Ensemble：集成方法

## 考试重点

### 必考
- Entropy 计算
- Information Gain 计算
- 决策树构建

### 重要
- Bagging vs Boosting 对比
- 识别过拟合
- Random Forest 特点

## 课程资源

### 笔记
- [[Week05/notes|完整笔记]]
- [[Week05/vocabulary|术语表]]
- [[Week05/qa-summary|QA总结]]
- [[Week05/Reminders|重点提醒]]
