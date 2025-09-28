package cli.algoritm;

import sort.algoritm.MergeSort;
import sort.algoritm.QuickSort;
import select.algoritm.DeterSelect;
import closest.algoritm.Point;
import closest.algoritm.PairClosest;
import metrics.algoritm.Metrics;

import java.util.Arrays;
import java.util.Random;

public class Runner {

    public static void printHeader() {
        System.out.println("=== Divide & Conquer Algorithms CLI ===");
        System.out.println("Available commands:");
        System.out.println("  mergesort <n>");
        System.out.println("  quicksort <n>");
        System.out.println("  select <n> <k>");
        System.out.println("  closest <n>");
        System.out.println();
    }

    public static void run(String[] args) {
        String algo = args[0].toLowerCase();
        Metrics m = new Metrics();

        switch (algo) {
            case "mergesort" -> {
                int n = Integer.parseInt(args[1]);
                int[] arr = randomArray(n);
                MergeSort.sort(arr, m);
                System.out.println("MergeSort done, n=" + n);
                System.out.println("Comparisons=" + m.getComparisons() +
                        " Depth=" + m.getMaxDepth());
            }
            case "quicksort" -> {
                int n = Integer.parseInt(args[1]);
                int[] arr = randomArray(n);
                QuickSort.sort(arr, m);
                System.out.println("QuickSort done, n=" + n);
                System.out.println("Comparisons=" + m.getComparisons() +
                        " Depth=" + m.getMaxDepth());
            }
            case "select" -> {
                int n = Integer.parseInt(args[1]);
                int k = Integer.parseInt(args[2]);
                int[] arr = randomArray(n);
                int kth = DeterSelect.select(arr, 0, arr.length - 1, k, m);
                System.out.println("Deterministic Select (k=" + k + "/" + n + "): " + kth);
                System.out.println("Comparisons=" + m.getComparisons() +
                        " Depth=" + m.getMaxDepth());
            }
            case "closest" -> {
                int n = Integer.parseInt(args[1]);
                Point[] points = randomPoints(n);
                double dist = PairClosest.closestPair(points, m);
                System.out.println("Closest Pair, n=" + n);
                System.out.println("Min distance=" + dist);
                System.out.println("Comparisons=" + m.getComparisons() +
                        " Depth=" + m.getMaxDepth());
            }
            default -> System.err.println("Unknown algorithm: " + algo);
        }
    }

    private static int[] randomArray(int n) {
        Random rnd = new Random();
        return rnd.ints(n, 0, 1_000_000).toArray();
    }

    private static Point[] randomPoints(int n) {
        Random rnd = new Random();
        Point[] pts = new Point[n];
        for (int i = 0; i < n; i++) {
            pts[i] = new Point(rnd.nextDouble() * 10000, rnd.nextDouble() * 10000);
        }
        return pts;
    }
}
