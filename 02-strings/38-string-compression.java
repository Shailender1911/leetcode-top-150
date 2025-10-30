/**
 * Problem 38: String Compression
 * 
 * Compress string by replacing consecutive characters with count.
 * 
 * Approach:
 * 1. Use two pointers to track consecutive characters
 * 2. Write compressed string in-place
 * 
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class StringCompression {
    
    public int compress(char[] chars) {
        int write = 0;
        int read = 0;
        
        while (read < chars.length) {
            char currentChar = chars[read];
            int count = 0;
            
            while (read < chars.length && chars[read] == currentChar) {
                read++;
                count++;
            }
            
            chars[write++] = currentChar;
            
            if (count > 1) {
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }
        
        return write;
    }
    
    public static void main(String[] args) {
        StringCompression solution = new StringCompression();
        char[] chars = {'a','a','b','b','c','c','c'};
        System.out.println(solution.compress(chars)); // 6
    }
}
