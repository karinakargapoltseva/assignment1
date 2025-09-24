// feature: closest

package teamw.algorithms;

import teamw.metrics.Metrics;
import java.util.Arrays;
import java.util.Comparator;

public class ClosestPair {

    public static double findClosest(Point[] points) {
        return findClosest(points, new Metrics());
    }

    public static double findClosest(Point[] points, Metrics m) {
        if (points == null || points.length < 2) return Double.POSITIVE_INFINITY;
        m.reset();
        m.start();
        Point[] sortedByX = points.clone();
        Arrays.sort(sortedByX, Comparator.comparingInt(p -> p.x));
        Point[] aux = new Point[points.length];
        double res = closest(sortedByX, aux, 0, points.length - 1, m);
        m.finish();
        return res;
    }

    private static double closest(Point[] points, Point[] aux, int left, int right, Metrics m) {
        if (right - left <= 3) {
            return bruteForce(points, left, right, m);
        }
        int mid = (left + right) >>> 1;
        double dl = closest(points, aux, left, mid, m);
        double dr = closest(points, aux, mid + 1, right, m);
        double d = Math.min(dl, dr);
        mergeByY(points, aux, left, mid, right);
        return Math.min(d, stripClosest(points, left, right, points[mid].x, d, m));
    }

    private static void mergeByY(Point[] points, Point[] aux, int left, int mid, int right) {
        int i = left, j = mid + 1, k = left;
        while (i <= mid && j <= right) {
            if (points[i].y <= points[j].y) aux[k++] = points[i++];
            else aux[k++] = points[j++];
        }
        while (i <= mid) aux[k++] = points[i++];
        while (j <= right) aux[k++] = points[j++];
        for (int t = left; t <= right; t++) points[t] = aux[t];
    }

    private static double bruteForce(Point[] points, int left, int right, Metrics m) {
        double min = Double.POSITIVE_INFINITY;
        for (int i = left; i <= right; i++) {
            for (int j = i + 1; j <= right; j++) {
                m.incComparisons();
                min = Math.min(min, dist(points[i], points[j]));
                m.incSwaps(); // count distance calculation as a "work" event (optional)
            }
        }
        return min;
    }

    private static double stripClosest(Point[] points, int left, int right, int midX, double d, Metrics m) {
        Point[] strip = new Point[right - left + 1];
        int size = 0;
        for (int i = left; i <= right; i++) {
            if (Math.abs(points[i].x - midX) < d) {
                strip[size++] = points[i];
            }
        }
        double min = d;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size && (strip[j].y - strip[i].y) < min; j++) {
                m.incComparisons();
                min = Math.min(min, dist(strip[i], strip[j]));
                m.incSwaps();
            }
        }
        return min;
    }

    private static double dist(Point a, Point b) {
        long dx = (long) a.x - b.x;
        long dy = (long) a.y - b.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public static class Point {
        public final int x;
        public final int y;
        public Point(int x, int y) { this.x = x; this.y = y; }
    }
}
