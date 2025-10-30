/**
 * Problem 25: Check for Anagram
 * 
 * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase.
 * 
 * Approach:
 * 1. Sort both strings and compare
 * 2. Use character count array to count occurrences
 * 3. Use HashMap to count occurrences
 * 4. Use XOR operation for single pass
 * 
 * Time Complexity: O(n log n) for sorting, O(n) for counting approaches
 * Space Complexity: O(1) for sorting, O(1) for counting approaches
 */

import java.util.*;

public class CheckForAnagram {
    
    public boolean isAnagram(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        // Sort both strings and compare
        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();
        
        Arrays.sort(sArray);
        Arrays.sort(tArray);
        
        return Arrays.equals(sArray, tArray);
    }
    
    // Alternative approach using character count array
    public boolean isAnagramCount(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        int[] count = new int[26]; // Assuming lowercase letters only
        
        // Count characters in s
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        // Decrement count for characters in t
        for (char c : t.toCharArray()) {
            count[c - 'a']--;
        }
        
        // Check if all counts are zero
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        
        return true;
    }
    
    // Alternative approach using HashMap
    public boolean isAnagramHashMap(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        Map<Character, Integer> countMap = new HashMap<>();
        
        // Count characters in s
        for (char c : s.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }
        
        // Decrement count for characters in t
        for (char c : t.toCharArray()) {
            countMap.put(c, countMap.getOrDefault(c, 0) - 1);
        }
        
        // Check if all counts are zero
        for (int count : countMap.values()) {
            if (count != 0) {
                return false;
            }
        }
        
        return true;
    }
    
    // Alternative approach using XOR (for single character difference)
    public boolean isAnagramXOR(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        int xor = 0;
        int sum = 0;
        
        for (int i = 0; i < s.length(); i++) {
            xor ^= s.charAt(i) ^ t.charAt(i);
            sum += s.charAt(i) - t.charAt(i);
        }
        
        return xor == 0 && sum == 0;
    }
    
    // Check if two strings are anagrams ignoring case
    public boolean isAnagramIgnoreCase(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        return isAnagramCount(s.toLowerCase(), t.toLowerCase());
    }
    
    // Check if two strings are anagrams ignoring spaces and punctuation
    public boolean isAnagramIgnoreSpaces(String s, String t) {
        if (s == null || t == null) {
            return false;
        }
        
        // Remove spaces and punctuation
        String sClean = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        String tClean = t.replaceAll("[^a-zA-Z]", "").toLowerCase();
        
        return isAnagramCount(sClean, tClean);
    }
    
    // Find all anagrams of a string in a list
    public List<String> findAnagrams(String target, List<String> words) {
        List<String> result = new ArrayList<>();
        
        if (target == null || words == null) {
            return result;
        }
        
        for (String word : words) {
            if (isAnagram(target, word)) {
                result.add(word);
            }
        }
        
        return result;
    }
    
    // Group anagrams from a list of strings
    public List<List<String>> groupAnagrams(List<String> words) {
        Map<String, List<String>> anagramGroups = new HashMap<>();
        
        if (words == null) {
            return new ArrayList<>();
        }
        
        for (String word : words) {
            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            
            anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        
        return new ArrayList<>(anagramGroups.values());
    }
    
    // Check if a string can be rearranged to form another string
    public boolean canRearrange(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        return isAnagramCount(s, t);
    }
    
    // Find the minimum number of character deletions to make two strings anagrams
    public int minDeletionsToMakeAnagram(String s, String t) {
        if (s == null || t == null) {
            return -1;
        }
        
        int[] count = new int[26];
        
        // Count characters in s
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        
        // Decrement count for characters in t
        for (char c : t.toCharArray()) {
            count[c - 'a']--;
        }
        
        int deletions = 0;
        for (int c : count) {
            deletions += Math.abs(c);
        }
        
        return deletions;
    }
    
    public static void main(String[] args) {
        CheckForAnagram solution = new CheckForAnagram();
        
        // Test case 1
        String s1 = "anagram";
        String t1 = "nagaram";
        boolean result1 = solution.isAnagram(s1, t1);
        System.out.println("Test 1: " + result1); // Expected: true
        
        // Test case 2
        String s2 = "rat";
        String t2 = "car";
        boolean result2 = solution.isAnagram(s2, t2);
        System.out.println("Test 2: " + result2); // Expected: false
        
        // Test case 3
        String s3 = "listen";
        String t3 = "silent";
        boolean result3 = solution.isAnagramCount(s3, t3);
        System.out.println("Test 3 (count): " + result3); // Expected: true
        
        // Test case 4
        String s4 = "a";
        String t4 = "ab";
        boolean result4 = solution.isAnagram(s4, t4);
        System.out.println("Test 4: " + result4); // Expected: false
        
        // Test case 5 - ignore case
        String s5 = "Listen";
        String t5 = "Silent";
        boolean result5 = solution.isAnagramIgnoreCase(s5, t5);
        System.out.println("Test 5 (ignore case): " + result5); // Expected: true
        
        // Test case 6 - ignore spaces
        String s6 = "a gentleman";
        String t6 = "elegant man";
        boolean result6 = solution.isAnagramIgnoreSpaces(s6, t6);
        System.out.println("Test 6 (ignore spaces): " + result6); // Expected: true
        
        // Test case 7 - find anagrams
        String target = "listen";
        List<String> words = Arrays.asList("silent", "enlist", "tinsel", "hello", "world");
        List<String> anagrams = solution.findAnagrams(target, words);
        System.out.println("Anagrams of 'listen': " + anagrams);
        // Expected: [silent, enlist, tinsel]
        
        // Test case 8 - group anagrams
        List<String> wordList = Arrays.asList("eat", "tea", "tan", "ate", "nat", "bat");
        List<List<String>> groups = solution.groupAnagrams(wordList);
        System.out.println("Grouped anagrams: " + groups);
        // Expected: [[eat, tea, ate], [tan, nat], [bat]]
        
        // Test case 9 - minimum deletions
        String s9 = "abc";
        String t9 = "cde";
        int deletions = solution.minDeletionsToMakeAnagram(s9, t9);
        System.out.println("Minimum deletions: " + deletions); // Expected: 4
    }
}
