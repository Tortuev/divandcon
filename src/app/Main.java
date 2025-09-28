package app;


import select.algoritm.DeterSelect;
import closest.algoritm.Point;
import closest.algoritm.PairClosest;
import metrics.algoritm.Metrics;
import sort.algoritm.MergeSort;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class Main {



    public static void main(String[] args) {
        System.out.println("=== Divide & Conquer Algorithms Demo ===");

        int[] arr = {10, 7, 8, 9, 1, 5};
        Metrics metrics = new Metrics();

        // MergeSort
        int[] arr1 = arr.clone();
        MergeSort.sort(arr1, metrics);
        System.out.println("MergeSort: " + Arrays.toString(arr1));
        System.out.println(metrics);

        // QuickSort
        metrics.reset();
        int[] arr2 = arr.clone();
        sort.algoritm.QuickSort.sort(arr2, metrics);
        System.out.println("QuickSort: " + Arrays.toString(arr2));
        System.out.println(metrics);

        // Deterministic Select
        metrics.reset();
        int k = 3;
        int kth = DeterSelect.select(arr.clone(), 0, arr.length - 1, k, metrics);
        System.out.println("Deterministic Select (k=" + k + "): " + kth);
        System.out.println(metrics);

        // Closest Pair
        metrics.reset();
        Point[] points = {
                new Point(0, 0),
                new Point(3, 4),
                new Point(7, 7),
                new Point(1, 1),
                new Point(2, 2)
        };
        double dist = PairClosest.closestPair(points, metrics);
        System.out.println("Closest Pair Distance: " + dist);
        System.out.println(metrics);

        // Extra demo: random large array
        demoRandom();
    }

    private static void demoRandom() {
        Random rnd = new Random();
        int n = 1000;
        int[] arr = rnd.ints(n, 0, 10000).toArray();

        Metrics m1 = new Metrics();
        int[] arr1 = arr.clone();
        MergeSort.sort(arr1, m1);
        System.out.println("Random MergeSort depth=" + m1.getMaxDepth() + " comparisons=" + m1.getComparisons());

        Metrics m2 = new Metrics();
        int[] arr2 = arr.clone();
        sort.algoritm.QuickSort.sort(arr2, m2);
        System.out.println("Random QuickSort depth=" + m2.getMaxDepth() + " comparisons=" + m2.getComparisons());
    }
}
