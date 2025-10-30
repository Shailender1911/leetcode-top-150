/**
 * Problem 39: Check if Rotations
 * 
 * Check if one string is a rotation of another.
 * 
 * Approach:
 * 1. Concatenate string with itself
 * 2. Check if other string is substring
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class CheckIfRotations {
    
    public boolean isRotation(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        
        String doubled = s1 + s1;
        return doubled.contains(s2);
    }
    
    public static void main(String[] args) {
        CheckIfRotations solution = new CheckIfRotations();
        System.out.println(solution.isRotation("waterbottle", "erbottlewat")); // true
    }
}
