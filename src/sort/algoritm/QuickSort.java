package sort.algoritm;

import metrics.algoritm.Metrics;

import java.util.Random;

public class QuickSort {

    public static void sort(int[] arr, Metrics m, Random rnd) {
        quickSort(arr, 0, arr.length - 1, m, rnd, 0);
    }

    private static void quickSort(int[] arr, int left, int right, Metrics m, Random rnd, int depth) {
        while (left < right) {
            int pivotIndex = left + rnd.nextInt(right - left + 1);
            int pivot = arr[pivotIndex];
            int i = left, j = right;

            while (i <= j) {
                while (m.compare(arr[i], pivot) < 0) i++;
                while (m.compare(arr[j], pivot) > 0) j--;
                if (i <= j) {
                    m.swap(arr, i, j);
                    i++;
                    j--;
                }
            }

            m.trackDepth(depth);

            if (j - left < right - i) {
                if (left < j) quickSort(arr, left, j, m, rnd, depth + 1);
                left = i;
            } else {
                if (i < right) quickSort(arr, i, right, m, rnd, depth + 1);
                right = j;
            }
        }
    }

    public static void sort(int[] arr2, Metrics metrics) {
    }
}

