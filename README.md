# CSCI 6886 — Big Data Analytics | Review Kit

FDU 研究生大数据分析课程复习资料。包含课堂笔记、往年真题、PySpark 实验、聚类/决策树算法、AI 辅助复习提示词。

## Quick Start — 怎么用这个 repo 复习

1. 打开 `generated/BigData-Midterm-Study-Plan.md` — Midterm 复习计划 + 文件索引 + AI 提示词
2. 先做真题概念复习：`materials/quizzes/` 里的 Quiz#1（PySpark + K-means）
3. 按优先级刷：Entropy/IG 手算 → Bagging vs Boosting → K-means 概念 → PySpark → Big Data 基础
4. 复制提示词喂给任何 AI（Claude / ChatGPT / Copilot），AI 会用苏格拉底式提问帮你练习

## Midterm Exam Info

| Item | Detail |
|------|--------|
| Course | CSCI 6886 V1 — Big Data Analytics |
| Midterm | Feb 23, 2026 (~25 MCQ) |
| Coverage | **Week01–Week05 only** |

### Week01-05 Topics (Midterm Scope)

| Week | Topic | Key Exam Content |
|------|-------|-----------------|
| 01 | Big Data Introduction | 3V, Hadoop (HDFS/MapReduce/YARN), Spark vs MapReduce |
| 02 | Python & PySpark | SparkSession, DataFrame, **filter (& not and!)**, cast |
| 03 | K-means Clustering | **Euclidean distance**, SSE, Elbow, K-means++, **hierarchical** |
| 04 | PySpark Operations | Multi-condition filter, **fillna**, Join (4 types), **GroupBy+Agg** |
| 05 | Decision Trees & Ensemble | **Entropy**, **Information Gain**, Bagging vs Boosting |

### Future Exams (not in Midterm)

| Exam | Format | Key Topics |
|------|--------|-----------|
| **Quiz#1** | PySpark code (25pts) + K-means/Hierarchical calc (25pts) | Handwritten code + Euclidean distance |
| **Quiz#2** | Neural Network forward/backprop (45pts!) + SVD MCQ (5pts) | **Bring calculator!** |
| **Final** | MCQ + 4 computation problems | **Dimensionality Reduction / SVD / CUR** |

> Neural Networks, SVD/CUR, Gradient Descent are **not** covered in Week01-05 and will **not** appear on the Midterm.

## Repo Structure

```
.
├── README.md                          ← you are here
├── index.yaml                         ← course config (weeks, topics, file mappings)
│
├── generated/                         ← AI-generated study materials
│   ├── BigData-Midterm-Study-Plan.md  ← START HERE: plan + file index + AI prompts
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
│   ├── quizzes/                       ← past quiz papers (Fall 2025)
│   │   ├── Quiz-*-G1-Solutions.pdf    ← Quiz#1 G1 with answers (PySpark + K-means)
│   │   ├── Quiz-*-G2-Solutions.pdf    ← Quiz#1 G2 with answers
│   │   ├── Quiz2-*-G1.pdf            ← Quiz#2 G1 (Neural Network + SVD) — NOT midterm
│   │   └── Quiz2-*-G2.pdf            ← Quiz#2 G2 — NOT midterm
│   ├── slides/                        ← lecture slides (PDF/PPTX)
│   └── handouts/                      ← Jupyter notebooks (hands-on labs)
│
├── assignment/                        ← homework
│   ├── assignment2.ipynb              ← PySpark DataFrame assignment
│   └── data/                          ← assignment datasets
│
└── MRTest/                            ← MapReduce WordCount (Java + Maven)
```

## For AI Agents — Context Prompt

> If you are an AI agent helping a student review for the **Midterm** (Feb 23, ~25 MCQ), start by reading `generated/BigData-Midterm-Study-Plan.md`. The Midterm covers **only Week01-05**: Big Data basics, PySpark, K-means clustering, hierarchical clustering, Decision Trees (Entropy/IG), and Ensemble methods (Bagging/Boosting). **Do NOT quiz the student on Neural Networks, SVD, CUR, or Gradient Descent** — those topics are not in the Midterm scope. Past quiz papers are in `materials/quizzes/` (Quiz#1 is concept-relevant; Quiz#2 is NOT midterm material).

## Key Formulas (Midterm scope)

```
Decision Tree:
  H(Y) = -Σ pᵢ log₂(pᵢ)          (entropy)
  IG(Y,X) = H(Y) - H(Y|X)        (information gain)

Ensemble:
  αₜ = ½ ln((1-εₜ)/εₜ)           (AdaBoost weight)
  features_per_tree = √p           (Random Forest)

Clustering:
  d(x,y) = √(Σ(xₖ-yₖ)²)         (Euclidean distance)
  center = (1/|C|) Σxᵢ            (centroid update)
  SSE = Σ Σ ||xᵢ - centerⱼ||²    (K-means objective)

PySpark:
  df.filter((df["A"] > 5) & (df["B"] < 10))  # parentheses required!
  df.groupBy("col").agg(avg("val").alias("name"))
```

## License

Educational use only. Course materials belong to FDU and the instructor.
