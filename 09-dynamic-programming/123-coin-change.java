/**
 * Problem 123: Coin Change
 *
 * Given coins of different denominations and amount, compute fewest coins to make amount or -1 if impossible.
 *
 * Approach:
 * 1. dp[i] = min coins to make i; initialize with large value except dp[0]=0.
 * 2. For each coin, iterate amounts updating dp.
 *
 * Time Complexity: O(amount * coins)
 * Space Complexity: O(amount)
 */

import java.util.*;

public class CoinChange {
    public int coinChange(int[] coins, int amount) {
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
