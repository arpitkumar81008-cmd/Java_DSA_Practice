/**
 * LeetCode #125 — Valid Palindrome (Blind 75 & Top Interview 150)
 * Link: https://leetcode.com/problems/valid-palindrome/
 * Progression: 9 ms (32.73%) -> 4 ms (46.25%) -> 3 ms (93.21%) -> 2 ms (99.70%)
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
     * Iteration 2 (Direct ASCII bounds + StringBuilder reverse):
     * Time: O(n) | Space: O(n) | Benchmark: 4 ms (Beats 46.25%) | 44.80 MB (33.80%)
     */
    public boolean isPalindromeV2(String s) {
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

    /**
     * Iteration 3 (Two Pointers + s.toLowerCase()):
     * Time: O(n) | Space: O(n) (due to toLowerCase copy) | Benchmark: 3 ms (Beats 93.21%)
     */
    public boolean isPalindromeV3(String s) {
        s = s.toLowerCase();
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while ((left < right) && !(s.charAt(left) >= '0' && s.charAt(left) <= '9')
                    && !(s.charAt(left) >= 'a' && s.charAt(left) <= 'z')) {
                left++;
            }
            while ((left < right) && !(s.charAt(right) >= '0' && s.charAt(right) <= '9')
                    && !(s.charAt(right) >= 'a' && s.charAt(right) <= 'z')) {
                --right;
            }
            if (s.charAt(left) == s.charAt(right)) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean isAlphaNum(char c) {
        return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9');
    }

    private char toLower(char c) {
        return (c >= 'A' && c <= 'Z') ? (char) (c + 32) : c;
    }

    /**
     * Iteration 4 (Final — Pure ASCII Two Pointers, zero extra String allocation!):
     * Time: O(n) | Space: O(1) | Benchmark: 2 ms (Beats 99.70%) | 44.20 MB (42.89%)
     */
    public boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            while ((left < right) && !isAlphaNum(s.charAt(left))) {
                left++;
            }
            while ((left < right) && !isAlphaNum(s.charAt(right))) {
                --right;
            }
            if (toLower(s.charAt(left)) == toLower(s.charAt(right))) {
                left++;
                right--;
            } else {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        LC0125_ValidPalindrome_2026_12_31 solver = new LC0125_ValidPalindrome_2026_12_31();
        System.out.println("V1 Panama     -> " + solver.isPalindromeV1("A man, a plan, a canal: Panama")); // Expected: true
        System.out.println("V3 race a car -> " + solver.isPalindromeV3("race a car"));                     // Expected: false
        System.out.println("V4 Panama     -> " + solver.isPalindrome("A man, a plan, a canal: Panama"));   // Expected: true
        System.out.println("V4 0P         -> " + solver.isPalindrome("0P"));                               // Expected: false
    }
}
