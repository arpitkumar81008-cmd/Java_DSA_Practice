/**
 * LeetCode #268 — Missing Number (Blind 75)
 * Link: https://leetcode.com/problems/missing-number/
 * Time Complexity: O(n) | Space Complexity: O(1)
 * Benchmark: 0 ms (Beats 100.00%) | 122/122 testcases passed
 * Solved: 2026-12-30
 */
public class LC0268_MissingNumber_2026_12_30 {

    public int missingNumber(int[] nums) {
        int actualSum = 0;
        int len = nums.length;
        for (int n : nums) {
            actualSum += n;
        }
        int assumedSum = (len * (len + 1)) / 2;
        return assumedSum - actualSum;
    }

    public static void main(String[] args) {
        LC0268_MissingNumber_2026_12_30 solver = new LC0268_MissingNumber_2026_12_30();
        System.out.println("[3,0,1]             -> " + solver.missingNumber(new int[]{3, 0, 1}));             // Expected: 2
        System.out.println("[0,1]               -> " + solver.missingNumber(new int[]{0, 1}));                // Expected: 2
        System.out.println("[9,6,4,2,3,5,7,0,1] -> " + solver.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1})); // Expected: 8
    }
}
