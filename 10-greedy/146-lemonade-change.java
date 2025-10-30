/**
 * Problem 146: Lemonade Change
 *
 * Determine if change can be provided to each customer paying with $5/$10/$20 bills.
 *
 * Approach:
 * 1. Track count of $5 and $10 bills; apply greedy change.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LemonadeChange {
    public boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int bill : bills) {
            if (bill == 5) {
                five++;
            } else if (bill == 10) {
                if (five == 0) return false;
                five--;
                ten++;
            } else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
