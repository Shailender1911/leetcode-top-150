/**
 * Problem 33: Reverse Words in a Sentence
 * 
 * Given an input string s, reverse the order of the words.
 * 
 * Approach:
 * 1. Split string by spaces
 * 2. Reverse the array of words
 * 3. Join words back with spaces
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(n) - for storing words array
 */

public class ReverseWordsInSentence {
    
    public String reverseWords(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        
        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        
        for (int i = words.length - 1; i >= 0; i--) {
            result.append(words[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        
        return result.toString();
    }
    
    // Alternative approach using two pointers
    public String reverseWordsTwoPointers(String s) {
        if (s == null || s.length() == 0) {
            return "";
        }
        
        char[] chars = s.toCharArray();
        int n = chars.length;
        
        // Reverse entire string
        reverse(chars, 0, n - 1);
        
        // Reverse each word
        int start = 0;
        int end = 0;
        
        while (start < n) {
            // Skip spaces
            while (start < n && chars[start] == ' ') {
                start++;
            }
            end = start;
            
            // Find end of word
            while (end < n && chars[end] != ' ') {
                end++;
            }
            
            // Reverse word
            reverse(chars, start, end - 1);
            start = end;
        }
        
        // Remove extra spaces
        return cleanSpaces(chars);
    }
    
    private void reverse(char[] chars, int left, int right) {
        while (left < right) {
            char temp = chars[left];
            chars[left++] = chars[right];
            chars[right--] = temp;
        }
    }
    
    private String cleanSpaces(char[] chars) {
        int n = chars.length;
        int i = 0, j = 0;
        
        while (j < n) {
            while (j < n && chars[j] == ' ') j++;
            while (j < n && chars[j] != ' ') chars[i++] = chars[j++];
            while (j < n && chars[j] == ' ') j++;
            if (j < n) chars[i++] = ' ';
        }
        
        return new String(chars).substring(0, i);
    }
    
    public static void main(String[] args) {
        ReverseWordsInSentence solution = new ReverseWordsInSentence();
        
        String s1 = "the sky is blue";
        String result1 = solution.reverseWords(s1);
        System.out.println("Test 1: " + result1); // "blue is sky the"
    }
}
