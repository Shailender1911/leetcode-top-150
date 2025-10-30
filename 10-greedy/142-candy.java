/**
 * Problem 142: Candy
 *
 * Assign candies to children with ratings ensuring higher-rated children have more candy than neighbors, minimize total.
 *
 * Approach:
 * 1. Two-pass greedy: left-to-right ensure right child > left gets more, then right-to-left.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class Candy {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        candies[0] = 1;
        for (int i = 1; i < n; i++) {
            candies[i] = ratings[i] > ratings[i - 1] ? candies[i - 1] + 1 : 1;
        }
        int total = candies[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candies[i] = Math.max(candies[i], candies[i + 1] + 1);
            }
            total += candies[i];
        }
        return total;
    }
}
