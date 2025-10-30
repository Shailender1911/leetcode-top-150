/**
 * Problem 144: Coin Change (Minimum Number of Coins)
 *
 * Although greedy works for canonical coin systems, this implementation uses DP to guarantee optimality.
 *
 * Approach:
 * 1. dp[i] = minimum coins to make amount i; iterate coins updating dp.
 *
 * Time Complexity: O(amount * coins)
 * Space Complexity: O(amount)
 */

import java.util.*;

public class CoinChangeMinCoins {
    public int minCoins(int[] coins, int amount) {
        int max = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, max);
        dp[0] = 0;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] = Math.min(dp[i], dp[i - coin] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}
