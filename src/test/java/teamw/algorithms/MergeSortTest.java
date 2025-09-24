package teamw.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class MergeSortTest {

    @Test
    void testSimpleArray() {
        int[] arr = {5, 3, 8, 1, 2};
        int[] expected = arr.clone();
        Arrays.sort(expected); // правильная сортировка для проверки

        MergeSort.sort(arr);   // запускаем твой алгоритм

        assertArrayEquals(expected, arr, "Массив должен быть отсортирован");
    }

    @Test
    void testEmptyArray() {
        int[] arr = {};
        int[] expected = {};
        MergeSort.sort(arr);
        assertArrayEquals(expected, arr, "Пустой массив должен оставаться пустым");
    }

    @Test
    void testAlreadySorted() {
        int[] arr = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        MergeSort.sort(arr);
        assertArrayEquals(expected, arr, "Отсортированный массив не должен измениться");
    }

    @Test
    void testReverseArray() {
        int[] arr = {9, 7, 5, 3, 1};
        int[] expected = arr.clone();
        Arrays.sort(expected);
        MergeSort.sort(arr);
        assertArrayEquals(expected, arr, "Обратный массив должен отсортироваться");
    }
}
