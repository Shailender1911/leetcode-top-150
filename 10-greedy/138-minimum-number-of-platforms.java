/**
 * Problem 138: Minimum Number of Platforms
 *
 * Given arrival and departure times, find minimum platforms needed at station.
 *
 * Approach:
 * 1. Sort arrival and departure arrays separately.
 * 2. Use two pointers to simulate trains at station.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class MinimumNumberOfPlatforms {
    public int findPlatform(int[] arrival, int[] departure) {
        Arrays.sort(arrival);
        Arrays.sort(departure);
        int platforms = 0;
        int maxPlatforms = 0;
        int i = 0, j = 0;
        while (i < arrival.length && j < departure.length) {
            if (arrival[i] <= departure[j]) {
                platforms++;
                maxPlatforms = Math.max(maxPlatforms, platforms);
                i++;
            } else {
                platforms--;
                j++;
            }
        }
        return maxPlatforms;
    }
}
