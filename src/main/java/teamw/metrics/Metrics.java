// feature: metrics

package teamw.metrics;

public class Metrics {
    private long comparisons;
    private long swaps;
    private int currentDepth;
    private int maxDepth;
    private long startNs;
    private long timeNs;

    public void reset() {
        comparisons = 0;
        swaps = 0;
        currentDepth = 0;
        maxDepth = 0;
        timeNs = 0;
    }

    public void start() {
        startNs = System.nanoTime();
    }

    public void finish() {
        timeNs = System.nanoTime() - startNs;
    }

    public void incComparisons() { comparisons++; }

    public void incSwaps() { swaps++; }

    public void enter() { currentDepth++; if (currentDepth > maxDepth) maxDepth = currentDepth; }

    public void exit() { currentDepth--; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public int getMaxDepth() { return maxDepth; }
    public long getTimeNs() { return timeNs; }

    public String toCsvRow(String algorithm, int n) {
        return algorithm + "," + n + "," + timeNs + "," + comparisons + "," + swaps + "," + maxDepth;
    }
}
