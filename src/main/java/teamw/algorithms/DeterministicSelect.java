// feature: select

package teamw.algorithms;

import teamw.metrics.Metrics;
import java.util.Arrays;

public class DeterministicSelect {

    public static int select(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        return selectInternal(arr, 0, arr.length - 1, k);
    }

    public static int select(int[] arr, int k, Metrics m) {
        if (arr == null || arr.length == 0 || k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("Invalid arguments");
        }
        m.reset();
        m.start();
        int res = selectInternalWithMetrics(arr, 0, arr.length - 1, k, m);
        m.finish();
        return res;
    }

    private static int selectInternal(int[] arr, int left, int right, int k) {
        while (true) {
            if (left == right) return arr[left];
            int pivot = medianOfMedians(arr, left, right);
            int pivotIndex = partition(arr, left, right, pivot);
            if (k == pivotIndex) return arr[k];
            else if (k < pivotIndex) right = pivotIndex - 1;
            else left = pivotIndex + 1;
        }
    }

    private static int selectInternalWithMetrics(int[] arr, int left, int right, int k, Metrics m) {
        while (true) {
            m.enter();
            if (left == right) { m.exit(); return arr[left]; }
            int pivot = medianOfMedians(arr, left, right);
            int pivotIndex = partitionWithMetrics(arr, left, right, pivot, m);
            if (k == pivotIndex) { m.exit(); return arr[k]; }
            else if (k < pivotIndex) right = pivotIndex - 1;
            else left = pivotIndex + 1;
            m.exit();
        }
    }

    private static int partition(int[] arr, int left, int right, int pivot) {
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            if (arr[i] == pivot) { pivotIndex = i; break; }
        }
        swap(arr, pivotIndex, right);
        int i = left;
        for (int j = left; j < right; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i, right);
        return i;
    }

    private static int partitionWithMetrics(int[] arr, int left, int right, int pivot, Metrics m) {
        int pivotIndex = left;
        for (int i = left; i <= right; i++) {
            m.incComparisons();
            if (arr[i] == pivot) { pivotIndex = i; break; }
        }
        swapWithMetrics(arr, pivotIndex, right, m);
        int i = left;
        for (int j = left; j < right; j++) {
            m.incComparisons();
            if (arr[j] < pivot) {
                swapWithMetrics(arr, i, j, m);
                i++;
            }
        }
        swapWithMetrics(arr, i, right, m);
        return i;
    }

    private static int medianOfMedians(int[] arr, int left, int right) {
        int n = right - left + 1;
        if (n < 5) {
            int[] tmp = Arrays.copyOfRange(arr, left, right + 1);
            Arrays.sort(tmp);
            return tmp[n / 2];
        }
        int groups = (int) Math.ceil(n / 5.0);
        int[] medians = new int[groups];
        for (int i = 0; i < groups; i++) {
            int subLeft = left + i * 5;
            int subRight = Math.min(subLeft + 4, right);
            int[] tmp = Arrays.copyOfRange(arr, subLeft, subRight + 1);
            Arrays.sort(tmp);
            medians[i] = tmp[tmp.length / 2];
        }
        return medianOfMedians(medians, 0, groups - 1);
    }

    private static void swap(int[] arr, int i, int j) {
        if (i == j) return;
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    private static void swapWithMetrics(int[] arr, int i, int j, Metrics m) {
        if (i == j) return;
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
        m.incSwaps();
    }
}
