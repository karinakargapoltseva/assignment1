package teamw1;

import teamw.algorithms.MergeSort;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 2};
        MergeSort.sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
