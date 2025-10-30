/**
 * Problem 115: Number of Steps to Reduce a Number to Zero
 *
 * Given an integer, count number of steps to reduce it to zero using operations: if even divide by 2, if odd subtract 1.
 *
 * Approach:
 * 1. Use bit operations to check parity; shift for divide by 2.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class NumberOfStepsToReduceANumberToZero {
    public int numberOfSteps(int num) {
        int steps = 0;
        while (num > 0) {
            if ((num & 1) == 0) {
                num >>= 1;
            } else {
                num--;
            }
            steps++;
        }
        return steps;
    }
}
