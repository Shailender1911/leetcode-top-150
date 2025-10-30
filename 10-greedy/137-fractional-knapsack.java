/**
 * Problem 137: Fractional Knapsack
 *
 * Given items with weight and value, maximize total value in knapsack where fractions allowed.
 *
 * Approach:
 * 1. Sort items by value/weight ratio descending.
 * 2. Take whole item or fraction until capacity filled.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(1)
 */

import java.util.*;

public class FractionalKnapsack {
    static class Item {
        int value;
        int weight;
        Item(int value, int weight) { this.value = value; this.weight = weight; }
    }

    public double getMaxValue(int capacity, int[] values, int[] weights) {
        int n = values.length;
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            items[i] = new Item(values[i], weights[i]);
        }
        Arrays.sort(items, (a, b) -> Double.compare((double) b.value / b.weight, (double) a.value / a.weight));
        double total = 0.0;
        int remaining = capacity;
        for (Item item : items) {
            if (remaining == 0) break;
            if (item.weight <= remaining) {
                total += item.value;
                remaining -= item.weight;
            } else {
                total += (double) item.value * remaining / item.weight;
                remaining = 0;
            }
        }
        return total;
    }
}
