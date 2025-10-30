/**
 * Problem 22: Group Anagrams
 * 
 * Given an array of strings strs, group the anagrams together. You can return the answer in any order.
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase.
 * 
 * Approach:
 * 1. Use HashMap with sorted string as key
 * 2. For each string, sort its characters to create a key
 * 3. Group strings with the same key together
 * 4. Return all groups as a list
 * 
 * Time Complexity: O(n * m log m) - where n is number of strings, m is average length
 * Space Complexity: O(n * m) - for storing all strings
 */

import java.util.*;

public class GroupAnagrams {
    
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        
        Map<String, List<String>> anagramGroups = new HashMap<>();
        
        for (String str : strs) {
            // Sort characters to create key
            char[] charArray = str.toCharArray();
            Arrays.sort(charArray);
            String key = new String(charArray);
            
            // Add to corresponding group
            anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(anagramGroups.values());
    }
    
    // Alternative approach using character count as key
    public List<List<String>> groupAnagramsCount(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        
        Map<String, List<String>> anagramGroups = new HashMap<>();
        
        for (String str : strs) {
            // Create key based on character count
            String key = createCountKey(str);
            
            // Add to corresponding group
            anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(anagramGroups.values());
    }
    
    private String createCountKey(String str) {
        int[] count = new int[26]; // Assuming lowercase letters only
        
        for (char c : str.toCharArray()) {
            count[c - 'a']++;
        }
        
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            key.append('#').append(count[i]);
        }
        
        return key.toString();
    }
    
    // Alternative approach using prime numbers
    public List<List<String>> groupAnagramsPrime(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        
        Map<Long, List<String>> anagramGroups = new HashMap<>();
        
        for (String str : strs) {
            long key = createPrimeKey(str);
            anagramGroups.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        
        return new ArrayList<>(anagramGroups.values());
    }
    
    private long createPrimeKey(String str) {
        int[] primes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101};
        long key = 1;
        
        for (char c : str.toCharArray()) {
            key *= primes[c - 'a'];
        }
        
        return key;
    }
    
    // Check if two strings are anagrams
    public boolean areAnagrams(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        
        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();
        
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        return Arrays.equals(arr1, arr2);
    }
    
    // Check if two strings are anagrams using character count
    public boolean areAnagramsCount(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        
        int[] count = new int[26];
        
        for (char c : s1.toCharArray()) {
            count[c - 'a']++;
        }
        
        for (char c : s2.toCharArray()) {
            count[c - 'a']--;
        }
        
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }
        
        return true;
    }
    
    // Find all anagram pairs
    public List<List<String>> findAnagramPairs(String[] strs) {
        List<List<String>> pairs = new ArrayList<>();
        
        for (int i = 0; i < strs.length; i++) {
            for (int j = i + 1; j < strs.length; j++) {
                if (areAnagrams(strs[i], strs[j])) {
                    pairs.add(Arrays.asList(strs[i], strs[j]));
                }
            }
        }
        
        return pairs;
    }
    
    public static void main(String[] args) {
        GroupAnagrams solution = new GroupAnagrams();
        
        // Test case 1
        String[] strs1 = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> result1 = solution.groupAnagrams(strs1);
        System.out.println("Test 1: " + result1);
        // Expected: [["bat"], ["nat", "tan"], ["ate", "eat", "tea"]]
        
        // Test case 2
        String[] strs2 = {""};
        List<List<String>> result2 = solution.groupAnagrams(strs2);
        System.out.println("Test 2: " + result2);
        // Expected: [[""]]
        
        // Test case 3
        String[] strs3 = {"a"};
        List<List<String>> result3 = solution.groupAnagrams(strs3);
        System.out.println("Test 3: " + result3);
        // Expected: [["a"]]
        
        // Test case 4 - using count approach
        String[] strs4 = {"listen", "silent", "enlist"};
        List<List<String>> result4 = solution.groupAnagramsCount(strs4);
        System.out.println("Test 4 (count): " + result4);
        // Expected: [["listen", "silent", "enlist"]]
        
        // Test case 5 - check if anagrams
        String s1 = "listen";
        String s2 = "silent";
        boolean areAnagrams = solution.areAnagrams(s1, s2);
        System.out.println("Are anagrams: " + areAnagrams); // Expected: true
        
        // Test case 6 - find anagram pairs
        String[] strs6 = {"cat", "dog", "tac", "god", "act"};
        List<List<String>> pairs = solution.findAnagramPairs(strs6);
        System.out.println("Anagram pairs: " + pairs);
        // Expected: [["cat", "tac"], ["cat", "act"], ["tac", "act"], ["dog", "god"]]
    }
}
