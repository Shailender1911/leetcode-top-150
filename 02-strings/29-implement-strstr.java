/**
 * Problem 29: Implement strStr()
 * 
 * Return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.
 * 
 * Approach:
 * 1. Use sliding window technique
 * 2. Check each possible starting position in haystack
 * 3. Compare characters of needle with haystack substring
 * 4. Return index when match is found
 * 
 * Time Complexity: O(n * m) - where n is haystack length, m is needle length
 * Space Complexity: O(1) - only using a few variables
 */

public class ImplementStrStr {
    
    public int strStr(String haystack, String needle) {
        if (needle == null || needle.length() == 0) {
            return 0;
        }
        
        if (haystack == null || haystack.length() < needle.length()) {
            return -1;
        }
        
        int haystackLen = haystack.length();
        int needleLen = needle.length();
        
        for (int i = 0; i <= haystackLen - needleLen; i++) {
            int j = 0;
            
            while (j < needleLen && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            
            if (j == needleLen) {
                return i;
            }
        }
        
        return -1;
    }
    
    // Alternative approach using KMP algorithm
    public int strStrKMP(String haystack, String needle) {
        if (needle == null || needle.length() == 0) {
            return 0;
        }
        
        if (haystack == null || haystack.length() < needle.length()) {
            return -1;
        }
        
        int[] lps = computeLPS(needle);
        int i = 0; // index for haystack
        int j = 0; // index for needle
        
        while (i < haystack.length()) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                
                if (j == needle.length()) {
                    return i - j;
                }
            } else {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }
        
        return -1;
    }
    
    // Compute Longest Prefix Suffix array for KMP
    private int[] computeLPS(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;
        
        while (i < pattern.length()) {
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
    
    // Alternative approach using built-in indexOf
    public int strStrBuiltIn(String haystack, String needle) {
        if (needle == null || needle.length() == 0) {
            return 0;
        }
        
        return haystack != null ? haystack.indexOf(needle) : -1;
    }
    
    // Find all occurrences of needle in haystack
    public int[] findAllOccurrences(String haystack, String needle) {
        if (needle == null || needle.length() == 0 || haystack == null) {
            return new int[0];
        }
        
        java.util.List<Integer> indices = new java.util.ArrayList<>();
        int index = 0;
        
        while ((index = strStr(haystack.substring(index), needle)) != -1) {
            indices.add(index);
            index++;
        }
        
        return indices.stream().mapToInt(i -> i).toArray();
    }
    
    // Check if needle is a substring of haystack
    public boolean isSubstring(String haystack, String needle) {
        return strStr(haystack, needle) != -1;
    }
    
    // Count occurrences of needle in haystack
    public int countOccurrences(String haystack, String needle) {
        if (needle == null || needle.length() == 0 || haystack == null) {
            return 0;
        }
        
        int count = 0;
        int index = 0;
        
        while ((index = strStr(haystack.substring(index), needle)) != -1) {
            count++;
            index++;
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        ImplementStrStr solution = new ImplementStrStr();
        
        // Test case 1
        String haystack1 = "hello";
        String needle1 = "ll";
        int result1 = solution.strStr(haystack1, needle1);
        System.out.println("Test 1: " + result1); // Expected: 2
        
        // Test case 2
        String haystack2 = "aaaaa";
        String needle2 = "bba";
        int result2 = solution.strStr(haystack2, needle2);
        System.out.println("Test 2: " + result2); // Expected: -1
        
        // Test case 3
        String haystack3 = "";
        String needle3 = "";
        int result3 = solution.strStr(haystack3, needle3);
        System.out.println("Test 3: " + result3); // Expected: 0
        
        // Test case 4 - using KMP
        String haystack4 = "ababcabcabababd";
        String needle4 = "ababd";
        int result4 = solution.strStrKMP(haystack4, needle4);
        System.out.println("Test 4 (KMP): " + result4); // Expected: 10
        
        // Test case 5 - find all occurrences
        String haystack5 = "ababcabcabababd";
        String needle5 = "aba";
        int[] allOccurrences = solution.findAllOccurrences(haystack5, needle5);
        System.out.println("All occurrences: " + java.util.Arrays.toString(allOccurrences));
        // Expected: [0, 5]
        
        // Test case 6 - count occurrences
        String haystack6 = "ababcabcabababd";
        String needle6 = "aba";
        int count = solution.countOccurrences(haystack6, needle6);
        System.out.println("Count occurrences: " + count); // Expected: 2
    }
}
