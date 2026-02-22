# CSCI 6886 — Big Data Analytics | Midterm Review Kit

FDU 研究生大数据分析课程复习资料。包含 5 周课堂笔记、PySpark 实验、聚类与决策树算法、AI 辅助复习提示词。

## Quick Start — 怎么用这个 repo 复习

1. 打开 `generated/BigData-Midterm-Study-Plan.md` — 里面有完整的复习计划、文件索引、和 9 个 AI 提示词
2. 按优先级刷：Entropy/IG 手算 → Decision Tree → Bagging vs Boosting → K-means → PySpark
3. 复制提示词喂给任何 AI（Claude / ChatGPT / Copilot），AI 会用苏格拉底式提问帮你练习

## Exam Info

| Item | Detail |
|------|--------|
| Course | CSCI 6886 V1 — Big Data Analytics |
| Midterm | Feb 23, 2026 |
| Coverage | Week01–Week05 |

### Likely Exam Topics (based on professor emphasis)

- **Entropy & Information Gain**: hand-calculate H(Y), H(Y|X), IG; choose root node
- **Decision Tree Construction**: given data → build tree; stopping conditions; classification vs regression
- **Bagging vs Boosting**: parallel vs sequential, variance vs bias, Random Forest vs AdaBoost
- **K-means Clustering**: algorithm steps, SSE, Elbow Method, K-means++, convex limitation
- **PySpark Operations**: filtering (& not and, parentheses), fillna, Join, GroupBy+Agg
- **Big Data Concepts**: 3V, Hadoop ecosystem, Spark vs MapReduce

## Repo Structure

```
.
├── README.md                          ← you are here
├── index.yaml                         ← course config (weeks, topics, file mappings)
│
├── generated/                         ← AI-generated study materials
│   ├── BigData-Midterm-Study-Plan.md  ← ⭐ START HERE: plan + file index + AI prompts
│   │
│   └── Week01–05/                     ← per-week generated notes
│       ├── notes.md                   ← detailed lecture notes
│       ├── Reminders.md               ← exam-focused review + common mistakes
│       ├── qa-summary.md              ← classroom Q&A summary
│       ├── vocabulary.md              ← key terms (EN/CN bilingual)
│       ├── WeekXX-MindMap.md          ← topic mind map (markdown)
│       ├── WeekXX-Canvas.canvas       ← topic mind map (Obsidian Canvas)
│       └── transcripts/               ← lecture transcript text files
│
├── materials/                         ← original course materials
│   ├── slides/                        ← lecture slides (PDF/PPTX)
│   │   ├── Lecture 01-intro.pdf       ← Big Data intro + Hadoop + Spark
│   │   ├── Lecture 02-clustering.pptx ← K-means + hierarchical clustering
│   │   ├── Lecture 03-Decision Trees.pptx ← Decision Trees + Ensemble
│   │   └── Decision tree_Examples.pdf ← Decision Tree worked examples
│   └── handouts/                      ← Jupyter notebooks (hands-on labs)
│       ├── PySpark_Fundamentals.ipynb
│       ├── Pyspark_Fundamentals_2.ipynb
│       ├── hierarchical_vs_kmeans.ipynb
│       └── Decision_Tree_example.ipynb
│
├── assignment/                        ← homework
│   ├── assignment2.ipynb              ← PySpark DataFrame assignment
│   └── data/                          ← assignment datasets
│
└── MRTest/                            ← MapReduce WordCount (Java + Maven)
    ├── src/.../WordCount.java
    └── README.md
```

## Week-by-Week Topics

| Week | Date | Topic | Key Exam Content |
|------|------|-------|-----------------|
| 01 | Jan 14 | Big Data Introduction | 3V, Hadoop (HDFS/MapReduce/YARN), Spark vs MapReduce |
| 02 | Jan 21 | Python & PySpark | SparkSession, DataFrame, filter, cast, data cleaning |
| 03 | Jan 28 | K-means Clustering | SSE, **Elbow Method**, K-means++, convex limitation, hierarchical |
| 04 | Feb 04 | PySpark Operations | Multi-condition filter, **fillna**, Join (4 types), GroupBy+Agg |
| 05 | Feb 11 | Decision Trees & Ensemble | **Entropy**, **Information Gain**, Bagging/Boosting, Random Forest, AdaBoost |

## For AI Agents — Context Prompt

> If you are an AI agent helping a student review, start by reading `generated/BigData-Midterm-Study-Plan.md`. It contains the complete study plan, file paths for all materials, and 9 copy-paste prompts for Socratic-style review sessions. The most important exam topics are Entropy & Information Gain calculation and Bagging vs Boosting comparison — the professor emphasized these repeatedly.

## Key Formulas (quick reference)

```
Entropy:              H(Y) = -Σ pᵢ log₂(pᵢ)
Conditional Entropy:  H(Y|X) = Σ p(x) · H(Y|X=x)
Information Gain:     IG(Y, X) = H(Y) - H(Y|X)
Variance Reduction:   VR(Y, X) = Var(Y) - Var(Y|X)

AdaBoost Weight:      αₜ = ½ ln((1-εₜ)/εₜ)
Random Forest:        features_per_tree = √p

K-means SSE:          SSE = Σ Σ ||xᵢ - centerⱼ||²
Euclidean Distance:   d(x,y) = √(Σ(xₖ-yₖ)²)
Centroid Update:      center = (1/|C|) Σxᵢ

PySpark Filter:       df.filter((df["A"] > 5) & (df["B"] < 10))  # parentheses required!
PySpark GroupBy:      df.groupBy("col").agg(avg("val").alias("name"))
```

## License

Educational use only. Course materials belong to FDU and the instructor.
