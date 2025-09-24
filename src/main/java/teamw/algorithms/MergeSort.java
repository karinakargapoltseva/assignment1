// MergeSort implementation (feature branch)

package teamw.algorithms;

import teamw.metrics.Metrics;

public class MergeSort {
    private static final int INSERTION_CUTOFF = 16;

    public static void sort(int[] a) {
        sort(a, new Metrics());
    }

    public static void sort(int[] a, Metrics m) {
        if (a == null || a.length < 2) return;
        m.reset();
        m.start();
        int[] buf = new int[a.length];
        sortRec(a, buf, 0, a.length - 1, m);
        m.finish();
    }

    private static void sortRec(int[] a, int[] buf, int l, int r, Metrics m) {
        m.enter();
        if (r - l + 1 <= INSERTION_CUTOFF) {
            insertionSort(a, l, r, m);
            m.exit();
            return;
        }
        int mid = (l + r) >>> 1;
        sortRec(a, buf, l, mid, m);
        sortRec(a, buf, mid + 1, r, m);
        merge(a, buf, l, mid, r, m);
        m.exit();
    }

    private static void merge(int[] a, int[] buf, int l, int mid, int r, Metrics m) {
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) {
            m.incComparisons();
            if (a[i] <= a[j]) buf[k++] = a[i++];
            else buf[k++] = a[j++];
        }
        while (i <= mid) { buf[k++] = a[i++]; m.incSwaps(); }
        while (j <= r) { buf[k++] = a[j++]; m.incSwaps(); }
        System.arraycopy(buf, l, a, l, r - l + 1);
    }

    private static void insertionSort(int[] a, int l, int r, Metrics m) {
        for (int i = l + 1; i <= r; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= l) {
                m.incComparisons();
                if (a[j] > key) {
                    a[j + 1] = a[j];
                    m.incSwaps();
                    j--;
                } else {
                    break;
                }
            }
            a[j + 1] = key;
        }
    }
}
