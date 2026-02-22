# CSCI 6886 — Big Data Analytics | Review Kit

FDU 研究生大数据分析课程复习资料。包含课堂笔记、往年真题、PySpark 实验、聚类/决策树/神经网络算法、AI 辅助复习提示词。

## Quick Start — 怎么用这个 repo 复习

1. 打开 `generated/BigData-Midterm-Study-Plan.md` — 完整复习计划 + 文件索引 + 10 个 AI 提示词
2. 先做真题：`materials/quizzes/` 里有 4 份往年 Quiz（含答案）
3. 按优先级刷：NN 前向/反向传播 → PySpark 代码 → K-means 手算 → Entropy/IG → SVD/CUR
4. 复制提示词喂给任何 AI（Claude / ChatGPT / Copilot），AI 会用苏格拉底式提问帮你练习

## Exam Info

| Item | Detail |
|------|--------|
| Course | CSCI 6886 V1 — Big Data Analytics |
| Midterm | Feb 23, 2026 (~25 MCQ) |
| Coverage | Week01–Week05 + Neural Networks + SVD |

### Exam Pattern (based on Fall 2025)

| Exam | Format | Key Topics |
|------|--------|-----------|
| **Midterm** | ~25 MCQ | All topics covered |
| **Quiz#1** | PySpark code (25pts) + K-means/Hierarchical calc (25pts) | Handwritten code + Euclidean distance |
| **Quiz#2** | Neural Network forward/backprop (45pts!) + SVD MCQ (5pts) | **Bring calculator!** |
| **Final** | MCQ + 4 computation problems | **Dimensionality Reduction / SVD / CUR** |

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
├── materials/
│   ├── quizzes/                       ← ⭐ past quiz papers (Fall 2025)
│   │   ├── Quiz-*-G1-Solutions.pdf    ← Quiz#1 G1 with answers (PySpark + K-means)
│   │   ├── Quiz-*-G2-Solutions.pdf    ← Quiz#1 G2 with answers
│   │   ├── Quiz2-*-G1.pdf            ← Quiz#2 G1 (Neural Network + SVD)
│   │   └── Quiz2-*-G2.pdf            ← Quiz#2 G2
│   ├── slides/                        ← lecture slides (PDF/PPTX)
│   └── handouts/                      ← Jupyter notebooks (hands-on labs)
│
├── assignment/                        ← homework
│   ├── assignment2.ipynb              ← PySpark DataFrame assignment
│   └── data/                          ← assignment datasets
│
└── MRTest/                            ← MapReduce WordCount (Java + Maven)
```

## Week-by-Week Topics

| Week | Date | Topic | Key Exam Content |
|------|------|-------|-----------------|
| 01 | Jan 14 | Big Data Introduction | 3V, Hadoop (HDFS/MapReduce/YARN), Spark vs MapReduce |
| 02 | Jan 21 | Python & PySpark | SparkSession, DataFrame, **filter (& not and!)**, cast |
| 03 | Jan 28 | K-means Clustering | **Euclidean distance**, SSE, Elbow, K-means++, **hierarchical** |
| 04 | Feb 04 | PySpark Operations | Multi-condition filter, **fillna**, Join (4 types), **GroupBy+Agg** |
| 05 | Feb 11 | Decision Trees & Ensemble | **Entropy**, **Information Gain**, Bagging vs Boosting |
| — | — | Neural Networks | **Feedforward + Backpropagation** (Quiz#2, 45pts!) |
| — | — | SVD / CUR | **Dimensionality Reduction** (Final exam key topic) |

## For AI Agents — Context Prompt

> If you are an AI agent helping a student review, start by reading `generated/BigData-Midterm-Study-Plan.md`. It contains the complete study plan, file paths, and 10 copy-paste prompts for Socratic review. The highest-stakes topic is **Neural Network forward/backpropagation** (Quiz#2 = 45/50 pts). For the final exam, **SVD/CUR and Dimensionality Reduction** are the key computation topics. Past quiz papers are in `materials/quizzes/`.

## Key Formulas (quick reference)

```
Neural Network:
  z⁽¹⁾ = W⁽¹⁾·x + b⁽¹⁾           (hidden layer weighted sum)
  a⁽¹⁾ = σ(z⁽¹⁾) = 1/(1+e^(-z))  (sigmoid activation)
  ŷ = W⁽²⁾·a⁽¹⁾ + b⁽²⁾           (output, no activation)
  L = ½(y-ŷ)²                     (MSE loss)
  ∂L/∂wⱼ = (ŷ-y)·aⱼ              (gradient for last layer)
  w_new = w_old - η·∂L/∂w         (weight update)

Decision Tree:
  H(Y) = -Σ pᵢ log₂(pᵢ)          (entropy)
  IG(Y,X) = H(Y) - H(Y|X)        (information gain)

Clustering:
  d(x,y) = √(Σ(xₖ-yₖ)²)         (Euclidean distance)
  center = (1/|C|) Σxᵢ            (centroid update)

SVD:
  A = UΣVᵀ                        (full SVD)
  A ≈ UₖΣₖVₖᵀ                    (truncated, k = latent features)

PySpark:
  df.filter((df["A"] > 5) & (df["B"] < 10))  # parentheses required!
  df.groupBy("col").agg(avg("val").alias("name"))
```

## License

Educational use only. Course materials belong to FDU and the instructor.
