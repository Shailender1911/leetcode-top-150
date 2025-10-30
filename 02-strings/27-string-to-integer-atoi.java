/**
 * Problem 27: String to Integer (Atoi)
 * 
 * Implement the myAtoi(string s) function, which converts a string to a 32-bit signed integer.
 * The algorithm for myAtoi(string s) is as follows:
 * 1. Read in and ignore any leading whitespace
 * 2. Check if the next character is '-' or '+'
 * 3. Read in next the characters until the next non-digit character or the end of the input
 * 4. Convert these digits into an integer
 * 5. If the integer is out of range, clamp it to the range [-2^31, 2^31 - 1]
 * 
 * Approach:
 * 1. Skip leading whitespace
 * 2. Handle sign character
 * 3. Process digits one by one
 * 4. Handle overflow by checking before multiplication
 * 5. Return clamped result
 * 
 * Time Complexity: O(n) - single pass through the string
 * Space Complexity: O(1) - only using a few variables
 */

public class StringToIntegerAtoi {
    
    public int myAtoi(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int index = 0;
        int sign = 1;
        int result = 0;
        
        // Skip leading whitespace
        while (index < s.length() && s.charAt(index) == ' ') {
            index++;
        }
        
        // Handle sign
        if (index < s.length() && (s.charAt(index) == '+' || s.charAt(index) == '-')) {
            sign = s.charAt(index) == '-' ? -1 : 1;
            index++;
        }
        
        // Process digits
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            int digit = s.charAt(index) - '0';
            
            // Check for overflow before multiplication
            if (result > (Integer.MAX_VALUE - digit) / 10) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            
            result = result * 10 + digit;
            index++;
        }
        
        return sign * result;
    }
    
    // Alternative approach using long for overflow detection
    public int myAtoiLong(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int index = 0;
        int sign = 1;
        long result = 0;
        
        // Skip leading whitespace
        while (index < s.length() && s.charAt(index) == ' ') {
            index++;
        }
        
        // Handle sign
        if (index < s.length() && (s.charAt(index) == '+' || s.charAt(index) == '-')) {
            sign = s.charAt(index) == '-' ? -1 : 1;
            index++;
        }
        
        // Process digits
        while (index < s.length() && Character.isDigit(s.charAt(index))) {
            result = result * 10 + (s.charAt(index) - '0');
            
            // Check for overflow
            if (result > Integer.MAX_VALUE) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            
            index++;
        }
        
        return (int) (sign * result);
    }
    
    // Alternative approach using regex
    public int myAtoiRegex(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        // Remove leading whitespace
        s = s.trim();
        
        // Check if string matches the pattern
        if (!s.matches("^[+-]?\\d+.*")) {
            return 0;
        }
        
        // Extract the number part
        String numberPart = s.replaceAll("^([+-]?\\d+).*", "$1");
        
        try {
            long result = Long.parseLong(numberPart);
            
            if (result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            } else if (result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }
            
            return (int) result;
        } catch (NumberFormatException e) {
            return 0;
        }
    }
    
    // Alternative approach using finite state machine
    public int myAtoiFSM(String s) {
        if (s == null || s.length() == 0) {
            return 0;
        }
        
        int state = 0; // 0: whitespace, 1: sign, 2: digit, 3: end
        int sign = 1;
        int result = 0;
        
        for (char c : s.toCharArray()) {
            if (state == 0) {
                if (c == ' ') {
                    continue;
                } else if (c == '+' || c == '-') {
                    sign = c == '-' ? -1 : 1;
                    state = 1;
                } else if (Character.isDigit(c)) {
                    result = c - '0';
                    state = 2;
                } else {
                    state = 3;
                }
            } else if (state == 1) {
                if (Character.isDigit(c)) {
                    result = c - '0';
                    state = 2;
                } else {
                    state = 3;
                }
            } else if (state == 2) {
                if (Character.isDigit(c)) {
                    int digit = c - '0';
                    
                    if (result > (Integer.MAX_VALUE - digit) / 10) {
                        return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                    }
                    
                    result = result * 10 + digit;
                } else {
                    state = 3;
                }
            } else {
                break;
            }
        }
        
        return sign * result;
    }
    
    // Check if a string represents a valid integer
    public boolean isValidInteger(String s) {
        if (s == null || s.length() == 0) {
            return false;
        }
        
        s = s.trim();
        
        if (s.length() == 0) {
            return false;
        }
        
        int index = 0;
        
        // Handle sign
        if (s.charAt(0) == '+' || s.charAt(0) == '-') {
            index++;
        }
        
        // Check if there are digits
        if (index >= s.length() || !Character.isDigit(s.charAt(index))) {
            return false;
        }
        
        // Check remaining characters
        while (index < s.length()) {
            if (!Character.isDigit(s.charAt(index))) {
                return false;
            }
            index++;
        }
        
        return true;
    }
    
    // Convert string to integer with custom base
    public int myAtoiBase(String s, int base) {
        if (s == null || s.length() == 0 || base < 2 || base > 36) {
            return 0;
        }
        
        s = s.trim();
        int index = 0;
        int sign = 1;
        int result = 0;
        
        // Handle sign
        if (index < s.length() && (s.charAt(index) == '+' || s.charAt(index) == '-')) {
            sign = s.charAt(index) == '-' ? -1 : 1;
            index++;
        }
        
        // Process digits
        while (index < s.length()) {
            char c = s.charAt(index);
            int digit = Character.digit(c, base);
            
            if (digit == -1) {
                break;
            }
            
            if (result > (Integer.MAX_VALUE - digit) / base) {
                return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            
            result = result * base + digit;
            index++;
        }
        
        return sign * result;
    }
    
    public static void main(String[] args) {
        StringToIntegerAtoi solution = new StringToIntegerAtoi();
        
        // Test case 1
        String s1 = "42";
        int result1 = solution.myAtoi(s1);
        System.out.println("Test 1: " + result1); // Expected: 42
        
        // Test case 2
        String s2 = "   -42";
        int result2 = solution.myAtoi(s2);
        System.out.println("Test 2: " + result2); // Expected: -42
        
        // Test case 3
        String s3 = "4193 with words";
        int result3 = solution.myAtoi(s3);
        System.out.println("Test 3: " + result3); // Expected: 4193
        
        // Test case 4
        String s4 = "words and 987";
        int result4 = solution.myAtoi(s4);
        System.out.println("Test 4: " + result4); // Expected: 0
        
        // Test case 5
        String s5 = "-91283472332";
        int result5 = solution.myAtoi(s5);
        System.out.println("Test 5: " + result5); // Expected: -2147483648
        
        // Test case 6 - using long approach
        String s6 = "2147483648";
        int result6 = solution.myAtoiLong(s6);
        System.out.println("Test 6 (long): " + result6); // Expected: 2147483647
        
        // Test case 7 - using regex approach
        String s7 = "   +0 123";
        int result7 = solution.myAtoiRegex(s7);
        System.out.println("Test 7 (regex): " + result7); // Expected: 0
        
        // Test case 8 - using FSM approach
        String s8 = "  -0012a42";
        int result8 = solution.myAtoiFSM(s8);
        System.out.println("Test 8 (FSM): " + result8); // Expected: -12
        
        // Test case 9 - check if valid integer
        String s9 = "123";
        boolean isValid = solution.isValidInteger(s9);
        System.out.println("Is valid integer: " + isValid); // Expected: true
        
        // Test case 10 - custom base
        String s10 = "1010";
        int result10 = solution.myAtoiBase(s10, 2);
        System.out.println("Test 10 (base 2): " + result10); // Expected: 10
    }
}
