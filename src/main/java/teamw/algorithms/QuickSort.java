// feature: quicksort

package teamw.algorithms;

import teamw.metrics.Metrics;
import java.util.Random;

public class QuickSort {
    private static final Random RAND = new Random();

    public static void sort(int[] a) {
        sort(a, new Metrics());
    }

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        m.reset();
        m.start();
        quickSort(a, 0, a.length - 1, m);
        m.finish();
    }

    private static void quickSort(int[] a, int left, int right, Metrics m) {
        while (left < right) {
            m.enter();
            int p = partition(a, left, right, m);
            if (p - left < right - p) {
                quickSort(a, left, p - 1, m);
                left = p + 1;
            } else {
                quickSort(a, p + 1, right, m);
                right = p - 1;
            }
            m.exit();
        }
    }

    private static int partition(int[] a, int left, int right, Metrics m) {
        int pivotIndex = left + RAND.nextInt(right - left + 1);
        swap(a, pivotIndex, right, m);
        int pivot = a[right];
        int i = left;
        for (int j = left; j < right; j++) {
            m.incComparisons();
            if (a[j] <= pivot) {
                swap(a, i, j, m);
                i++;
            }
        }
        swap(a, i, right, m);
        return i;
    }

    private static void swap(int[] a, int i, int j, Metrics m) {
        if (i == j) return;
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
        m.incSwaps();
    }
}
