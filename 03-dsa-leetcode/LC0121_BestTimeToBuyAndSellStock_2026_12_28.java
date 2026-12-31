/**
 * LeetCode #121 — Best Time to Buy and Sell Stock (Blind 75 #2)
 * Link: https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 * Solved: 2026-12-28
 */
public class LC0121_BestTimeToBuyAndSellStock_2026_12_28 {

    /**
     * Iteration 1 (Brute Force — Nested loops):
     * Time: O(n^2) (TLE on 10^5 inputs) | Space: O(1)
     */
    public int maxProfitBruteForce(int[] prices) {
        int profit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i; j < prices.length; j++) {
                if (prices[i] < prices[j] && prices[j] - prices[i] > profit) {
                    profit = prices[j] - prices[i];
                }
            }
        }
        return profit;
    }

    /**
     * Iteration 2 (Final — Single-pass running minPrice tracker):
     * Time: O(n) | Space: O(1) | Benchmark: 2 ms | 213/213 testcases passed
     */
    public int maxProfit(int[] prices) {
        int profit = 0;
        int minPrice = prices[0];
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
            } else if (prices[i] - minPrice > profit) {
                profit = prices[i] - minPrice;
            }
        }
        return profit;
    }

    public static void main(String[] args) {
        LC0121_BestTimeToBuyAndSellStock_2026_12_28 solver = new LC0121_BestTimeToBuyAndSellStock_2026_12_28();
        System.out.println("V1 [7,1,5,3,6,4] -> " + solver.maxProfitBruteForce(new int[]{7, 1, 5, 3, 6, 4})); // Expected: 5
        System.out.println("V2 [7,1,5,3,6,4] -> " + solver.maxProfit(new int[]{7, 1, 5, 3, 6, 4}));           // Expected: 5
        System.out.println("V2 [7,6,4,3,1]   -> " + solver.maxProfit(new int[]{7, 6, 4, 3, 1}));              // Expected: 0
    }
}
