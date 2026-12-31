/**
 * LeetCode #125 — Valid Palindrome (Blind 75 & Top Interview 150)
 * Link: https://leetcode.com/problems/valid-palindrome/
 * Time Complexity: O(n) | Space Complexity: O(n)
 * Benchmark: 9 ms | 494/494 testcases passed
 * Solved: 2026-12-31
 */
public class LC0125_ValidPalindrome_2026_12_31 {

    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ("abcdefghijklmnopqrstuvwxyz".indexOf(ch) != -1) {
                sb.append(ch);
            } else if ("1234567890".indexOf(ch) != -1) {
                sb.append(ch);
            }
        }
        String original = sb.toString();
        String rev = sb.reverse().toString();
        return rev.equals(original);
    }

    public static void main(String[] args) {
        LC0125_ValidPalindrome_2026_12_31 solver = new LC0125_ValidPalindrome_2026_12_31();
        System.out.println("Panama -> " + solver.isPalindrome("A man, a plan, a canal: Panama")); // Expected: true
        System.out.println("race a car -> " + solver.isPalindrome("race a car"));                  // Expected: false
        System.out.println("0P -> " + solver.isPalindrome("0P"));                                  // Expected: false
    }
}
