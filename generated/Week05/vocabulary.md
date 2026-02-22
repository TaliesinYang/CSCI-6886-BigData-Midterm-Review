# Week 05: Vocabulary - Decision Trees & Ensemble Methods

## Core Decision Tree Terms

| Term | Definition | Context/Example |
|------|------------|-----------------|
| **Decision Tree** | Tree-structured model for classification/regression | "We use decision trees for both classification and regression problems" |
| **Classification** | Predicting discrete categories/labels | Spam detection (spam vs not spam) |
| **Regression** | Predicting continuous numerical values | House price prediction |
| **Root Node** | First splitting condition at top of tree | "x1 < b1 is the root node" |
| **Internal Node** | Node with splitting condition (not leaf) | "Each internal node has a condition" |
| **Leaf Node** | Terminal node with final prediction | "All leaves should be pure (same class)" |
| **Branch** | Path from one node to another | "If greater than b1, go to left branch" |
| **Split** | Dividing data based on a condition | "Split data into left and right subtrees" |
| **Pure** | All samples in node belong to same class | "When entropy = 0, the node is pure" |
| **Interpretable** | Easy to understand and explain | "Decision trees are interpretable, unlike black-box models" |

---

## Entropy & Information Theory

| Term | Definition | Context |
|------|------------|---------|
| **Entropy** | Measure of impurity/disorder in data | "Entropy tells us how pure our data is" |
| **Information Gain** | Reduction in entropy after split | "Choose feature with highest information gain" |
| **Conditional Entropy** | Entropy of Y given X | \(H(Y\|X)\) = weighted average entropy after split |
| **Impurity** | Degree of mixing different classes | "High entropy = high impurity = mixed classes" |
| **Purity** | Degree of homogeneity in data | "Low entropy = high purity = same class" |
| **Variance** | Measure of data spread (for regression) | "For regression trees, use variance instead of entropy" |
| **Variance Reduction** | Decrease in variance after split | "Similar to information gain, but for regression" |
| **Log Base 2** | Logarithm with base 2 | "Entropy uses log₂, so max entropy for binary = 1" |

---

## Tree Construction

| Term | Definition | Context |
|------|------------|---------|
| **Greedy Algorithm** | Choose locally optimal feature at each step | "Decision trees use greedy approach (not global optimum)" |
| **Recursive Splitting** | Repeatedly split subtrees until stopping condition | "Build tree recursively: split → split subtrees → ..." |
| **Stopping Condition** | Criteria to stop splitting | "Stop when: pure nodes, max depth, min samples" |
| **Max Depth** | Maximum levels in tree | "Hyperparameter: max_depth=10 limits tree depth" |
| **Min Samples Split** | Minimum samples required to split node | "Don't split if node has < 20 samples" |
| **Min Samples Leaf** | Minimum samples required in leaf | "Each leaf must have ≥ 5 samples" |
| **Pruning** | Removing branches to prevent overfitting | "Pre-pruning (during) vs post-pruning (after)" |
| **Feature Selection** | Choosing which feature to split on | "Use information gain to select best feature" |

---

## Overfitting & Underfitting

| Term | Definition | Context |
|------|------------|---------|
| **Overfitting** | Model too complex, learns noise | "Deep tree overfits: 99% train, 60% test accuracy" |
| **Underfitting** | Model too simple, can't capture pattern | "Shallow tree underfits: 70% train, 68% test" |
| **Bias** | Error from overly simple model | "High bias = simple model = underfitting" |
| **Variance** | Error from overly complex model | "High variance = complex model = overfitting" |
| **Bias-Variance Tradeoff** | Balance between bias and variance | "Simple → high bias; complex → high variance" |
| **Noise** | Random errors or outliers in data | "Overfitting occurs when model learns noise" |
| **Generalization** | Model's ability to work on new data | "Good model generalizes well to test set" |
| **Training Error** | Error on training data | "Overfitting: very low training error" |
| **Test Error** | Error on test/validation data | "Overfitting: high test error" |

---

## Ensemble Methods - General

| Term | Definition | Context |
|------|------------|---------|
| **Ensemble** | Combination of multiple models | "Ensemble = multiple simple models voting together" |
| **Aggregation** | Combining predictions from multiple models | "Aggregation via voting (classification) or averaging (regression)" |
| **Weak Learner** | Simple model with modest performance | "Depth-1 tree (stump) is a weak learner" |
| **Strong Learner** | Ensemble of weak learners | "Combine 100 weak learners → strong learner" |
| **Majority Voting** | Choose class with most votes | "10 models: 6 vote 'spam' → final = spam" |
| **Averaging** | Mean of predictions (regression) | "10 models predict [25, 20, 30] → average = 25" |
| **Weighted Voting** | Voting with model weights | "Better models get higher weight in voting" |

---

## Bagging (Bootstrap Aggregation)

| Term | Definition | Context |
|------|------------|---------|
| **Bagging** | Bootstrap Aggregation | "Train multiple models on random samples, then aggregate" |
| **Bootstrap** | Random sampling with replacement | "Sample 100 points from 1000 (can repeat)" |
| **Random Forest** | Bagging with decision trees | "Most popular ensemble method" |
| **Bootstrap Sample** | Subset created by bootstrap sampling | "Each tree trained on different bootstrap sample" |
| **Feature Sampling** | Randomly select subset of features | "Each tree uses √p features (p = total features)" |
| **Parallel Training** | Models trained independently | "All trees trained in parallel (fast)" |
| **Independent Models** | Models don't depend on each other | "Bagging models are independent" |
| **Out-of-Bag (OOB)** | Samples not used in bootstrap | "Can use OOB samples for validation" |

---

## Boosting

| Term | Definition | Context |
|------|------------|---------|
| **Boosting** | Sequential ensemble learning from mistakes | "Each model focuses on previous model's errors" |
| **AdaBoost** | Adaptive Boosting | "Classic boosting algorithm" |
| **XGBoost** | Extreme Gradient Boosting | "State-of-the-art boosting (Kaggle winner)" |
| **Gradient Boosting** | Boosting via gradient descent | "Optimize loss function step by step" |
| **CatBoost** | Categorical Boosting | "Handles categorical features well" |
| **Sequential Training** | Models trained one after another | "Must train M₁ before M₂" |
| **Dependent Models** | Each model depends on previous | "M₂ learns from M₁'s mistakes" |
| **Stump** | Decision tree with depth = 1 | "AdaBoost uses stumps as weak learners" |
| **Sample Weight** | Importance weight for each sample | "Increase weight of misclassified samples" |
| **Model Weight (α)** | Voting weight for each model | "Better models get higher α" |
| **Error Rate (ε)** | Fraction of misclassified samples | "ε = (weighted errors) / (total weights)" |
| **Learning Rate** | Step size in boosting | "Smaller learning rate = more iterations needed" |
| **Adaptive** | Adjusts based on previous errors | "AdaBoost adaptively reweights samples" |

---

## Hyperparameters

| Term | Definition | Context |
|------|------------|---------|
| **Hyperparameter** | Model setting chosen before training | "max_depth, n_estimators are hyperparameters" |
| **n_estimators** | Number of trees in ensemble | "Random Forest: n_estimators=100 means 100 trees" |
| **max_depth** | Maximum tree depth | "Limit depth to prevent overfitting" |
| **max_features** | Max features to consider per split | "Random Forest: max_features='sqrt'" |
| **learning_rate** | Boosting step size | "Lower rate = more stable, but slower" |
| **criterion** | Split quality measure | "Classification: 'entropy' or 'gini'; Regression: 'mse'" |
| **Hyperparameter Tuning** | Finding optimal hyperparameter values | "Try different depths (10, 11, 12) and pick best" |

---

## Algorithms & Techniques

| Term | Definition | Formula/Example |
|------|------------|-----------------|
| **Gini Impurity** | Alternative to entropy | \(\text{Gini} = 1 - \sum p_i^2\) |
| **Entropy Formula** | \(H(Y) = -\sum p_i \log_2(p_i)\) | Binary: max = 1 when p=0.5 |
| **Information Gain** | \(IG = H(Y) - H(Y\|X)\) | Higher IG = better feature |
| **Variance Reduction** | \(VR = \text{Var}(Y) - \text{Var}(Y\|X)\) | For regression trees |
| **AdaBoost Weight** | \(\alpha_t = \frac{1}{2}\ln\frac{1-\epsilon_t}{\epsilon_t}\) | Model weight based on error |
| **Sample Reweighting** | \(w_i^{(t+1)} = w_i^{(t)} \cdot e^{\alpha_t \cdot \mathbb{1}(\text{error})}\) | Increase weight if misclassified |

---

## Key Phrases to Remember

| Phrase | Meaning/Context |
|--------|-----------------|
| **"Entropy shows purity"** | Low entropy = pure data (same class) |
| **"Information gain tells which feature is important"** | Choose feature with highest IG |
| **"Decision tree is prone to overfitting"** | Needs pruning or depth limits |
| **"Random forest rarely used alone in practice"** | Always use ensemble methods |
| **"Bagging: parallel, independent models"** | Random Forest trains trees in parallel |
| **"Boosting: sequential, dependent models"** | AdaBoost trains trees one by one |
| **"Three stooges better than one genius"** | Professor's analogy for ensemble learning |
| **"Weak learners together are strong"** | Ensemble power |
| **"Each model looks from different angle"** | Why ensembles work |
| **"Take square root of p features"** | Random Forest feature selection rule |

---

## Bagging vs Boosting Summary Table

| Aspect | Bagging | Boosting |
|--------|---------|----------|
| **Training** | Parallel | Sequential |
| **Models** | Independent | Dependent |
| **Sampling** | Random with replacement | Weighted by previous errors |
| **Model Complexity** | Moderate depth trees | Weak learners (stumps) |
| **Reduces** | Variance (overfitting) | Bias (underfitting) |
| **Example** | Random Forest | AdaBoost, XGBoost |
| **Speed** | Fast (parallel) | Slower (sequential) |
| **Aggregation** | Equal weights | Weighted by accuracy |

---

## Common Mistakes to Avoid

| Mistake | Why It's Wrong | Correction |
|---------|----------------|------------|
| "Entropy can be negative" | ❌ Probabilities and logs make it non-negative | Entropy ≥ 0 always |
| "Use all features in Random Forest" | ❌ Defeats purpose of randomness | Use √p features per tree |
| "Bagging models depend on each other" | ❌ They're independent | Bagging = parallel, independent |
| "Boosting is faster than bagging" | ❌ Sequential is slower | Bagging faster (parallel) |
| "Decision trees never overfit" | ❌ Very common problem | Always limit depth or use ensemble |
| "Information gain works for regression" | ❌ Need continuous metric | Use variance reduction instead |

---

## Acronyms & Abbreviations

| Acronym | Full Form | Meaning |
|---------|-----------|---------|
| **IG** | Information Gain | Entropy reduction from split |
| **RF** | Random Forest | Bagging with decision trees |
| **DT** | Decision Tree | Tree-based model |
| **OOB** | Out-of-Bag | Samples not in bootstrap |
| **MSE** | Mean Squared Error | Regression loss function |
| **RMSE** | Root Mean Squared Error | √MSE |
| **CART** | Classification And Regression Trees | Algorithm for building trees |
| **ID3** | Iterative Dichotomiser 3 | Early decision tree algorithm (uses IG) |
| **C4.5** | Successor to ID3 | Improved decision tree algorithm |
| **GBM** | Gradient Boosting Machine | General boosting framework |
| **XGB** | XGBoost | Extreme Gradient Boosting |

---

## Mathematical Notation

| Symbol | Meaning |
|--------|---------|
| \(H(Y)\) | Entropy of variable Y |
| \(H(Y\|X)\) | Conditional entropy of Y given X |
| \(p_i\) | Probability of class i |
| \(IG(Y, X)\) | Information gain of Y using feature X |
| \(\epsilon_t\) | Error rate of model t |
| \(\alpha_t\) | Weight of model t in boosting |
| \(w_i\) | Weight of sample i |
| \(C\) | Number of classes |
| \(N\) | Number of samples |
| \(p\) | Number of features |
| \(\text{Var}(Y)\) | Variance of Y |
| \(\mathbb{1}(\cdot)\) | Indicator function (1 if true, 0 if false) |

---

## Important Inequalities & Bounds

| Statement | Explanation |
|-----------|-------------|
| \(0 \leq H(Y) \leq \log_2(C)\) | Entropy bounded by 0 (pure) and log₂(C) (uniform) |
| \(0 \leq IG(Y, X) \leq H(Y)\) | Information gain can't exceed original entropy |
| \(\epsilon_t < 0.5\) | AdaBoost requires error < 50% (better than random) |
| \(\alpha_t > 0\) when \(\epsilon_t < 0.5\) | Good models get positive weight |

---

## Python Scikit-Learn Parameters

| Parameter | Usage | Example |
|-----------|-------|---------|
| `criterion` | Split quality: 'entropy', 'gini', 'mse' | `criterion='entropy'` |
| `max_depth` | Max tree depth | `max_depth=10` |
| `min_samples_split` | Min samples to split | `min_samples_split=20` |
| `min_samples_leaf` | Min samples in leaf | `min_samples_leaf=5` |
| `n_estimators` | Number of trees | `n_estimators=100` |
| `max_features` | Features per split: 'sqrt', 'log2', int | `max_features='sqrt'` |
| `bootstrap` | Use bootstrap sampling | `bootstrap=True` |
| `random_state` | Seed for reproducibility | `random_state=42` |
| `learning_rate` | Boosting step size | `learning_rate=0.1` |
| `base_estimator` | Weak learner for AdaBoost | `DecisionTreeClassifier(max_depth=1)` |

---

## Exam-Relevant Formulas (Must Memorize!)

### 1. Entropy
\[
H(Y) = -\sum_{i=1}^{C} p_i \log_2(p_i)
\]

### 2. Information Gain
\[
IG(Y, X) = H(Y) - H(Y|X)
\]

### 3. Conditional Entropy
\[
H(Y|X) = \sum_{x} p(x) \cdot H(Y|X=x)
\]

### 4. Variance Reduction
\[
VR(Y, X) = \text{Var}(Y) - \text{Var}(Y|X)
\]

### 5. AdaBoost Model Weight
\[
\alpha_t = \frac{1}{2} \ln\left(\frac{1-\epsilon_t}{\epsilon_t}\right)
\]

### 6. AdaBoost Sample Weight Update
\[
w_i^{(t+1)} = w_i^{(t)} \cdot \exp\left(\alpha_t \cdot \mathbb{1}(y_i \neq \hat{y}_i)\right)
\]

### 7. Final Prediction (AdaBoost)
\[
\hat{y} = \text{sign}\left(\sum_{t=1}^{T} \alpha_t \cdot h_t(x)\right)
\]

---

## Visualization Terms

| Term | Definition |
|------|------------|
| **Tree Diagram** | Visual representation of decision tree |
| **Node** | Box in tree diagram |
| **Edge** | Arrow connecting nodes |
| **Depth** | Levels from root to leaf |
| **Width** | Number of leaves |
| **Elbow Method** | Plot metric vs hyperparameter to find optimal value |
| **Feature Importance Plot** | Bar chart of feature contribution |

---

## Real-World Applications (Mentioned in Class)

| Application | Tree Type | Why It Works |
|-------------|-----------|--------------|
| **Spam Detection** | Classification | Email features → spam/not spam |
| **House Price Prediction** | Regression | Size, location → price |
| **Financial Credit Scoring** | Classification | Need interpretability for regulations |
| **Fraud Detection** | Classification (ensemble) | XGBoost handles imbalanced data well |

---

## Professor's Emphasis Points

| Concept | Professor's Note |
|---------|------------------|
| **Interpretability** | "Why financial companies love decision trees" |
| **Ensemble >> Single** | "We rarely use single decision tree in practice" |
| **Feature Selection** | "If you have 1000 features, first reduce to 20-50" |
| **Square Root Rule** | "Rule of thumb: use √p features in Random Forest" |
| **Depth = 1 in AdaBoost** | "Weak learner MUST be simple (stump)" |
| **Parallel vs Sequential** | "Bagging = democracy; Boosting = learning from mistakes" |

---

## 🔥 High-Frequency Exam Terms (Study These!)

1. **Entropy** ⭐⭐⭐
2. **Information Gain** ⭐⭐⭐
3. **Overfitting** ⭐⭐⭐
4. **Bagging** ⭐⭐
5. **Boosting** ⭐⭐
6. **Random Forest** ⭐⭐
7. **Weak Learner** ⭐⭐
8. **Stopping Condition** ⭐⭐
9. **Bias-Variance Tradeoff** ⭐⭐
10. **Hyperparameter** ⭐

⭐⭐⭐ = Very likely to appear on exam (calculation or concept)  
⭐⭐ = Important (definition or comparison)  
⭐ = Good to know
