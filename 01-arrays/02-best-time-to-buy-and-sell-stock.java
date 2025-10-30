/**
 * Problem 2: Best Time to Buy and Sell Stock
 * 
 * You are given an array prices where prices[i] is the price of a given stock on the ith day.
 * You want to maximize your profit by choosing a single day to buy one stock and choosing 
 * a different day in the future to sell that stock.
 * 
 * Approach:
 * 1. Keep track of the minimum price seen so far
 * 2. For each day, calculate profit if we sell on that day
 * 3. Update maximum profit if current profit is greater
 * 4. Update minimum price if current price is smaller
 * 
 * Time Complexity: O(n) - single pass through the array
 * Space Complexity: O(1) - only using a few variables
 */

public class BestTimeToBuyAndSellStock {
    
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        
        int minPrice = prices[0];  // Minimum price seen so far
        int maxProfit = 0;         // Maximum profit so far
        
        for (int i = 1; i < prices.length; i++) {
            // Calculate profit if we sell on current day
            int currentProfit = prices[i] - minPrice;
            
            // Update maximum profit
            maxProfit = Math.max(maxProfit, currentProfit);
            
            // Update minimum price
            minPrice = Math.min(minPrice, prices[i]);
        }
        
        return maxProfit;
    }
    
    // Alternative approach using Kadane's algorithm concept
    public int maxProfitKadane(int[] prices) {
        if (prices == null || prices.length < 2) {
            return 0;
        }
        
        int maxProfit = 0;
        int currentProfit = 0;
        
        for (int i = 1; i < prices.length; i++) {
            int priceDiff = prices[i] - prices[i-1];
            currentProfit = Math.max(0, currentProfit + priceDiff);
            maxProfit = Math.max(maxProfit, currentProfit);
        }
        
        return maxProfit;
    }
    
    // Brute force approach (for understanding)
    public int maxProfitBruteForce(int[] prices) {
        int maxProfit = 0;
        
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];
                maxProfit = Math.max(maxProfit, profit);
            }
        }
        
        return maxProfit;
    }
    
    // Test method
    public static void main(String[] args) {
        BestTimeToBuyAndSellStock solution = new BestTimeToBuyAndSellStock();
        
        // Test case 1
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        int result1 = solution.maxProfit(prices1);
        System.out.println("Test 1: " + result1); // Expected: 5 (buy at 1, sell at 6)
        
        // Test case 2
        int[] prices2 = {7, 6, 4, 3, 1};
        int result2 = solution.maxProfit(prices2);
        System.out.println("Test 2: " + result2); // Expected: 0 (no profit possible)
        
        // Test case 3
        int[] prices3 = {1, 2};
        int result3 = solution.maxProfit(prices3);
        System.out.println("Test 3: " + result3); // Expected: 1 (buy at 1, sell at 2)
        
        // Test case 4 - single element
        int[] prices4 = {5};
        int result4 = solution.maxProfit(prices4);
        System.out.println("Test 4: " + result4); // Expected: 0
    }
}

