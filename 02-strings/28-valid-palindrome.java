/**
 * Problem 28: Valid Palindrome
 * 
 * A phrase is a palindrome if, after converting all uppercase letters into lowercase letters 
 * and removing all non-alphanumeric characters, it reads the same forward and backward.
 * 
 * Approach:
 * 1. Use two pointers from both ends
 * 2. Skip non-alphanumeric characters
 * 3. Compare characters (case-insensitive)
 * 4. Move pointers inward until they meet
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(1) - only using a few variables
 */

public class ValidPalindrome {
    
    public boolean isPalindrome(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }
        
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            // Skip non-alphanumeric characters from left
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            
            // Skip non-alphanumeric characters from right
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            
            // Compare characters (case-insensitive)
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            
            left++;
            right--;
        }
        
        return true;
    }
    
    // Alternative approach using StringBuilder
    public boolean isPalindromeStringBuilder(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }
        
        StringBuilder cleaned = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                cleaned.append(Character.toLowerCase(c));
            }
        }
        
        String cleanedStr = cleaned.toString();
        int left = 0;
        int right = cleanedStr.length() - 1;
        
        while (left < right) {
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    // Alternative approach using regex
    public boolean isPalindromeRegex(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }
        
        // Remove all non-alphanumeric characters and convert to lowercase
        String cleaned = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        int left = 0;
        int right = cleaned.length() - 1;
        
        while (left < right) {
            if (cleaned.charAt(left) != cleaned.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    // Check if a string is palindrome (only alphanumeric)
    public boolean isPalindromeAlphanumeric(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }
        
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    // Check if a string is palindrome (case-sensitive)
    public boolean isPalindromeCaseSensitive(String s) {
        if (s == null || s.length() <= 1) {
            return true;
        }
        
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    // Find the longest palindromic substring
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }
        
        int start = 0;
        int end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i);
            int len2 = expandAroundCenter(s, i, i + 1);
            int len = Math.max(len1, len2);
            
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        
        return s.substring(start, end + 1);
    }
    
    private int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }
    
    // Count number of palindromic substrings
    public int countPalindromicSubstrings(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            count += expandAroundCenter(s, i, i);
            count += expandAroundCenter(s, i, i + 1);
        }
        
        return count;
    }
    
    public static void main(String[] args) {
        ValidPalindrome solution = new ValidPalindrome();
        
        // Test case 1
        String s1 = "A man, a plan, a canal: Panama";
        boolean result1 = solution.isPalindrome(s1);
        System.out.println("Test 1: " + result1); // Expected: true
        
        // Test case 2
        String s2 = "race a car";
        boolean result2 = solution.isPalindrome(s2);
        System.out.println("Test 2: " + result2); // Expected: false
        
        // Test case 3
        String s3 = " ";
        boolean result3 = solution.isPalindrome(s3);
        System.out.println("Test 3: " + result3); // Expected: true
        
        // Test case 4 - using StringBuilder approach
        String s4 = "A man, a plan, a canal: Panama";
        boolean result4 = solution.isPalindromeStringBuilder(s4);
        System.out.println("Test 4 (StringBuilder): " + result4); // Expected: true
        
        // Test case 5 - using regex approach
        String s5 = "race a car";
        boolean result5 = solution.isPalindromeRegex(s5);
        System.out.println("Test 5 (regex): " + result5); // Expected: false
        
        // Test case 6 - alphanumeric only
        String s6 = "racecar";
        boolean result6 = solution.isPalindromeAlphanumeric(s6);
        System.out.println("Test 6 (alphanumeric): " + result6); // Expected: true
        
        // Test case 7 - case sensitive
        String s7 = "Racecar";
        boolean result7 = solution.isPalindromeCaseSensitive(s7);
        System.out.println("Test 7 (case sensitive): " + result7); // Expected: false
        
        // Test case 8 - longest palindrome
        String s8 = "babad";
        String longest = solution.longestPalindrome(s8);
        System.out.println("Longest palindrome: " + longest); // Expected: "bab" or "aba"
        
        // Test case 9 - count palindromic substrings
        String s9 = "abc";
        int count = solution.countPalindromicSubstrings(s9);
        System.out.println("Count palindromic substrings: " + count); // Expected: 3
    }
}
