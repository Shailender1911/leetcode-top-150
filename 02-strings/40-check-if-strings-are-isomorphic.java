/**
 * Problem 40: Check if Strings are Isomorphic
 * 
 * Two strings are isomorphic if characters can be replaced to get the other.
 * 
 * Approach:
 * 1. Use HashMap to track character mappings
 * 2. Check both directions for one-to-one mapping
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1) - fixed size map
 */

import java.util.*;

public class CheckIfStringsAreIsomorphic {
    
    public boolean isIsomorphic(String s, String t) {
        if (s == null || t == null || s.length() != t.length()) {
            return false;
        }
        
        Map<Character, Character> sToT = new HashMap<>();
        Map<Character, Character> tToS = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            
            if (sToT.containsKey(sChar) && sToT.get(sChar) != tChar) {
                return false;
            }
            if (tToS.containsKey(tChar) && tToS.get(tChar) != sChar) {
                return false;
            }
            
            sToT.put(sChar, tChar);
            tToS.put(tChar, sChar);
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        CheckIfStringsAreIsomorphic solution = new CheckIfStringsAreIsomorphic();
        System.out.println(solution.isIsomorphic("egg", "add")); // true
    }
}
