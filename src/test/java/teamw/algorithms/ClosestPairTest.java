package teamw.algorithms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClosestPairTest {

    @Test
    void testSimplePoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(3, 4),
                new ClosestPair.Point(7, 7),
                new ClosestPair.Point(1, 1)
        };
        double result = ClosestPair.findClosest(points);
        assertEquals(Math.sqrt(2), result, 1e-6);
    }

    @Test
    void testTwoPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(5, 5)
        };
        double result = ClosestPair.findClosest(points);
        assertEquals(Math.sqrt(50), result, 1e-6);
    }

    @Test
    void testCollinearPoints() {
        ClosestPair.Point[] points = {
                new ClosestPair.Point(0, 0),
                new ClosestPair.Point(1, 0),
                new ClosestPair.Point(2, 0),
                new ClosestPair.Point(3, 0)
        };
        double result = ClosestPair.findClosest(points);
        assertEquals(1.0, result, 1e-6);
    }
}
