/**
 * Problem 35: Run-Length Encoding
 * 
 * Encode a string by replacing consecutive characters with count and character.
 * 
 * Approach:
 * 1. Traverse string and count consecutive characters
 * 2. Append count and character to result
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class RunLengthEncoding {
    
    public String encode(String s) {
        if (s == null || s.length() == 0) return "";
        
        StringBuilder result = new StringBuilder();
        int count = 1;
        
        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                result.append(count).append(s.charAt(i - 1));
                count = 1;
            }
        }
        result.append(count).append(s.charAt(s.length() - 1));
        
        return result.toString();
    }
    
    public String decode(String s) {
        if (s == null || s.length() == 0) return "";
        
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < s.length(); i += 2) {
            int count = Character.getNumericValue(s.charAt(i));
            char c = s.charAt(i + 1);
            for (int j = 0; j < count; j++) {
                result.append(c);
            }
        }
        
        return result.toString();
    }
    
    public static void main(String[] args) {
        RunLengthEncoding solution = new RunLengthEncoding();
        String encoded = solution.encode("aaaabbbcc");
        System.out.println("Encoded: " + encoded); // "4a3b2c"
    }
}
