package teamw.bench;

import teamw.metrics.Metrics;
import teamw.algorithms.MergeSort;
import teamw.algorithms.QuickSort;
import teamw.algorithms.DeterministicSelect;
import teamw.algorithms.ClosestPair;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Arrays;

public class BenchRunner {

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000, 20000};
        int repeats = 5;
        String outFile = "results.csv";

        try (FileWriter fw = new FileWriter(outFile)) {
            fw.write("algorithm,n,timeNs,comparisons,swaps,maxDepth\n");
            Random rnd = new Random(12345);

            for (int n : sizes) {
                System.out.println("Running n=" + n);

                int[] base = new int[n];
                for (int i = 0; i < n; i++) base[i] = rnd.nextInt();

                // Warm-up
                MergeSort.sort(base.clone());
                QuickSort.sort(base.clone());
                DeterministicSelect.select(base.clone(), Math.max(0, n/2));
                ClosestPair.findClosest(createPoints(n, rnd));

                // MergeSort
                long sumTime=0, sumComp=0, sumSwaps=0;
                long sumDepth=0;
                for (int r=0;r<repeats;r++) {
                    int[] a = base.clone();
                    Metrics m = new Metrics();
                    MergeSort.sort(a, m);
                    sumTime += m.getTimeNs();
                    sumComp += m.getComparisons();
                    sumSwaps += m.getSwaps();
                    sumDepth += m.getMaxDepth();
                }
                fw.write("mergesort," + n + "," + (sumTime/repeats) + "," + (sumComp/repeats) + "," + (sumSwaps/repeats) + "," + (sumDepth/repeats) + "\n");
                fw.flush();

                // QuickSort
                sumTime=0; sumComp=0; sumSwaps=0; sumDepth=0;
                for (int r=0;r<repeats;r++) {
                    int[] a = base.clone();
                    Metrics m = new Metrics();
                    QuickSort.sort(a, m);
                    sumTime += m.getTimeNs();
                    sumComp += m.getComparisons();
                    sumSwaps += m.getSwaps();
                    sumDepth += m.getMaxDepth();
                }
                fw.write("quicksort," + n + "," + (sumTime/repeats) + "," + (sumComp/repeats) + "," + (sumSwaps/repeats) + "," + (sumDepth/repeats) + "\n");
                fw.flush();

                // Select (k = n/2)
                sumTime=0; sumComp=0; sumSwaps=0; sumDepth=0;
                for (int r=0;r<repeats;r++) {
                    int[] a = base.clone();
                    Metrics m = new Metrics();
                    DeterministicSelect.select(a, n/2, m);
                    sumTime += m.getTimeNs();
                    sumComp += m.getComparisons();
                    sumSwaps += m.getSwaps();
                    sumDepth += m.getMaxDepth();
                }
                fw.write("select," + n + "," + (sumTime/repeats) + "," + (sumComp/repeats) + "," + (sumSwaps/repeats) + "," + (sumDepth/repeats) + "\n");
                fw.flush();

                // Closest Pair (random points)
                sumTime=0; sumComp=0; sumSwaps=0; sumDepth=0;
                for (int r=0;r<repeats;r++) {
                    ClosestPair.Point[] pts = createPoints(n, rnd);
                    Metrics m = new Metrics();
                    ClosestPair.findClosest(pts, m);
                    sumTime += m.getTimeNs();
                    sumComp += m.getComparisons();
                    sumSwaps += m.getSwaps();
                    sumDepth += m.getMaxDepth();
                }
                fw.write("closestpair," + n + "," + (sumTime/repeats) + "," + (sumComp/repeats) + "," + (sumSwaps/repeats) + "," + (sumDepth/repeats) + "\n");
                fw.flush();
            }

            System.out.println("Done. Results written to " + outFile);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    private static ClosestPair.Point[] createPoints(int n, Random rnd) {
        ClosestPair.Point[] pts = new ClosestPair.Point[n];
        for (int i=0;i<n;i++) pts[i] = new ClosestPair.Point(rnd.nextInt(1_000_000), rnd.nextInt(1_000_000));
        return pts;
    }
}
