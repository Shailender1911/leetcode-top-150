/**
 * Problem 148: Maximum Units on a Truck
 *
 * Given boxTypes with count and units, maximize units on truck with capacity truckSize.
 *
 * Approach:
 * 1. Sort box types by units per box descending.
 * 2. Load boxes while capacity allows.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class MaximumUnitsOnATruck {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        int total = 0;
        int remaining = truckSize;
        for (int[] box : boxTypes) {
            if (remaining == 0) break;
            int count = Math.min(remaining, box[0]);
            total += count * box[1];
            remaining -= count;
        }
        return total;
    }
}
