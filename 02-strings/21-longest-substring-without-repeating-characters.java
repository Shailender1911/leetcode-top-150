/**
 * Problem 21: Longest Substring Without Repeating Characters
 * 
 * Given a string s, find the length of the longest substring without repeating characters.
 * 
 * Approach:
 * 1. Use sliding window technique with two pointers
 * 2. Use HashSet to track characters in current window
 * 3. Expand right pointer and add characters to set
 * 4. If duplicate found, shrink window from left until duplicate is removed
 * 5. Keep track of maximum window size
 * 
 * Time Complexity: O(n) - each character is visited at most twice
 * Space Complexity: O(min(m, n)) - where m is the size of charset
 */

import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {
    
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        Set<Character> window = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            
            // Shrink window until no duplicate
            while (window.contains(rightChar)) {
                window.remove(s.charAt(left));
                left++;
            }
            
            // Add current character to window
            window.add(rightChar);
            
            // Update maximum length
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    // Alternative approach using HashMap to store character indices
    public int lengthOfLongestSubstringHashMap(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        Map<Character, Integer> charIndexMap = new HashMap<>();
        int left = 0;
        int maxLength = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            
            if (charIndexMap.containsKey(rightChar) && charIndexMap.get(rightChar) >= left) {
                left = charIndexMap.get(rightChar) + 1;
            }
            
            charIndexMap.put(rightChar, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    // Alternative approach using array for ASCII characters
    public int lengthOfLongestSubstringArray(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int[] charIndex = new int[128]; // ASCII characters
        Arrays.fill(charIndex, -1);
        
        int left = 0;
        int maxLength = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            
            if (charIndex[rightChar] >= left) {
                left = charIndex[rightChar] + 1;
            }
            
            charIndex[rightChar] = right;
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    // Find the actual longest substring (not just length)
    public String longestSubstringWithoutRepeating(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        
        Set<Character> window = new HashSet<>();
        int left = 0;
        int maxLength = 0;
        int start = 0;
        
        for (int right = 0; right < s.length(); right++) {
            char rightChar = s.charAt(right);
            
            while (window.contains(rightChar)) {
                window.remove(s.charAt(left));
                left++;
            }
            
            window.add(rightChar);
            
            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                start = left;
            }
        }
        
        return s.substring(start, start + maxLength);
    }
    
    // Count number of substrings without repeating characters
    public int countSubstringsWithoutRepeating(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            Set<Character> window = new HashSet<>();
            for (int j = i; j < s.length(); j++) {
                if (window.contains(s.charAt(j))) {
                    break;
                }
                window.add(s.charAt(j));
                count++;
            }
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        LongestSubstringWithoutRepeatingCharacters solution = new LongestSubstringWithoutRepeatingCharacters();
        
        // Test case 1
        String s1 = "abcabcbb";
        int result1 = solution.lengthOfLongestSubstring(s1);
        System.out.println("Test 1: " + result1); // Expected: 3
        System.out.println("Longest substring: " + solution.longestSubstringWithoutRepeating(s1));
        
        // Test case 2
        String s2 = "bbbbb";
        int result2 = solution.lengthOfLongestSubstring(s2);
        System.out.println("Test 2: " + result2); // Expected: 1
        System.out.println("Longest substring: " + solution.longestSubstringWithoutRepeating(s2));
        
        // Test case 3
        String s3 = "pwwkew";
        int result3 = solution.lengthOfLongestSubstring(s3);
        System.out.println("Test 3: " + result3); // Expected: 3
        System.out.println("Longest substring: " + solution.longestSubstringWithoutRepeating(s3));
        
        // Test case 4
        String s4 = "";
        int result4 = solution.lengthOfLongestSubstring(s4);
        System.out.println("Test 4: " + result4); // Expected: 0
        
        // Test case 5 - using HashMap approach
        String s5 = "dvdf";
        int result5 = solution.lengthOfLongestSubstringHashMap(s5);
        System.out.println("Test 5 (HashMap): " + result5); // Expected: 3
        
        // Test case 6 - count substrings
        String s6 = "abc";
        int count = solution.countSubstringsWithoutRepeating(s6);
        System.out.println("Count substrings: " + count); // Expected: 6
    }
}
