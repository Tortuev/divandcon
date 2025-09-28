package metrics.algoritm;

/**
 * Удобный Metrics класс — покрывает все используемые в проекте вызовы:
 * - incComparisons(), incComparisons(long)
 * - incSwaps(), incSwaps(long)
 * - incAllocations(long)
 * - compare(int,int) -> increments comparisons and returns Integer.compare
 * - swap(int[],i,j) -> increments swaps and swaps elements
 * - enter()/exit(), enterRecursion()/exitRecursion(), trackDepth(int) -> depth tracking
 * - start()/stop()/getElapsedTime()
 * - get... getters, reset(), addExtra/getExtra
 */
public class Metrics {
    private String algo = "";
    private int n = 0;

    private long comparisons = 0;
    private long swaps = 0;
    private long allocations = 0;

    private int currentDepth = 0;
    private int maxDepth = 0;

    private long startTimeNs = 0;
    private long elapsedMs = 0;

    private String extra = "";

    public Metrics() { this("", 0); }

    public Metrics(String algo, int n) {
        this.algo = algo;
        this.n = n;
        start();
    }

    public void start() { startTimeNs = System.nanoTime(); }

    public void stop() {
        if (startTimeNs != 0) {
            elapsedMs = (System.nanoTime() - startTimeNs) / 1_000_000;
            startTimeNs = 0;
        }
    }

    // --- comparisons ---
    public void incComparisons() { comparisons++; }
    public void incComparisons(long v) { comparisons += v; }
    public long getComparisons() { return comparisons; }

    // convenient compare that increments counter
    public int compare(int a, int b) { incComparisons(); return Integer.compare(a, b); }

    // --- swaps / allocations ---
    public void incSwaps() { swaps++; }
    public void incSwaps(long v) { swaps += v; }
    public long getSwaps() { return swaps; }

    public void incAllocations(long v) { allocations += v; }
    public long getAllocations() { return allocations; }

    // convenient swap on int[] (increments swaps)
    public void swap(int[] arr, int i, int j) {
        if (i == j) return;
        incSwaps();
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    // --- recursion depth tracking ---
    public void enter() {
        currentDepth++;
        if (currentDepth > maxDepth) maxDepth = currentDepth;
    }
    public void exit() {
        currentDepth = Math.max(0, currentDepth - 1);
    }
    // aliases used in different snippets
    public void enterRecursion() { enter(); }
    public void exitRecursion() { exit(); }

    // sometimes code tracks depth directly
    public void trackDepth(int depth) {
        if (depth > maxDepth) maxDepth = depth;
    }

    public int getMaxDepth() { return maxDepth; }

    // --- extras / bookkeeping ---
    public void addExtra(String s) { this.extra = s; }
    public String getExtra() { return extra; }

    public long getElapsedTime() { return elapsedMs; }

    public void reset() {
        comparisons = swaps = allocations = 0;
        currentDepth = maxDepth = 0;
        elapsedMs = 0;
        startTimeNs = System.nanoTime();
        extra = "";
    }

    // debugging / printing
    @Override
    public String toString() {
        return String.format("Metrics{algo=%s,n=%d,time_ms=%d,comparisons=%d,swaps=%d,allocations=%d,maxDepth=%d,extra=%s}",
                algo, n, elapsedMs, comparisons, swaps, allocations, maxDepth, extra);
    }

    // getters for other code
    public String getAlgo() { return algo; }
    public int getN() { return n; }
}
