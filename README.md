# Divide & Conquer Algorithms

## 📌 Learning Goals
- Implement classical divide-and-conquer algorithms with safe recursion patterns.  
- Analyze running time using the **Master Theorem** (3 cases) and Akra–Bazzi intuition.  
- Collect metrics (time, recursion depth, comparisons/allocations).  
- Communicate results in a short report and maintain a clean Git history.  

---

## 📂 Implemented Algorithms
1. **MergeSort**  
   - Linear merge, reusable buffer.  
   - Small input cutoff → InsertionSort.  
   - Recurrence:  
     ```
     T(n) = 2T(n/2) + Θ(n)
     ```
     Master Theorem, Case 2 → `Θ(n log n)`.

2. **QuickSort**  
   - Randomized pivot.  
   - Recurse only into the smaller side, iterate on the larger one.  
   - Stack bounded by `O(log n)` typically.  
   - Recurrence:  
     ```
     T(n) = T(p) + T(n-p-1) + Θ(n)
     ```
     Expected → `Θ(n log n)`. Worst-case → `Θ(n²)`.

3. **Deterministic Select (Median-of-Medians)**  
   - Group into 5, pivot = median of medians.  
   - Partition in-place, recurse only into the needed side.  
   - Guarantees linear time.  
   - Akra–Bazzi intuition: always discards ≥ 30% of elements → `Θ(n)`.

4. **Closest Pair of Points (2D)**  
   - Sort by x, recursive split.  
   - “Strip” check by y-order, only 7–8 neighbors checked.  
   - Complexity `Θ(n log n)`.

---

## ⚙️ Architecture
- **Packages**:  
  - `sort.algoritm` → `MergeSort`, `QuickSort`  
  - `select.algoritm` → `DeterSelect`  
  - `closest.algoritm` → `Point`, `PairClosest`  
  - `metrics.algoritm` → metrics (comparisons, recursion depth)  
  - `cli.algoritm` → `Runner`  
  - `app` → `Main` demo  

- **Recursion depth** tracked via `Metrics.enterRecursion()` / `exitRecursion()`.  
- **Comparisons/operations** tracked via `Metrics.incComparisons()`.  
- **Reusable buffer** in `MergeSort` reduces allocations.  

---

## 📊 Experiments and Results
### Metrics
- **Time**: measured via `System.nanoTime()`.  
- **Depth**: recursion depth recorded in `Metrics`.  
- **Comparisons**: incremented on each comparison in the algorithms.  

### Plots (example)  
- `time vs n`:  
  - MergeSort, QuickSort grow ≈ `n log n`.  
  - Select grows linearly.  
  - Closest Pair ≈ `n log n`.  
- `depth vs n`:  
  - QuickSort depth bounded ≈ `2 * floor(log₂ n)` with randomized pivot.  
  - MergeSort depth = `log₂ n`.  

---

## ✅ Summary
- **Theory vs Practice**: Results align with expected asymptotics.  
- Constant factors (e.g., cache locality, GC overhead, buffer reuse) affect practical performance.  
- Randomization in QuickSort keeps depth close to logarithmic.  
- Median-of-Medians Select is slower in practice than randomized QuickSelect, but guarantees `Θ(n)`.  

---

## 🔀 Git Workflow
- **Branches**:  
  - `main`: stable releases (`v0.1`, `v1.0`)  
  - `feature/mergesort`, `feature/quicksort`, `feature/select`, `feature/closest`, `feature/metrics`  

- **Commit storyline**:  
  - `init: maven, junit5, readme`  
  - `feat(metrics): counters, depth tracker, CSV writer`  
  - `feat(mergesort): baseline + reuse buffer + cutoff`  
  - `feat(quicksort): smaller-first recursion, randomized pivot`  
  - `refactor(util): partition, swap, shuffle, guards`  
  - `feat(select): deterministic select (MoM5)`  
  - `feat(closest): divide-and-conquer implementation`  
  - `feat(cli): parse args, run algos, emit CSV`  
  - `bench(jmh): harness for select vs sort`  
  - `docs(report): master cases & AB intuition, initial plots`  
  - `fix: edge cases (duplicates, tiny arrays)`  
  - `release: v1.0`  

---

## 📎 Submission
- Repository must contain full source code, `README.md` report, and proper Git workflow.  
- Submit
