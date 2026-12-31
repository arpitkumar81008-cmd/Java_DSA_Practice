/**
 * LeetCode #125 — Valid Palindrome (Blind 75 & Top Interview 150)
 * Link: https://leetcode.com/problems/valid-palindrome/
 * Solved: 2026-12-31 (Optimized 2027-01-01)
 */
public class LC0125_ValidPalindrome_2026_12_31 {

    /**
     * Iteration 1 (indexOf lookup strings + StringBuilder reverse):
     * Time: O(n) | Space: O(n) | Benchmark: 9 ms (Beats 32.73%) | 44.47 MB (37.54%)
     */
    public boolean isPalindromeV1(String s) {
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

    /**
     * Iteration 2 (Direct ASCII range bounds + StringBuilder reverse — >2x faster!):
     * Time: O(n) | Space: O(n) | Benchmark: 4 ms (Beats 46.25%) | 44.80 MB (33.80%)
     */
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if ((ch >= 'a' && ch <= 'z') || (ch >= '0' && ch <= '9')) {
                sb.append(ch);
            }
        }
        String original = sb.toString();
        String rev = sb.reverse().toString();
        return rev.equals(original);
    }

    public static void main(String[] args) {
        LC0125_ValidPalindrome_2026_12_31 solver = new LC0125_ValidPalindrome_2026_12_31();
        System.out.println("V1 Panama     -> " + solver.isPalindromeV1("A man, a plan, a canal: Panama")); // Expected: true
        System.out.println("V2 race a car -> " + solver.isPalindrome("race a car"));                       // Expected: false
        System.out.println("V2 0P         -> " + solver.isPalindrome("0P"));                               // Expected: false
    }
}
