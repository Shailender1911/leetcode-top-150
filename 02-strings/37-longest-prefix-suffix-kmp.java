/**
 * Problem 37: Longest Prefix Suffix (KMP)
 * 
 * Find the longest prefix which is also a suffix for KMP algorithm.
 * 
 * Approach:
 * 1. Use KMP algorithm to compute LPS array
 * 2. LPS[i] = length of longest proper prefix that is also a suffix
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class LongestPrefixSuffixKMP {
    
    public int[] computeLPS(String pattern) {
        int n = pattern.length();
        int[] lps = new int[n];
        int len = 0;
        int i = 1;
        
        while (i < n) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        
        return lps;
    }
    
    public int longestPrefixSuffix(String s) {
        int[] lps = computeLPS(s);
        return lps[lps.length - 1];
    }
    
    public static void main(String[] args) {
        LongestPrefixSuffixKMP solution = new LongestPrefixSuffixKMP();
        System.out.println(solution.longestPrefixSuffix("ababab")); // 4
    }
}
