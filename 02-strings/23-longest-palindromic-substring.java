/**
 * Problem 23: Longest Palindromic Substring
 * 
 * Given a string s, return the longest palindromic substring in s.
 * 
 * Approach:
 * 1. Use expand around centers technique
 * 2. For each character, expand around it as center of odd-length palindrome
 * 3. For each pair of characters, expand around them as center of even-length palindrome
 * 4. Keep track of the longest palindrome found
 * 
 * Time Complexity: O(n²) - for each center, we expand up to n characters
 * Space Complexity: O(1) - only using a few variables
 */

public class LongestPalindromicSubstring {
    
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }
        
        int start = 0;
        int end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            // Check for odd-length palindromes
            int len1 = expandAroundCenter(s, i, i);
            
            // Check for even-length palindromes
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
    
    // Alternative approach using dynamic programming
    public String longestPalindromeDP(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }
        
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int start = 0;
        int maxLen = 1;
        
        // Every single character is a palindrome
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }
        
        // Check for palindromes of length 2
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                dp[i][i + 1] = true;
                start = i;
                maxLen = 2;
            }
        }
        
        // Check for palindromes of length 3 and more
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i < n - len + 1; i++) {
                int j = i + len - 1;
                
                if (s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]) {
                    dp[i][j] = true;
                    start = i;
                    maxLen = len;
                }
            }
        }
        
        return s.substring(start, start + maxLen);
    }
    
    // Alternative approach using Manacher's algorithm
    public String longestPalindromeManacher(String s) {
        if (s == null || s.length() < 1) {
            return "";
        }
        
        // Transform string to handle even-length palindromes
        StringBuilder sb = new StringBuilder();
        sb.append('#');
        for (char c : s.toCharArray()) {
            sb.append(c).append('#');
        }
        String transformed = sb.toString();
        
        int n = transformed.length();
        int[] radius = new int[n];
        int center = 0;
        int right = 0;
        int maxLen = 0;
        int maxCenter = 0;
        
        for (int i = 0; i < n; i++) {
            if (i < right) {
                radius[i] = Math.min(right - i, radius[2 * center - i]);
            }
            
            // Try to expand palindrome centered at i
            try {
                while (i + radius[i] + 1 < n && i - radius[i] - 1 >= 0 &&
                       transformed.charAt(i + radius[i] + 1) == transformed.charAt(i - radius[i] - 1)) {
                    radius[i]++;
                }
            } catch (StringIndexOutOfBoundsException e) {
                // Handle edge cases
            }
            
            // Update center and right if we found a longer palindrome
            if (i + radius[i] > right) {
                center = i;
                right = i + radius[i];
            }
            
            // Update maximum length
            if (radius[i] > maxLen) {
                maxLen = radius[i];
                maxCenter = i;
            }
        }
        
        // Extract the longest palindrome
        int start = (maxCenter - maxLen) / 2;
        return s.substring(start, start + maxLen);
    }
    
    // Check if a string is palindrome
    public boolean isPalindrome(String s) {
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
    
    // Count number of palindromic substrings
    public int countPalindromicSubstrings(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int count = 0;
        
        for (int i = 0; i < s.length(); i++) {
            // Count odd-length palindromes
            count += expandAroundCenter(s, i, i);
            
            // Count even-length palindromes
            count += expandAroundCenter(s, i, i + 1);
        }
        
        return count;
    }
    
    // Find all palindromic substrings
    public List<String> findAllPalindromicSubstrings(String s) {
        List<String> palindromes = new ArrayList<>();
        
        if (s == null || s.length() == 0) {
            return palindromes;
        }
        
        for (int i = 0; i < s.length(); i++) {
            // Find odd-length palindromes
            for (int j = 0; j < s.length(); j++) {
                if (i - j >= 0 && i + j < s.length() && s.charAt(i - j) == s.charAt(i + j)) {
                    palindromes.add(s.substring(i - j, i + j + 1));
                } else {
                    break;
                }
            }
            
            // Find even-length palindromes
            for (int j = 0; j < s.length(); j++) {
                if (i - j >= 0 && i + j + 1 < s.length() && s.charAt(i - j) == s.charAt(i + j + 1)) {
                    palindromes.add(s.substring(i - j, i + j + 2));
                } else {
                    break;
                }
            }
        }
        
        return palindromes;
    }
    
    public static void main(String[] args) {
        LongestPalindromicSubstring solution = new LongestPalindromicSubstring();
        
        // Test case 1
        String s1 = "babad";
        String result1 = solution.longestPalindrome(s1);
        System.out.println("Test 1: " + result1); // Expected: "bab" or "aba"
        
        // Test case 2
        String s2 = "cbbd";
        String result2 = solution.longestPalindrome(s2);
        System.out.println("Test 2: " + result2); // Expected: "bb"
        
        // Test case 3
        String s3 = "a";
        String result3 = solution.longestPalindrome(s3);
        System.out.println("Test 3: " + result3); // Expected: "a"
        
        // Test case 4
        String s4 = "ac";
        String result4 = solution.longestPalindrome(s4);
        System.out.println("Test 4: " + result4); // Expected: "a" or "c"
        
        // Test case 5 - using DP approach
        String s5 = "racecar";
        String result5 = solution.longestPalindromeDP(s5);
        System.out.println("Test 5 (DP): " + result5); // Expected: "racecar"
        
        // Test case 6 - check if palindrome
        String s6 = "racecar";
        boolean isPal = solution.isPalindrome(s6);
        System.out.println("Is palindrome: " + isPal); // Expected: true
        
        // Test case 7 - count palindromic substrings
        String s7 = "abc";
        int count = solution.countPalindromicSubstrings(s7);
        System.out.println("Count palindromic substrings: " + count); // Expected: 3
        
        // Test case 8 - find all palindromic substrings
        String s8 = "aab";
        List<String> allPalindromes = solution.findAllPalindromicSubstrings(s8);
        System.out.println("All palindromic substrings: " + allPalindromes);
        // Expected: ["a", "a", "b", "aa"]
    }
}
