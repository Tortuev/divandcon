package select.algoritm;

import metrics.algoritm.Metrics;
import java.util.Arrays;

public class DeterSelect {

    // === Публичный метод (для Runner) ===
    public static int select(int[] arr, int left, int right, int k, Metrics m) {
        if (left == right) {
            return arr[left];
        }

        // получаем медиану медиан
        int pivot = medianOfMedians(arr, left, right, m);

        // делаем partition
        int pivotIndex = partition(arr, left, right, pivot, m);

        int length = pivotIndex - left + 1;
        if (k == length) {
            return arr[pivotIndex];
        } else if (k < length) {
            return select(arr, left, pivotIndex - 1, k, m);
        } else {
            return select(arr, pivotIndex + 1, right, k - length, m);
        }
    }

    // === Вспомогательные методы ===
    private static int partition(int[] arr, int left, int right, int pivot, Metrics m) {
        // ищем индекс pivot
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            if (arr[i] == pivot) {
                pivotIndex = i;
                break;
            }
        }
        // ставим pivot в конец
        swap(arr, pivotIndex, right, m);

        int storeIndex = left;
        for (int i = left; i < right; i++) {
            m.incComparisons();
            if (arr[i] < pivot) {
                swap(arr, storeIndex, i, m);
                storeIndex++;
            }
        }
        swap(arr, right, storeIndex, m);
        return storeIndex;
    }

    private static int medianOfMedians(int[] arr, int left, int right, Metrics m) {
        int n = right - left + 1;
        if (n <= 5) {
            Arrays.sort(arr, left, right + 1);
            return arr[left + n / 2];
        }

        int numMedians = (int) Math.ceil((double) n / 5);
        int[] medians = new int[numMedians];
        for (int i = 0; i < numMedians; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);
            Arrays.sort(arr, subLeft, subRight + 1);
            medians[i] = arr[subLeft + (subRight - subLeft) / 2];
        }
        return medianOfMedians(medians, 0, medians.length - 1, m);
    }

    private static void swap(int[] arr, int i, int j, Metrics m) {
        if (i != j) {
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            m.incSwaps();
        }
    }
}
