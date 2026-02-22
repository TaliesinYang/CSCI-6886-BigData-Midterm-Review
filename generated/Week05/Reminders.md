# Week 05: Reminders - Decision Trees & Ensemble Methods

> ⚠️ 重要提醒、考点、常见错误、作业 Due Dates

---

## 🔔 Urgent Announcements

### 📅 No Class Next Week
- **Date**: Feb 14-18, 2025 (Reading Break)
- **Action**: No attendance required
- **Use this time**: Review Weeks 1-5 for midterm

### 📝 Midterm Exam
- **Date**: **February 23rd, 2025** (下下周)
- **Coverage**: Weeks 1-5
  - Week 1: Introduction, Big Data Basics
  - Week 2: Linear Regression, Gradient Descent
  - Week 3: K-means Clustering
  - Week 4: Bias-Variance Tradeoff, Overfitting
  - Week 5: Decision Trees, Ensemble Methods
- **Format**: TBD (will be announced)
- **Sample Questions**: Professor will email before exam

### 📧 Sample Questions Coming
- **What**: Sample midterm questions
- **When**: Before Feb 23rd
- **How**: Via email
- **Action**: 
  - Check email regularly
  - Practice these questions thoroughly
  - Email professor if you have questions

---

## 🎯 Must-Know Concepts for Exam

### 🔥 High-Priority (Likely Exam Questions)

#### 1. Entropy & Information Gain Calculation
**What to practice**:
- Calculate entropy \(H(Y)\) from small dataset (6-8 samples)
- Calculate conditional entropy \(H(Y|X)\)
- Calculate information gain \(IG(Y, X)\)

**Example practice problem**:
```
Given:
| Sample | Feature X | Label Y |
|--------|-----------|---------|
| 1      | A         | +       |
| 2      | A         | +       |
| 3      | B         | -       |
| 4      | B         | -       |

Calculate:
1. H(Y)
2. H(Y|X)
3. IG(Y, X)
```

**Expected skill**:
- ✅ Show all calculation steps
- ✅ Use correct formula: \(H(Y) = -\sum p_i \log_2(p_i)\)
- ✅ Get correct numerical answer

---

#### 2. Decision Tree Construction
**What to practice**:
- Given dataset + feature information gains → draw decision tree
- Identify which feature to use as root node (highest IG)
- Determine stopping conditions

**Example scenario**:
```
Features: X1, X2, X3
Information Gains:
- IG(Y, X1) = 0.5
- IG(Y, X2) = 0.0
- IG(Y, X3) = 0.8

Which feature should be root node?
Answer: X3 (highest IG)
```

---

#### 3. Bagging vs Boosting Comparison
**Expected to answer**:

| Question | Bagging | Boosting |
|----------|---------|----------|
| Training order? | Parallel | Sequential |
| Models independent? | Yes | No |
| Sampling method? | Random bootstrap | Weighted (focus on errors) |
| Model complexity? | Moderate depth | Weak learners (depth=1) |
| Main benefit? | Reduce variance | Reduce bias |
| Example algorithm? | Random Forest | AdaBoost, XGBoost |

**Possible essay question**:  
"Explain why boosting must be sequential while bagging can be parallel."

---

#### 4. Overfitting Identification
**What to recognize**:
- Train accuracy: 99%, Test accuracy: 60% → **Overfitting**
- Train accuracy: 70%, Test accuracy: 68% → Good (or slight underfitting)
- Train accuracy: 85%, Test accuracy: 82% → **Best** (slight gap is normal)

**Solutions to overfitting**:
1. Reduce max depth (e.g., `max_depth=10`)
2. Increase min samples (e.g., `min_samples_split=20`)
3. Feature reduction (100 features → 20)
4. Use ensemble (Random Forest instead of single tree)

---

#### 5. Regression vs Classification Trees
**Key differences**:

| Aspect | Classification | Regression |
|--------|---------------|------------|
| Target variable | Discrete classes | Continuous values |
| Split criterion | **Entropy / Information Gain** | **Variance Reduction** |
| Leaf output | Class label (majority vote) | Mean value |
| Example | Spam detection | House price prediction |

**Critical mistake to avoid**:  
❌ Using entropy for regression problems  
✅ Use variance reduction: \(VR = \text{Var}(Y) - \text{Var}(Y|X)\)

---

### 📚 Formulas to Memorize

#### 1. Entropy
\[
H(Y) = -\sum_{i=1}^{C} p_i \log_2(p_i)
\]
- \(C\) = number of classes
- \(p_i\) = probability of class \(i\)

#### 2. Information Gain
\[
IG(Y, X) = H(Y) - H(Y|X)
\]

#### 3. Conditional Entropy
\[
H(Y|X) = \sum_{x} p(x) \cdot H(Y|X=x)
\]

#### 4. Variance Reduction (Regression)
\[
VR(Y, X) = \text{Var}(Y) - \text{Var}(Y|X)
\]

#### 5. AdaBoost Model Weight
\[
\alpha_t = \frac{1}{2} \ln\left(\frac{1-\epsilon_t}{\epsilon_t}\right)
\]
- \(\epsilon_t\) = error rate of model \(t\)
- \(\alpha_t\) = weight of model \(t\)

#### 6. AdaBoost Sample Weight Update
\[
w_i^{(t+1)} = w_i^{(t)} \cdot \exp\left(\alpha_t \cdot \mathbb{1}(y_i \neq \hat{y}_i)\right)
\]

---

## ❌ Common Mistakes to Avoid

### Mistake 1: Entropy calculation errors
❌ **Wrong**: "Entropy can be negative"  
✅ **Correct**: Entropy ≥ 0 always

❌ **Wrong**: "Max entropy for 3 classes is 1"  
✅ **Correct**: Max entropy = \(\log_2(C)\) = \(\log_2(3) \approx 1.58\)

**How to avoid**:
- Remember \(p \log_2(p)\) where \(0 < p \leq 1\) gives negative or zero
- Apply negative sign: \(-\sum p \log_2(p)\) makes result positive

---

### Mistake 2: Using entropy for regression
❌ **Wrong**: Calculating \(H(Y)\) when \(Y\) is house price  
✅ **Correct**: Use \(\text{Var}(Y)\) instead

**Why it's wrong**:
- Entropy requires discrete classes to calculate \(p_i\)
- Continuous values (e.g., $250,327) don't have class probabilities

---

### Mistake 3: Confusing bagging and boosting
❌ **Wrong**: "Bagging models learn from each other's mistakes"  
✅ **Correct**: That's boosting. Bagging models are independent.

❌ **Wrong**: "Boosting can be parallelized"  
✅ **Correct**: Boosting must be sequential (each model depends on previous)

**Memory trick**:
- **Bagging**: "Bootstrap" → random sampling → **independent** → parallel
- **Boosting**: "Boost" weak learners → **sequential learning** → dependent

---

### Mistake 4: Wrong feature count in Random Forest
❌ **Wrong**: Using all 100 features in each tree  
✅ **Correct**: Use \(\sqrt{100} = 10\) features per tree

**Rule**: `max_features='sqrt'` in scikit-learn

---

### Mistake 5: Deep trees in AdaBoost
❌ **Wrong**: Using `max_depth=10` for AdaBoost weak learners  
✅ **Correct**: Use `max_depth=1` (stumps)

**Why**: AdaBoost requires **weak learners** that are just slightly better than random

---

### Mistake 6: Ignoring stopping conditions
❌ **Wrong**: Building tree until every leaf has 1 sample  
✅ **Correct**: Set `max_depth`, `min_samples_split`, `min_samples_leaf`

**Result of mistake**: Massive overfitting

---

### Mistake 7: Equal weighting in boosting
❌ **Wrong**: Treating all AdaBoost models equally in final vote  
✅ **Correct**: Weight by \(\alpha_t\) (accuracy-based weight)

---

## 📊 Key Numbers to Remember

### Entropy Values
- **Binary classification**: Max entropy = 1 (when 50-50)
- **3 classes**: Max entropy ≈ 1.58
- **Pure data**: Entropy = 0

### Random Forest Defaults
- **Number of trees**: 100-500
- **Max depth**: 10-20
- **Features per tree**: \(\sqrt{p}\) where \(p\) = total features
- **Example**: 100 features → 10 features per tree

### Overfitting Thresholds
- **Good**: Train 85%, Test 82% (small gap)
- **Slight overfit**: Train 90%, Test 80%
- **Severe overfit**: Train 99%, Test 60%

### Feature Reduction
- **If features > 100**: Reduce to 20-50 first
- **If features > 1000**: Reduce to 50-100

### Boosting
- **Weak learner depth**: 1 (stumps)
- **Error threshold**: \(\epsilon_t < 0.5\) (better than random)

---

## 🎓 Study Tips

### For Entropy & Information Gain
1. **Practice hand calculations** with small datasets (4-8 samples)
2. **Draw probability tables** to organize calculations
3. **Check your work**: Entropy should be between 0 and \(\log_2(C)\)
4. **Memorize log values**:
   - \(\log_2(1) = 0\)
   - \(\log_2(0.5) = -1\)
   - \(\log_2(0.25) = -2\)

### For Decision Trees
1. **Practice drawing trees** from given IG values
2. **Understand stopping conditions** (not just memorize)
3. **Know when to use entropy vs variance** (classification vs regression)

### For Ensemble Methods
1. **Make comparison tables** (bagging vs boosting)
2. **Understand trade-offs** (speed vs accuracy, bias vs variance)
3. **Remember real algorithms**: Random Forest (bagging), AdaBoost (boosting)

### For Coding (if exam has code)
1. **Know scikit-learn syntax**:
   ```python
   DecisionTreeClassifier(max_depth=10, criterion='entropy')
   RandomForestClassifier(n_estimators=100, max_features='sqrt')
   AdaBoostClassifier(base_estimator=DecisionTreeClassifier(max_depth=1))
   ```
2. **Understand hyperparameters** (what they control)

---

## 📝 Professor's Emphasis (Review These!)

### Top 10 Repeated Points

1. **"In practice, we don't use single decision trees"**
   - Always use Random Forest or XGBoost in real projects

2. **"Entropy measures purity"**
   - Low entropy = pure data (good)
   - High entropy = mixed data (bad)

3. **"Information gain tells feature importance"**
   - Choose feature with highest IG

4. **"Use variance for regression, entropy for classification"**
   - Don't mix them up!

5. **"Feature reduction is critical"**
   - If > 100 features, reduce to 20-50 first

6. **"Square root rule for Random Forest"**
   - Use \(\sqrt{p}\) features per tree

7. **"Bagging is parallel, boosting is sequential"**
   - Affects training speed

8. **"Weak learners in boosting must be simple"**
   - Depth = 1 (stumps), not deep trees

9. **"Overfitting: tree too deep, learns noise"**
   - Solution: limit depth, prune, or use ensemble

10. **"Ensemble solves bias-variance tradeoff"**
    - Multiple simple models > one complex model

---

## 🔬 Practical Application Tips

### When to Use Which Algorithm?

#### Use **Single Decision Tree** when:
- ✅ Need interpretability (e.g., financial industry regulations)
- ✅ Teaching/explaining to non-technical audience
- ✅ Very small dataset (< 100 samples)
- ❌ **NOT** for best accuracy

#### Use **Random Forest** when:
- ✅ Need good accuracy without much tuning
- ✅ Have moderate dataset (1K-1M samples)
- ✅ Want fast training (parallel)
- ✅ Classification or regression
- ✅ Default choice for most problems

#### Use **XGBoost/AdaBoost** when:
- ✅ Need maximum accuracy (e.g., Kaggle competition)
- ✅ Willing to spend time tuning hyperparameters
- ✅ Have computational resources (training is slower)
- ✅ Dataset is large and complex

---

## ⏰ Time Management for Midterm

### Study Schedule (Reading Break)

#### Day 1-2: Review Fundamentals
- [ ] Re-read Week 1-2 notes (Big Data, Linear Regression)
- [ ] Practice gradient descent calculations

#### Day 3: Clustering & Week 3
- [ ] K-means algorithm steps
- [ ] Elbow method for choosing K
- [ ] Distance metrics

#### Day 4: Decision Trees (Week 5 Part 1)
- [ ] **Hand-calculate 5 entropy problems**
- [ ] **Draw 3 decision trees from scratch**
- [ ] Understand stopping conditions

#### Day 5: Ensemble Methods (Week 5 Part 2)
- [ ] Create bagging vs boosting comparison table
- [ ] Understand Random Forest hyperparameters
- [ ] Review AdaBoost weight update formulas

#### Day 6: Practice Problems
- [ ] Work through sample questions (when received)
- [ ] Time yourself (exam conditions)
- [ ] Identify weak areas

#### Day 7: Final Review
- [ ] Review all formulas
- [ ] Quick scan of all weeks
- [ ] Rest well before exam

---

## 📬 Action Items (Before Midterm)

### Immediate (This Week)
- [ ] Download and save all Week 1-5 notes
- [ ] Organize formulas into one cheat sheet (for studying, not exam)
- [ ] Set up study group (optional but helpful)

### During Reading Break
- [ ] Check email daily for sample questions
- [ ] Complete practice problems
- [ ] Review professor's slides
- [ ] Test yourself on key formulas

### Before Exam (Feb 23rd)
- [ ] Arrive 10 minutes early
- [ ] Bring calculator (if allowed)
- [ ] Bring student ID
- [ ] Get good sleep night before

---

## 🧠 Memory Aids

### Entropy Mnemonic
**"Lower entropy → Purer data"**
- Think: **E**ntropy = **E**rror/chaos
- 0 = no chaos (all same class)
- 1 = max chaos (50-50 split)

### Information Gain Mnemonic
**"Higher gain → Better split"**
- IG = entropy reduction
- Choose feature that "gains" most information

### Bagging vs Boosting
**"Bagging = Broad sampling (parallel)"**  
**"Boosting = Building on mistakes (sequential)"**

### Random Forest Features
**"Square root the features, plant the forest"**
- \(\sqrt{p}\) features per tree

---

## 🎯 Final Checklist Before Exam

### Conceptual Understanding
- [ ] Can explain entropy to a friend
- [ ] Can draw a decision tree from scratch
- [ ] Can compare bagging vs boosting without notes
- [ ] Can identify overfitting from train/test accuracy
- [ ] Can explain when to use variance vs entropy

### Calculation Skills
- [ ] Can calculate entropy in < 5 minutes
- [ ] Can calculate information gain
- [ ] Can determine which feature to split on
- [ ] Can identify stopping conditions

### Practical Knowledge
- [ ] Know Random Forest hyperparameters
- [ ] Know when to use each ensemble method
- [ ] Know how to prevent overfitting
- [ ] Know \(\sqrt{p}\) rule for feature selection

### Code (if applicable)
- [ ] Know basic scikit-learn syntax
- [ ] Can identify hyperparameters in code
- [ ] Can spot overfitting in results

---

## 📞 Getting Help

### If You're Stuck
1. **Email professor** with specific questions
2. **Review Q&A summary** (qa-summary.md) for common confusions
3. **Study group** with classmates
4. **Office hours** (if available)

### Good Questions to Ask
✅ "I calculated entropy = -0.5, but the answer is 0.5. Where did I go wrong?"  
✅ "Why can't we use entropy for regression trees?"  
✅ "What's the difference between max_depth and min_samples_split?"

❌ "Can you explain decision trees?" (too broad)  
❌ "What will be on the exam?" (professor won't tell specifics)

---

## 💪 You Got This!

### Confidence Boosters
- ✅ You have detailed notes (this file + others)
- ✅ You'll get sample questions to practice
- ✅ You have a week to study (reading break)
- ✅ Professor emphasized key concepts clearly
- ✅ Midterm covers what you've already learned (no surprises)

### Final Words
> **"Focus on understanding, not memorizing. If you understand entropy, information gain, and the difference between bagging/boosting, you'll do well."**  
> — Your study notes

**Good luck! 加油！** 🚀

---

## 📅 Important Dates Summary

| Date | Event | Status |
|------|-------|--------|
| **Feb 11** | Week 05 class (Decision Trees) | ✅ Completed |
| **Feb 14-18** | Reading Break (no class) | 📚 Study time |
| **Feb 23** | **Midterm Exam** | ⚠️ **CRITICAL** |
| TBD | Sample questions via email | 📧 Check inbox |

---

**Last updated**: Feb 11, 2025  
**Next update**: After receiving sample questions from professor
