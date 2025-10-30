/**
 * Problem 31: Remove Duplicate Characters
 * 
 * Remove duplicate characters from a string while maintaining the order of first occurrence.
 * 
 * Approach:
 * 1. Use LinkedHashSet to maintain insertion order and remove duplicates
 * 2. Iterate through string and add characters to set
 * 3. Build result string from set
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(n) - for the set
 */

import java.util.*;

public class RemoveDuplicateCharacters {
    
    public String removeDuplicates(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        LinkedHashSet<Character> seen = new LinkedHashSet<>();
        
        for (char c : s.toCharArray()) {
            seen.add(c);
        }
        
        StringBuilder result = new StringBuilder();
        for (char c : seen) {
            result.append(c);
        }
        
        return result.toString();
    }
    
    // Alternative approach using boolean array
    public String removeDuplicatesArray(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        boolean[] seen = new boolean[256];
        StringBuilder result = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            if (!seen[c]) {
                seen[c] = true;
                result.append(c);
            }
        }
        
        return result.toString();
    }
    
    // Alternative approach using indexOf
    public String removeDuplicatesIndexOf(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (result.indexOf(String.valueOf(c)) == -1) {
                result.append(c);
            }
        }
        
        return result.toString();
    }
    
    // Remove consecutive duplicates only
    public String removeConsecutiveDuplicates(String s) {
        if (s == null || s.length() <= 1) {
            return s;
        }
        
        StringBuilder result = new StringBuilder();
        result.append(s.charAt(0));
        
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i - 1)) {
                result.append(s.charAt(i));
            }
        }
        
        return result.toString();
    }
    
    // Remove duplicates and keep count
    public Map<Character, Integer> removeDuplicatesWithCount(String s) {
        Map<Character, Integer> countMap = new LinkedHashMap<>();
        
        if (s == null) {
            return countMap;
        }
        
        for (char c : s.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        
        return countMap;
    }
    
    public static void main(String[] args) {
        RemoveDuplicateCharacters solution = new RemoveDuplicateCharacters();
        
        // Test case 1
        String s1 = "geeksforgeeks";
        String result1 = solution.removeDuplicates(s1);
        System.out.println("Test 1: " + result1); // Expected: "geksfor"
        
        // Test case 2
        String s2 = "aabbcc";
        String result2 = solution.removeDuplicates(s2);
        System.out.println("Test 2: " + result2); // Expected: "abc"
        
        // Test case 3
        String s3 = "aaa";
        String result3 = solution.removeConsecutiveDuplicates(s3);
        System.out.println("Test 3: " + result3); // Expected: "a"
    }
}
