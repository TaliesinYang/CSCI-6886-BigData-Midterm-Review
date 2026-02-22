# Week 03: Vocabulary - K-means Clustering

## Core Clustering Terms

| Term | Definition | Context/Example |
|------|------------|-----------------|
| **K-means** | Partitioning clustering algorithm that divides n points into k clusters | Most popular clustering algorithm for large datasets |
| **Centroid** | Center point of a cluster; mean/average of all points in that cluster | "Update centroid by taking average of points within cluster" |
| **Cluster** | Group of similar data points | K-means creates k non-overlapping clusters |
| **Convergence** | State when algorithm stops improving; centroids no longer move | "Until the center doesn't change, then you can stop" |
| **Iteration** | One cycle of assigning points + updating centroids | "Repeat steps 2 and 3 until convergence" |
| **SSE (Sum of Squared Errors)** | Total squared distance from all points to their centroids | `Σ(xi - centerj)²` - lower is better |
| **Prototype** | Another term for centroid | Used interchangeably with "centroid" |
| **Assignment Step** | Assigning each point to nearest centroid | Step 2 of K-means algorithm |
| **Update Step** | Recalculating centroids as mean of assigned points | Step 3 of K-means algorithm |

---

## Initialization Methods

| Term | Definition | Context |
|------|------------|---------|
| **Random Initialization** | Select k centroids randomly from data | Simple but risky; may cluster centroids together |
| **Uniform Distribution** | Spread k centroids evenly across data space | "Every state should have its own center" |
| **K-means++** | Smart initialization: 1st random, rest far from previous | Best practice; faster convergence |
| **Hierarchical Seeding** | Use hierarchical clustering on sample to find initial centroids | Sample → hierarchical → seeds for K-means |
| **Cold Start** | Starting with poor initial centroids | Results in longer convergence or local optima |

---

## K Selection & Optimization

| Term | Definition | Context |
|------|------------|---------|
| **Elbow Method** | Technique to find optimal k by plotting SSE vs k; look for "elbow" | "Cut point where adding clusters doesn't help" |
| **Elbow Point** | K value where SSE stops decreasing significantly | Optimal k in elbow plot |
| **Optimal K** | Best number of clusters for given dataset | Found via elbow method or domain knowledge |
| **Underfitting** | Too few clusters (k too small); high SSE | k=2 when data has 5 natural groups |
| **Overfitting** | Too many clusters (k too large); diminishing returns | k=10 when data only has 3 groups |
| **Granularity** | Level of detail in clustering | "Too fine granular" = too many tiny clusters |

---

## Data Shapes & Applicability

| Term | Definition | Context |
|------|------------|---------|
| **Convex Cluster** | Circular/elliptical shape; can be separated by straight lines | K-means works well for convex clusters |
| **Non-convex Cluster** | Arbitrary/nested shapes; cannot be linearly separated | Concentric circles, crescent/moon shapes |
| **Well-separated** | Clusters with clear boundaries and gaps between them | Ideal for K-means |
| **Nested Data** | One cluster inside another (concentric) | K-means fails; use hierarchical |
| **Crescent/Moon Shape** | Elongated curved cluster | K-means fails; tries to split with straight line |
| **Circular Boundary** | K-means always tries to find round/elliptical clusters | Limitation: can't handle arbitrary shapes |

---

## Alternative Methods

| Term | Definition | Context |
|------|------------|---------|
| **Hierarchical Clustering** | Builds tree of clusters by merging (agglomerative) or splitting (divisive) | Works for any shape, including non-convex |
| **Agglomerative Method** | Bottom-up hierarchical: start with each point as cluster, merge | Professor's recommendation for non-convex data |
| **Dendrogram** | Tree diagram showing hierarchical clustering results | Can choose k by cutting tree at different heights |
| **DBSCAN** | Density-based clustering (not covered in detail) | Alternative for arbitrary shapes |

---

## Distance Metrics

| Term | Definition | Formula |
|------|------------|---------|
| **Euclidean Distance** | Straight-line distance between two points | `sqrt((x1-x2)² + (y1-y2)²)` |
| **Manhattan Distance** | Sum of absolute differences (also called L1 or absolute error) | `\|x1-x2\| + \|y1-y2\|` |
| **Squared Error** | Square of distance (used in SSE calculation) | `(xi - centerj)²` |
| **Distance Metric** | Function to measure dissimilarity between points | Euclidean, Manhattan, cosine, etc. |

---

## Performance & Complexity

| Term | Definition | Context |
|------|------------|---------|
| **Local Optima** | Suboptimal solution (not global best) | Poor initialization can trap algorithm |
| **Global Optimum** | Best possible solution across all possibilities | K-means not guaranteed to find it |
| **Complexity** | Computational cost of algorithm | K-means: O(n·k·i) where i=iterations |
| **Scalability** | Ability to handle large datasets | K-means scales well (linear in n) |
| **Convergence Speed** | How quickly algorithm reaches stable state | K-means++ converges faster than random |

---

## Key Phrases to Remember

| Phrase | Meaning/Context |
|--------|-----------------|
| **"Every state should have its own center"** | Uniform distribution principle for initialization |
| **"As far away as possible from previous points"** | K-means++ selection rule for centroids 2 through k |
| **"Until the center doesn't change"** | Convergence criterion for K-means |
| **"Elbow shape"** | Shape of SSE vs k plot; bend indicates optimal k |
| **"Circular/convex clusters"** | Data shape requirement for K-means to work well |
| **"If K-means is OK, hierarchical is OK too"** | Hierarchical works everywhere K-means works |
| **"If K-means fails, use hierarchical"** | Solution for non-convex data |
| **"Random initialization has its own cost"** | Poor init → longer convergence, local optima |
| **"Distribute uniformly"** | Better than random for initial centroids |
| **"Too much fine granular"** | Too many clusters (overfitting) |

---

## Algorithm Steps (Terminology)

| Step | Term | Action |
|------|------|--------|
| **Step 0** | Initialization | Select k initial centroids |
| **Step 1** | Assignment | Assign each point to nearest centroid |
| **Step 2** | Update | Recalculate centroids (mean of points) |
| **Step 3** | Check | Test for convergence; if not, goto Step 1 |
| **Termination** | Stop condition | Centroids unchanged OR max iterations reached |

---

## Common Mistakes to Avoid

| Mistake | Why It's Wrong | Correct Approach |
|---------|----------------|------------------|
| **Using pure random initialization** | May cluster all centroids together | Use K-means++ or uniform distribution |
| **Not checking for optimal k** | Wrong k leads to poor results | Always use elbow method to find k |
| **Applying K-means to nested data** | K-means only handles convex clusters | Use hierarchical for non-convex shapes |
| **Stopping after 1 iteration** | Algorithm needs multiple iterations to converge | Run until centroids stable or max iterations |
| **Ignoring visualization** | Can't see data shape (2D vs >2D) | Use elbow plot when visual inspection impossible |
| **Normalizing after clustering** | Distance calculations need normalized data first | Normalize before running K-means |

---

## Comparison Table: K-means vs Hierarchical

| Aspect | K-means | Hierarchical |
|--------|---------|--------------|
| **Initialization** | Required (use K-means++) | Not needed |
| **K Selection** | Must specify k upfront (use elbow) | Flexible (cut dendrogram anywhere) |
| **Data Shape** | Convex/circular only | Any shape (convex + non-convex) |
| **Speed** | Fast O(n·k·i) | Slower O(n²log n) |
| **Scalability** | Good for large data | Limited by O(n²) |
| **Deterministic** | No (depends on init) | Yes (same result every run) |
| **Interpretability** | Simple clusters | Hierarchical structure (tree) |

---

## Mathematical Notation

| Symbol | Meaning | Example |
|--------|---------|---------|
| **k** | Number of clusters | k=5 means 5 clusters |
| **n** | Number of data points | n=1000 means 1000 points |
| **xi** | i-th data point | x1, x2, ..., xn |
| **centerj** | Centroid of j-th cluster | center1, center2, ..., centerk |
| **Σ** | Sum (sigma) | Σ(xi - centerj)² = sum all squared errors |
| **\|\|x - y\|\|** | Distance between x and y | Euclidean or Manhattan |
| **i** | Iteration count | Algorithm runs i iterations until convergence |

---

## Visual Concepts (Described)

### Elbow Plot
```
SSE
 |
 |  ●
 |    ●
 |      ●
 |         ●───●───● ← Elbow (optimal k)
 |__________________
     2  3  4  5  6  7  k
```
**Interpretation**: Before elbow = rapid improvement; after elbow = diminishing returns

### Convex vs Non-convex
```
CONVEX (K-means OK):        NON-CONVEX (K-means fails):
   ○ ○ ○      ● ●                 ○ ○ ○
   ○ ○        ● ●               ○       ○
   ○ ○        ● ●             ○  ●●●●  ○
                                ○     ○
                                  ○ ○
```

### K-means++ Initialization
```
Step 1: Select first random
   ●₁ (random)

Step 2: Select second far from first
   ●₁        ●₂ (far from ●₁)

Step 3: Select third far from both
   ●₁        ●₂
        ●₃ (far from both)
```

---

## Assignment-Related Terms (If Applicable)

| Term | Definition | Note |
|------|------------|------|
| **Clustering Assignment** | Homework mentioned at end of lecture | Details not specified in recording |
| **Implementation** | Code K-means or hierarchical | Check course materials for specifics |
| **Evaluation** | Measure clustering quality (SSE, silhouette) | Likely part of assignment |
