/**
 * Problem 30: Multiply Strings
 * 
 * Given two non-negative integers num1 and num2 represented as strings, return the product of num1 and num2.
 * 
 * Approach:
 * 1. Use array to store result digits
 * 2. Multiply each digit of num1 with each digit of num2
 * 3. Store result at position i+j and i+j+1
 * 4. Handle carry and convert result array to string
 * 
 * Time Complexity: O(n * m) - where n and m are lengths of num1 and num2
 * Space Complexity: O(n + m) - for the result array
 */

public class MultiplyStrings {
    
    public String multiply(String num1, String num2) {
        if (num1 == null || num2 == null || num1.equals("0") || num2.equals("0")) {
            return "0";
        }
        
        int m = num1.length();
        int n = num2.length();
        int[] result = new int[m + n];
        
        // Multiply each digit
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int mul = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                int pos1 = i + j;
                int pos2 = i + j + 1;
                
                int sum = mul + result[pos2];
                result[pos2] = sum % 10;
                result[pos1] += sum / 10;
            }
        }
        
        // Convert result array to string
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (sb.length() != 0 || result[i] != 0) {
                sb.append(result[i]);
            }
        }
        
        return sb.length() == 0 ? "0" : sb.toString();
    }
    
    // Alternative approach using BigInteger (for reference)
    public String multiplyBigInteger(String num1, String num2) {
        java.math.BigInteger n1 = new java.math.BigInteger(num1);
        java.math.BigInteger n2 = new java.math.BigInteger(num2);
        return n1.multiply(n2).toString();
    }
    
    // Add two numbers represented as strings
    public String addStrings(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int carry = 0;
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        
        while (i >= 0 || j >= 0 || carry != 0) {
            int digit1 = i >= 0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? num2.charAt(j) - '0' : 0;
            int sum = digit1 + digit2 + carry;
            
            sb.append(sum % 10);
            carry = sum / 10;
            i--;
            j--;
        }
        
        return sb.reverse().toString();
    }
    
    public static void main(String[] args) {
        MultiplyStrings solution = new MultiplyStrings();
        
        // Test case 1
        String num1 = "2";
        String num2 = "3";
        String result1 = solution.multiply(num1, num2);
        System.out.println("Test 1: " + result1); // Expected: "6"
        
        // Test case 2
        String num3 = "123";
        String num4 = "456";
        String result2 = solution.multiply(num3, num4);
        System.out.println("Test 2: " + result2); // Expected: "56088"
        
        // Test case 3
        String num5 = "0";
        String num6 = "123";
        String result3 = solution.multiply(num5, num6);
        System.out.println("Test 3: " + result3); // Expected: "0"
    }
}
