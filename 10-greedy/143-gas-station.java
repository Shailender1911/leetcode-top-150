/**
 * Problem 143: Gas Station
 *
 * Determine starting gas station index to complete circuit if possible.
 *
 * Approach:
 * 1. Track total and current tank; when current tank < 0 reset start to next station.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class GasStation {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total = 0;
        int tank = 0;
        int start = 0;
        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            total += diff;
            tank += diff;
            if (tank < 0) {
                tank = 0;
                start = i + 1;
            }
        }
        return total >= 0 ? start % gas.length : -1;
    }
}
