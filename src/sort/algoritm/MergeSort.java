package sort.algoritm;

import metrics.algoritm.Metrics;

public class MergeSort {

    private static final int INSERTION_SORT_THRESHOLD = 16;

    public static void sort(int[] arr, Metrics m) {
        int[] buffer = new int[arr.length];
        mergeSort(arr, buffer, 0, arr.length - 1, m, 0);
    }

    private static void mergeSort(int[] arr, int[] buffer, int left, int right, Metrics m, int depth) {
        if (left >= right) return;

        if (right - left + 1 <= INSERTION_SORT_THRESHOLD) {
            insertionSort(arr, left, right, m);
            return;
        }

        int mid = (left + right) >>> 1;
        mergeSort(arr, buffer, left, mid, m, depth + 1);
        mergeSort(arr, buffer, mid + 1, right, m, depth + 1);
        merge(arr, buffer, left, mid, right, m);

        m.trackDepth(depth);
    }

    private static void insertionSort(int[] arr, int left, int right, Metrics m) {
        for (int i = left + 1; i <= right; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= left && m.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    private static void merge(int[] arr, int[] buffer, int left, int mid, int right, Metrics m) {
        int i = left, j = mid + 1, k = left;

        while (i <= mid && j <= right) {
            if (m.compare(arr[i], arr[j]) <= 0) {
                buffer[k++] = arr[i++];
            } else {
                buffer[k++] = arr[j++];
            }
        }
        while (i <= mid) buffer[k++] = arr[i++];
        while (j <= right) buffer[k++] = arr[j++];

        for (int t = left; t <= right; t++) {
            arr[t] = buffer[t];
        }
    }
}

