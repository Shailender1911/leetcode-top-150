/**
 * Problem 124: Decode Ways
 *
 * Given encoded message, count number of ways to decode mapping 'A'-'Z' to '1'-'26'.
 *
 * Approach:
 * 1. dp[i] = number of ways to decode prefix of length i.
 * 2. Consider single digit and two digit possibilities.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class DecodeWays {
    public int numDecodings(String s) {
        if (s == null || s.length() == 0 || s.charAt(0) == '0') {
            return 0;
        }
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[0] = 1;
        dp[1] = 1;
        for (int i = 2; i <= n; i++) {
            char current = s.charAt(i - 1);
            if (current != '0') {
                dp[i] += dp[i - 1];
            }
            int twoDigit = Integer.parseInt(s.substring(i - 2, i));
            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }
        return dp[n];
    }
}
