/**
 * Problem 26: Longest Common Prefix
 * 
 * Write a function to find the longest common prefix string amongst an array of strings.
 * If there is no common prefix, return an empty string "".
 * 
 * Approach:
 * 1. Compare characters of all strings one by one
 * 2. Start with the first string as reference
 * 3. For each position, check if all strings have the same character
 * 4. Stop when a mismatch is found or we reach the end of any string
 * 
 * Time Complexity: O(n * m) - where n is number of strings, m is length of shortest string
 * Space Complexity: O(1) - only using a few variables
 */

public class LongestCommonPrefix {
    
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        if (strs.length == 1) {
            return strs[0];
        }
        
        // Use first string as reference
        String reference = strs[0];
        int prefixLength = 0;
        
        // Check each character position
        for (int i = 0; i < reference.length(); i++) {
            char currentChar = reference.charAt(i);
            
            // Check if all strings have the same character at position i
            for (int j = 1; j < strs.length; j++) {
                if (i >= strs[j].length() || strs[j].charAt(i) != currentChar) {
                    return reference.substring(0, prefixLength);
                }
            }
            
            prefixLength++;
        }
        
        return reference.substring(0, prefixLength);
    }
    
    // Alternative approach using vertical scanning
    public String longestCommonPrefixVertical(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            
            for (int j = 1; j < strs.length; j++) {
                if (i == strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }
        
        return strs[0];
    }
    
    // Alternative approach using horizontal scanning
    public String longestCommonPrefixHorizontal(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        String prefix = strs[0];
        
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        
        return prefix;
    }
    
    // Alternative approach using divide and conquer
    public String longestCommonPrefixDivideConquer(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        return longestCommonPrefixHelper(strs, 0, strs.length - 1);
    }
    
    private String longestCommonPrefixHelper(String[] strs, int left, int right) {
        if (left == right) {
            return strs[left];
        }
        
        int mid = left + (right - left) / 2;
        String leftPrefix = longestCommonPrefixHelper(strs, left, mid);
        String rightPrefix = longestCommonPrefixHelper(strs, mid + 1, right);
        
        return commonPrefix(leftPrefix, rightPrefix);
    }
    
    private String commonPrefix(String str1, String str2) {
        int minLength = Math.min(str1.length(), str2.length());
        
        for (int i = 0; i < minLength; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return str1.substring(0, i);
            }
        }
        
        return str1.substring(0, minLength);
    }
    
    // Alternative approach using binary search
    public String longestCommonPrefixBinarySearch(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        
        int minLength = Integer.MAX_VALUE;
        for (String str : strs) {
            minLength = Math.min(minLength, str.length());
        }
        
        int left = 0;
        int right = minLength;
        
        while (left < right) {
            int mid = left + (right - left + 1) / 2;
            
            if (isCommonPrefix(strs, mid)) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        
        return strs[0].substring(0, left);
    }
    
    private boolean isCommonPrefix(String[] strs, int length) {
        String prefix = strs[0].substring(0, length);
        
        for (int i = 1; i < strs.length; i++) {
            if (!strs[i].startsWith(prefix)) {
                return false;
            }
        }
        
        return true;
    }
    
    // Find longest common prefix of two strings
    public String longestCommonPrefixTwoStrings(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return "";
        }
        
        int minLength = Math.min(str1.length(), str2.length());
        
        for (int i = 0; i < minLength; i++) {
            if (str1.charAt(i) != str2.charAt(i)) {
                return str1.substring(0, i);
            }
        }
        
        return str1.substring(0, minLength);
    }
    
    // Find all common prefixes of given length
    public List<String> findAllCommonPrefixes(String[] strs, int length) {
        List<String> result = new ArrayList<>();
        
        if (strs == null || strs.length == 0 || length <= 0) {
            return result;
        }
        
        for (int i = 0; i < strs.length; i++) {
            if (strs[i].length() >= length) {
                String prefix = strs[i].substring(0, length);
                if (!result.contains(prefix)) {
                    result.add(prefix);
                }
            }
        }
        
        return result;
    }
    
    // Check if a string is a common prefix of all strings
    public boolean isCommonPrefix(String[] strs, String prefix) {
        if (strs == null || prefix == null) {
            return false;
        }
        
        for (String str : strs) {
            if (!str.startsWith(prefix)) {
                return false;
            }
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        LongestCommonPrefix solution = new LongestCommonPrefix();
        
        // Test case 1
        String[] strs1 = {"flower", "flow", "flight"};
        String result1 = solution.longestCommonPrefix(strs1);
        System.out.println("Test 1: " + result1); // Expected: "fl"
        
        // Test case 2
        String[] strs2 = {"dog", "racecar", "car"};
        String result2 = solution.longestCommonPrefix(strs2);
        System.out.println("Test 2: " + result2); // Expected: ""
        
        // Test case 3
        String[] strs3 = {"interspecies", "interstellar", "interstate"};
        String result3 = solution.longestCommonPrefix(strs3);
        System.out.println("Test 3: " + result3); // Expected: "inters"
        
        // Test case 4
        String[] strs4 = {"throne", "throne"};
        String result4 = solution.longestCommonPrefix(strs4);
        System.out.println("Test 4: " + result4); // Expected: "throne"
        
        // Test case 5 - using vertical scanning
        String[] strs5 = {"ab", "a"};
        String result5 = solution.longestCommonPrefixVertical(strs5);
        System.out.println("Test 5 (vertical): " + result5); // Expected: "a"
        
        // Test case 6 - using horizontal scanning
        String[] strs6 = {"leetcode", "leet", "lee", "le"};
        String result6 = solution.longestCommonPrefixHorizontal(strs6);
        System.out.println("Test 6 (horizontal): " + result6); // Expected: "le"
        
        // Test case 7 - using divide and conquer
        String[] strs7 = {"flower", "flow", "flight"};
        String result7 = solution.longestCommonPrefixDivideConquer(strs7);
        System.out.println("Test 7 (divide & conquer): " + result7); // Expected: "fl"
        
        // Test case 8 - using binary search
        String[] strs8 = {"flower", "flow", "flight"};
        String result8 = solution.longestCommonPrefixBinarySearch(strs8);
        System.out.println("Test 8 (binary search): " + result8); // Expected: "fl"
        
        // Test case 9 - two strings
        String str1 = "hello";
        String str2 = "help";
        String result9 = solution.longestCommonPrefixTwoStrings(str1, str2);
        System.out.println("Test 9 (two strings): " + result9); // Expected: "hel"
        
        // Test case 10 - check if common prefix
        String[] strs10 = {"flower", "flow", "flight"};
        String prefix = "fl";
        boolean isCommon = solution.isCommonPrefix(strs10, prefix);
        System.out.println("Is common prefix: " + isCommon); // Expected: true
    }
}
