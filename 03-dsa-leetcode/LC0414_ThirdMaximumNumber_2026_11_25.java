import java.util.Arrays;

/**
 * LeetCode #414 — Third Maximum Number
 * Link: https://leetcode.com/problems/third-maximum-number/
 * Time Complexity: O(n) | Space Complexity: O(1)
 * Solved: 2026-11-25
 */
public class LC0414_ThirdMaximumNumber_2026_11_25 {

    public int thirdMax(int[] nums) {
        long num1, num2, num3;
        num1 = num2 = num3 = Long.MIN_VALUE;

        for (int num : nums) {
            if (num > num3) {
                num1 = num2;
                num2 = num3;
                num3 = num;
            } else if (num > num2 && num < num3) {
                num1 = num2;
                num2 = num;
            } else if (num > num1 && num < num2) {
                num1 = num;
            }
        }

        if (num1 != Long.MIN_VALUE) {
            return (int) num1;
        } else {
            return (int) num3;
        }
    }

    public static void main(String[] args) {
        LC0414_ThirdMaximumNumber_2026_11_25 solver = new LC0414_ThirdMaximumNumber_2026_11_25();
        int[][] tests = {
            {3, 2, 1},                  // Expected: 1
            {1, 2},                     // Expected: 2
            {2, 2, 3, 1},               // Expected: 1
            {1, 2, Integer.MIN_VALUE}   // Expected: -2147483648
        };
        for (int[] t : tests) {
            System.out.println(Arrays.toString(t) + " -> " + solver.thirdMax(t));
        }
    }
}
