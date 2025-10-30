/**
 * Problem 24: Smallest Window Containing All Characters
 * 
 * Given a string S and a string T, find the minimum window in S which will contain all the 
 * characters in T in complexity O(n).
 * 
 * Approach:
 * 1. Use sliding window technique with two pointers
 * 2. Expand right pointer until all characters in T are covered
 * 3. Contract left pointer to find the minimum window
 * 4. Keep track of the minimum window size and its indices
 * 
 * Time Complexity: O(n) - each character is visited at most twice
 * Space Complexity: O(1) - using fixed size arrays for character count
 */

import java.util.*;

public class SmallestWindowContainingAllCharacters {
    
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        
        // Count characters in T
        int[] tCount = new int[128];
        for (char c : t.toCharArray()) {
            tCount[c]++;
        }
        
        int left = 0;
        int right = 0;
        int minLeft = 0;
        int minLen = Integer.MAX_VALUE;
        int count = t.length(); // Number of characters to be covered
        
        // Expand right pointer
        while (right < s.length()) {
            char rightChar = s.charAt(right);
            
            // If current character is in T, decrement count
            if (tCount[rightChar] > 0) {
                count--;
            }
            tCount[rightChar]--;
            right++;
            
            // When all characters are covered, try to contract window
            while (count == 0) {
                // Update minimum window
                if (right - left < minLen) {
                    minLen = right - left;
                    minLeft = left;
                }
                
                char leftChar = s.charAt(left);
                tCount[leftChar]++;
                
                // If we're removing a character that's in T, increment count
                if (tCount[leftChar] > 0) {
                    count++;
                }
                left++;
            }
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
    
    // Alternative approach using HashMap
    public String minWindowHashMap(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }
        
        Map<Character, Integer> tCount = new HashMap<>();
        for (char c : t.toCharArray()) {
            tCount.put(c, tCount.getOrDefault(c, 0) + 1);
        }
        
        int left = 0;
        int right = 0;
        int minLeft = 0;
        int minLen = Integer.MAX_VALUE;
        int count = t.length();
        
        while (right < s.length()) {
            char rightChar = s.charAt(right);
            
            if (tCount.containsKey(rightChar)) {
                if (tCount.get(rightChar) > 0) {
                    count--;
                }
                tCount.put(rightChar, tCount.get(rightChar) - 1);
            }
            right++;
            
            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    minLeft = left;
                }
                
                char leftChar = s.charAt(left);
                if (tCount.containsKey(leftChar)) {
                    tCount.put(leftChar, tCount.get(leftChar) + 1);
                    if (tCount.get(leftChar) > 0) {
                        count++;
                    }
                }
                left++;
            }
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
    
    // Find all minimum windows (if there are multiple)
    public List<String> findAllMinWindows(String s, String t) {
        List<String> result = new ArrayList<>();
        
        if (s == null || t == null || s.length() < t.length()) {
            return result;
        }
        
        int[] tCount = new int[128];
        for (char c : t.toCharArray()) {
            tCount[c]++;
        }
        
        int left = 0;
        int right = 0;
        int count = t.length();
        int minLen = Integer.MAX_VALUE;
        
        while (right < s.length()) {
            char rightChar = s.charAt(right);
            
            if (tCount[rightChar] > 0) {
                count--;
            }
            tCount[rightChar]--;
            right++;
            
            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    result.clear();
                    result.add(s.substring(left, right));
                } else if (right - left == minLen) {
                    result.add(s.substring(left, right));
                }
                
                char leftChar = s.charAt(left);
                tCount[leftChar]++;
                if (tCount[leftChar] > 0) {
                    count++;
                }
                left++;
            }
        }
        
        return result;
    }
    
    // Check if a window contains all characters of T
    public boolean containsAllCharacters(String window, String t) {
        if (window == null || t == null || window.length() < t.length()) {
            return false;
        }
        
        int[] tCount = new int[128];
        for (char c : t.toCharArray()) {
            tCount[c]++;
        }
        
        for (char c : window.toCharArray()) {
            tCount[c]--;
        }
        
        for (int count : tCount) {
            if (count > 0) {
                return false;
            }
        }
        
        return true;
    }
    
    // Find minimum window for each character in T
    public Map<Character, String> findMinWindowForEachChar(String s, String t) {
        Map<Character, String> result = new HashMap<>();
        
        if (s == null || t == null) {
            return result;
        }
        
        for (char c : t.toCharArray()) {
            if (!result.containsKey(c)) {
                String minWindow = findMinWindowForChar(s, c);
                if (!minWindow.isEmpty()) {
                    result.put(c, minWindow);
                }
            }
        }
        
        return result;
    }
    
    private String findMinWindowForChar(String s, char target) {
        int left = 0;
        int right = 0;
        int minLeft = 0;
        int minLen = Integer.MAX_VALUE;
        
        while (right < s.length()) {
            if (s.charAt(right) == target) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    minLeft = left;
                }
                left = right + 1;
            }
            right++;
        }
        
        return minLen == Integer.MAX_VALUE ? "" : s.substring(minLeft, minLeft + minLen);
    }
    
    public static void main(String[] args) {
        SmallestWindowContainingAllCharacters solution = new SmallestWindowContainingAllCharacters();
        
        // Test case 1
        String s1 = "ADOBECODEBANC";
        String t1 = "ABC";
        String result1 = solution.minWindow(s1, t1);
        System.out.println("Test 1: " + result1); // Expected: "BANC"
        
        // Test case 2
        String s2 = "a";
        String t2 = "a";
        String result2 = solution.minWindow(s2, t2);
        System.out.println("Test 2: " + result2); // Expected: "a"
        
        // Test case 3
        String s3 = "a";
        String t3 = "aa";
        String result3 = solution.minWindow(s3, t3);
        System.out.println("Test 3: " + result3); // Expected: ""
        
        // Test case 4 - using HashMap approach
        String s4 = "ab";
        String t4 = "b";
        String result4 = solution.minWindowHashMap(s4, t4);
        System.out.println("Test 4 (HashMap): " + result4); // Expected: "b"
        
        // Test case 5 - find all minimum windows
        String s5 = "abab";
        String t5 = "ab";
        List<String> allWindows = solution.findAllMinWindows(s5, t5);
        System.out.println("All minimum windows: " + allWindows);
        // Expected: ["ab", "ab"]
        
        // Test case 6 - check if window contains all characters
        String window = "BANC";
        String t6 = "ABC";
        boolean contains = solution.containsAllCharacters(window, t6);
        System.out.println("Contains all characters: " + contains); // Expected: true
        
        // Test case 7 - find minimum window for each character
        String s7 = "ADOBECODEBANC";
        String t7 = "ABC";
        Map<Character, String> charWindows = solution.findMinWindowForEachChar(s7, t7);
        System.out.println("Min window for each char: " + charWindows);
        // Expected: {A=ADOBEC, B=B, C=C}
    }
}
