/**
 * Problem 34: Count and Say
 * 
 * The count-and-say sequence is a sequence of digit strings defined by the recursive formula.
 * 
 * Approach:
 * 1. Start with "1"
 * 2. For each subsequent term, count consecutive same digits and say them
 * 3. Build next string by reading previous string
 * 
 * Time Complexity: O(2^n) - exponential growth of string length
 * Space Complexity: O(2^n) - for storing the result string
 */

public class CountAndSay {
    
    public String countAndSay(int n) {
        if (n <= 0) return "";
        if (n == 1) return "1";
        
        String prev = "1";
        
        for (int i = 2; i <= n; i++) {
            StringBuilder curr = new StringBuilder();
            int count = 1;
            
            for (int j = 1; j < prev.length(); j++) {
                if (prev.charAt(j) == prev.charAt(j - 1)) {
                    count++;
                } else {
                    curr.append(count).append(prev.charAt(j - 1));
                    count = 1;
                }
            }
            curr.append(count).append(prev.charAt(prev.length() - 1));
            prev = curr.toString();
        }
        
        return prev;
    }
    
    public static void main(String[] args) {
        CountAndSay solution = new CountAndSay();
        System.out.println("n=4: " + solution.countAndSay(4)); // "1211"
    }
}
