/**
 * Problem 122: Word Break
 *
 * Given string s and dictionary of words, determine if s can be segmented into sequence of dictionary words.
 *
 * Approach:
 * 1. Use DP where dp[i] indicates substring s[0..i) can be segmented.
 * 2. For each i, check substrings ending at i that exist in dictionary.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n)
 */

import java.util.*;

public class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (dp[j] && dict.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}
