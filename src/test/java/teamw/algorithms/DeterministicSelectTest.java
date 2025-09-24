package teamw.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class DeterministicSelectTest {

    @Test
    void testFindKthElement() {
        int[] arr = {7, 2, 1, 6, 8, 5, 3, 4};
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        for (int k = 0; k < arr.length; k++) {
            int result = DeterministicSelect.select(arr.clone(), k);
            assertEquals(sorted[k], result);
        }
    }

    @Test
    void testSingleElement() {
        int[] arr = {42};
        assertEquals(42, DeterministicSelect.select(arr, 0));
    }

    @Test
    void testInvalidK() {
        int[] arr = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> DeterministicSelect.select(arr, -1));
        assertThrows(IllegalArgumentException.class, () -> DeterministicSelect.select(arr, 3));
    }
}
